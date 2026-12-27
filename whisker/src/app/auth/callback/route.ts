import { cookies } from "next/headers";
import type { NextRequest } from "next/server";

export async function GET(request: NextRequest) {
  const { searchParams } = request.nextUrl;

  // 認可コード
  const code = searchParams.get("code");
  // ログイン開始時に保存したCookieがなければエラー
  const cookieStore = await cookies();
  const pendingLogin = cookieStore.get("pending_login");
  if (!code || !pendingLogin) {
    return new Response("Invalid request", { status: 400 });
  }
  const { state, codeVerifier } = JSON.parse(pendingLogin.value);
  // リクエストのstateがログイン開始時に保存したstateと一致しなければエラー
  if (searchParams.get("state") !== state) {
    return new Response("Invalid state", { status: 400 });
  }

  // クライアントIDとシークレットをBasic認証で送信する
  const credentials = Buffer.from(
    `${process.env.NEQUOIA_CLIENT_ID}:${process.env.NEQUOIA_CLIENT_SECRETS}`,
  ).toString("base64");

  const res = await fetch(
    `${process.env.NEQUOIA_URI}/${process.env.NEQUOIA_TENANT_ID}/oauth2/token`,
    {
      method: "POST",
      headers: { Authorization: `Basic ${credentials}` },
      body: new URLSearchParams({
        grant_type: "authorization_code",
        code,
        redirect_uri: `${process.env.APP_BASE_URL}/auth/callback`,
        code_verifier: codeVerifier,
      }),
    },
  );
  if (!res.ok) return new Response("Token request failed", { status: 502 });

  const { access_token: accessToken, expires_in: maxAge } = await res.json();
  cookieStore.set("session", accessToken, {
    httpOnly: true,
    secure: process.env.NODE_ENV === "production",
    sameSite: "lax",
    path: "/",
    maxAge,
  });
  // ログイン開始時に保存したCookieを削除
  cookieStore.delete({ name: "pending_login", path: "/auth" });

  return Response.redirect(new URL("/workspaces", process.env.APP_BASE_URL));
}
