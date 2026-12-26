import { get } from "@/util/fetcher";

export type Workspace = { id: string; name: string };

export const getWorkspaces = () => get<Workspace[]>("/workspaces");

export const getWorkspace = (id: string) => get<Workspace>(`/workspaces/${id}`);
