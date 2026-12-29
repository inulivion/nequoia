import { cookies } from "next/headers";
import { notFound } from "next/navigation";

const API_URL = process.env.API_URL ?? "http://localhost:8080/api";

// ログイン時にCookieへ保存したアクセストークンを送る
async function authHeader(): Promise<Record<string, string>> {
  const session = (await cookies()).get("session");
  return session ? { Authorization: `Bearer ${session.value}` } : {};
}

export async function get<T>(path: string): Promise<T> {
  const response = await fetch(`${API_URL}${path}`, {
    headers: await authHeader(),
    cache: "no-store",
  });
  if (response.status === 404) notFound();
  if (!response.ok) throw new Error(`APIエラー: ${response.status} ${path}`);
  return response.json();
}

export async function send(
  method: "POST" | "PUT" | "DELETE",
  path: string,
  body?: unknown,
): Promise<string | undefined> {
  try {
    const response = await fetch(`${API_URL}${path}`, {
      method,
      headers: {
        "Content-Type": "application/json",
        ...(await authHeader()),
      },
      body: JSON.stringify(body),
    });
    if (response.ok) return;
    const problem = await response.json();
    return problem.detail ?? "入力内容を確認してください。";
  } catch (error) {
    console.error(error);
    return "通信に失敗しました。";
  }
}
