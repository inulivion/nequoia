"use server";

import { refresh } from "next/cache";
import { redirect } from "next/navigation";
import { send } from "@/util/fetcher";

export async function createTenantAction(
  workspaceId: string,
  _: unknown,
  formData: FormData,
) {
  const error = await send("POST", `/workspaces/${workspaceId}/tenants`, {
    id: formData.get("id"),
    environment: formData.get("environment"),
  });
  if (error) return error;
  refresh();
}

export async function updateTenantAction(
  workspaceId: string,
  id: string,
  _: unknown,
  formData: FormData,
) {
  const error = await send("PUT", `/workspaces/${workspaceId}/tenants/${id}`, {
    environment: formData.get("environment"),
  });
  if (error) return error;
  redirect(`/workspaces/${workspaceId}`);
}

export async function deleteTenantAction(workspaceId: string, id: string) {
  const error = await send(
    "DELETE",
    `/workspaces/${workspaceId}/tenants/${id}`,
  );
  if (error) return error;
  redirect(`/workspaces/${workspaceId}`);
}
