import { notFound } from "next/navigation";

const API_URL = process.env.API_URL ?? "http://localhost:8080/api";

export async function get<T>(path: string): Promise<T> {
  const response = await fetch(`${API_URL}${path}`, { cache: "no-store" });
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
      headers: { "Content-Type": "application/json" },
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
