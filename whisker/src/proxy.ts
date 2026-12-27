import { NextResponse, type NextRequest } from "next/server";
import { cookies } from "next/headers";

export async function proxy(request: NextRequest) {
  // ルートは認証不要 or /authはスキップ
  const { pathname } = request.nextUrl;
  if (pathname === "/" || pathname.startsWith("/auth/")) {
    return NextResponse.next();
  }

  const cookieStore = await cookies();
  const session = cookieStore.get("session");

  if (!session) {
    return NextResponse.redirect(new URL("/auth/login", request.url));
  }

  return NextResponse.next();
}

export const config = {
  matcher: [
    "/((?!_next/static|_next/image|favicon.ico|apple-icon.png|sitemap.xml|robots.txt|manifest.webmanifest|images/).*)",
  ],
};
