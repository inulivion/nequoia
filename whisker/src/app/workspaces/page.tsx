import Link from "next/link";
import { ActionForm } from "@/components/ActionForm";
import { Input } from "@/components/ui/input";
import { createWorkspaceAction } from "@/features/workspaces/actions";
import { getWorkspaces } from "@/features/workspaces/api";

export default async function WorkspacesPage() {
  const workspaces = await getWorkspaces();

  return (
    <>
      <h1 className="text-xl font-semibold">ワークスペース</h1>
      <ActionForm action={createWorkspaceAction} submitLabel="作成">
        <Input
          name="name"
          aria-label="ワークスペース名"
          placeholder="ワークスペース名"
          required
          maxLength={255}
          className="w-80"
        />
      </ActionForm>
      <ul className="divide-y border-y">
        {workspaces.map((workspace) => (
          <li key={workspace.id}>
            <Link
              href={`/workspaces/${workspace.id}`}
              className="hover:bg-muted block p-3"
            >
              {workspace.name}
            </Link>
          </li>
        ))}
      </ul>
    </>
  );
}
