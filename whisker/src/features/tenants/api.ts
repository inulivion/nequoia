import { get } from "@/util/fetcher";

export const ENVIRONMENTS = ["DEV", "STG", "PROD"] as const;

export type Tenant = {
  id: string;
  environment: (typeof ENVIRONMENTS)[number];
};

export const getTenants = (workspaceId: string) =>
  get<Tenant[]>(`/workspaces/${workspaceId}/tenants`);

export const getTenant = (workspaceId: string, id: string) =>
  get<Tenant>(`/workspaces/${workspaceId}/tenants/${id}`);
