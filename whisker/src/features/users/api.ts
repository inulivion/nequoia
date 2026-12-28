import { get } from "@/util/fetcher";

export const CONNECTION_LABELS = {
  USERNAME_PASSWORD_AUTHENTICATION: "メールアドレスとパスワード",
  GOOGLE_OAUTH2: "Google",
} as const;

export type User = {
  id: string;
  email: string;
  connection: keyof typeof CONNECTION_LABELS;
};

export const getUsers = (workspaceId: string, tenantId: string) =>
  get<User[]>(`/workspaces/${workspaceId}/tenants/${tenantId}/users`);
