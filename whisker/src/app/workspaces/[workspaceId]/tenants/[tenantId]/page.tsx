import Link from "next/link";
import { ActionForm } from "@/components/ActionForm";
import {
  deleteTenantAction,
  updateTenantAction,
} from "@/features/tenants/actions";
import { getTenant } from "@/features/tenants/api";
import { TenantFields } from "@/features/tenants/TenantFields";
import { CONNECTION_LABELS, getUsers } from "@/features/users/api";

export default async function TenantPage({
  params,
}: PageProps<"/workspaces/[workspaceId]/tenants/[tenantId]">) {
  const { workspaceId, tenantId } = await params;
  const [tenant, users] = await Promise.all([
    getTenant(workspaceId, tenantId),
    getUsers(workspaceId, tenantId),
  ]);

  return (
    <>
      <Link href={`/workspaces/${workspaceId}`} className="text-sm underline">
        ワークスペースに戻る
      </Link>
      <h1 className="text-xl font-semibold">{tenant.id}</h1>
      <div className="flex justify-between">
        {/* 遷移後も入力欄が残るため、値が変わったらkeyで作り直す */}
        <ActionForm
          key={tenant.environment}
          action={updateTenantAction.bind(null, workspaceId, tenantId)}
          submitLabel="保存"
        >
          <TenantFields tenant={tenant} />
        </ActionForm>
        <ActionForm
          action={deleteTenantAction.bind(null, workspaceId, tenantId)}
          submitLabel="テナントを削除"
          confirmMessage={`「${tenant.id}」を削除しますか？`}
        />
      </div>

      <h2 className="text-lg font-semibold">ユーザー</h2>
      <table className="w-full text-left">
        <thead className="text-muted-foreground border-b text-sm">
          <tr>
            <th className="p-3 font-medium">メールアドレス</th>
            <th className="p-3 font-medium">ログイン方法</th>
            <th className="p-3 font-medium">ユーザーID</th>
          </tr>
        </thead>
        <tbody className="divide-y border-b">
          {users.map((user) => (
            <tr key={user.id}>
              <td className="p-3">{user.email}</td>
              <td className="p-3">{CONNECTION_LABELS[user.connection]}</td>
              <td className="p-3">{user.id}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </>
  );
}
