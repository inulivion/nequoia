import Link from "next/link";
import { ActionForm } from "@/components/ActionForm";
import {
  deleteTenantAction,
  updateTenantAction,
} from "@/features/tenants/actions";
import { getTenant } from "@/features/tenants/api";
import { TenantFields } from "@/features/tenants/TenantFields";

export default async function TenantPage({
  params,
}: PageProps<"/workspaces/[workspaceId]/tenants/[tenantId]">) {
  const { workspaceId, tenantId } = await params;
  const tenant = await getTenant(workspaceId, tenantId);

  return (
    <>
      <Link href={`/workspaces/${workspaceId}`} className="text-sm underline">
        ワークスペースに戻る
      </Link>
      <h1 className="text-xl font-semibold">{tenant.name}</h1>
      <div className="flex justify-between">
        {/* 遷移後も入力欄が残るため、値が変わったらkeyで作り直す */}
        <ActionForm
          key={`${tenant.name}-${tenant.environment}`}
          action={updateTenantAction.bind(null, workspaceId, tenantId)}
          submitLabel="保存"
        >
          <TenantFields tenant={tenant} />
        </ActionForm>
        <ActionForm
          action={deleteTenantAction.bind(null, workspaceId, tenantId)}
          submitLabel="テナントを削除"
          confirmMessage={`「${tenant.name}」を削除しますか？`}
        />
      </div>
    </>
  );
}
