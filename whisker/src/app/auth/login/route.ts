import { SCOPE, RESPONSE_TYPE, CODE_CHALLENGE_METHOD } from "@/constants/auth";
import { createHash, randomBytes } from "crypto";
import { cookies } from "next/headers";

export async function GET() {
  const randomString = () => randomBytes(32).toString("base64url");

  const state = randomString();
  const nonce = randomString();
  const codeVerifier = randomString();
  const codeChallenge = createHash("sha256")
    .update(codeVerifier)
    .digest("base64url");

  const cookieStore = await cookies();
  cookieStore.set(
    "auth_transaction",
    JSON.stringify({ state, nonce, codeVerifier }),
    {
      httpOnly: true, // JavaScriptからCookieにアクセスできないようにする
      secure: process.env.NODE_ENV === "production", // 本番環境ではHTTPS通信でのみCookieを送信する
      sameSite: "lax", // 外部サイトからのトップレベル遷移ではCookieを送信する
      path: "/auth",
      maxAge: 60 * 10,
    },
  );

  const params = new URLSearchParams({
    scope: SCOPE,
    response_type: RESPONSE_TYPE,
    client_id: process.env.NEQUOIA_CLIENT_ID ?? "",
    redirect_uri: `${process.env.APP_BASE_URL}/auth/callback`,
    state,
    nonce,
    code_challenge: codeChallenge,
    code_challenge_method: CODE_CHALLENGE_METHOD,
  });
  // 認証サーバーの認可エンドポイントへリダイレクトする
  return Response.redirect(
    `${process.env.NEQUOIA_URI}/${process.env.NEQUOIA_TENANT_ID}/oauth2/authorize?${params.toString()}`,
  );
}
