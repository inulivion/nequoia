export default function WorkspacesLayout({
  children,
}: {
  children: React.ReactNode;
}) {
  return <main className="mx-auto w-5xl space-y-6 py-8">{children}</main>;
}
