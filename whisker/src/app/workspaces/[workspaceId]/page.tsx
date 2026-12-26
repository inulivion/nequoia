import Link from "next/link";
import { ActionForm } from "@/components/ActionForm";
import { Input } from "@/components/ui/input";
import { createTenantAction } from "@/features/tenants/actions";
import { getTenants } from "@/features/tenants/api";
import { TenantFields } from "@/features/tenants/TenantFields";
import {
  deleteWorkspaceAction,
  updateWorkspaceAction,
} from "@/features/workspaces/actions";
import { getWorkspace } from "@/features/workspaces/api";

export default async function WorkspacePage({
  params,
}: PageProps<"/workspaces/[workspaceId]">) {
  const { workspaceId } = await params;
  const [workspace, tenants] = await Promise.all([
    getWorkspace(workspaceId),
    getTenants(workspaceId),
  ]);

  return (
    <>
      <Link href="/workspaces" className="text-sm underline">
        ワークスペース一覧
      </Link>
      <h1 className="text-xl font-semibold">{workspace.name}</h1>
      <div className="flex justify-between">
        {/* 遷移後も入力欄が残るため、値が変わったらkeyで作り直す */}
        <ActionForm
          key={workspace.name}
          action={updateWorkspaceAction.bind(null, workspaceId)}
          submitLabel="名前を変更"
        >
          <Input
            name="name"
            aria-label="ワークスペース名"
            required
            maxLength={255}
            defaultValue={workspace.name}
            className="w-80"
          />
        </ActionForm>
        <ActionForm
          action={deleteWorkspaceAction.bind(null, workspaceId)}
          submitLabel="ワークスペースを削除"
          confirmMessage={`「${workspace.name}」を削除しますか？`}
        />
      </div>

      <h2 className="text-lg font-semibold">テナント</h2>
      <ActionForm
        action={createTenantAction.bind(null, workspaceId)}
        submitLabel="追加"
      >
        <TenantFields />
      </ActionForm>
      <table className="w-full text-left">
        <thead className="text-muted-foreground border-b text-sm">
          <tr>
            <th className="p-3 font-medium">テナント名</th>
            <th className="p-3 font-medium">ID</th>
            <th className="p-3 font-medium">環境</th>
          </tr>
        </thead>
        <tbody className="divide-y border-b">
          {tenants.map((tenant) => (
            <tr key={tenant.id}>
              <td className="p-3">
                <Link
                  href={`/workspaces/${workspaceId}/tenants/${tenant.id}`}
                  className="underline"
                >
                  {tenant.name}
                </Link>
              </td>
              <td className="p-3">{tenant.id}</td>
              <td className="p-3">{tenant.environment}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </>
  );
}
