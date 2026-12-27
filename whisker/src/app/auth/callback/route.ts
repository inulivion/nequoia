import { cookies } from "next/headers";

export async function GET() {
  const res = await fetch(
    `${process.env.NEQUOIA_URI}/${process.env.NEQUOIA_TENANT_ID}/oauth2/token`,
  );
  const data = await res.json();
  const { accessToken } = data;

  if (accessToken) {
    const cookieStore = await cookies();
    cookieStore.set("session", accessToken, {
      httpOnly: true,
      secure: process.env.NODE_ENV === "production",
      sameSite: "lax",
      path: "/",
    });
  }

  return Response.redirect(new URL("/workspaces", process.env.APP_BASE_URL!));
}
