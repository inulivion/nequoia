"use server";

import { refresh } from "next/cache";
import { redirect } from "next/navigation";
import { send } from "@/util/fetcher";

export async function createWorkspaceAction(_: unknown, formData: FormData) {
  const error = await send("POST", "/workspaces", {
    name: formData.get("name"),
  });
  if (error) return error;
  refresh();
}

export async function updateWorkspaceAction(
  id: string,
  _: unknown,
  formData: FormData,
) {
  const error = await send("PUT", `/workspaces/${id}`, {
    name: formData.get("name"),
  });
  if (error) return error;
  refresh();
}

export async function deleteWorkspaceAction(id: string) {
  const error = await send("DELETE", `/workspaces/${id}`);
  if (error) return error;
  redirect("/workspaces");
}
