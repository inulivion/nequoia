import { Input } from "@/components/ui/input";
import { ENVIRONMENTS, type Tenant } from "./api";

type Props = {
  tenant?: Tenant;
};

export const TenantFields = ({ tenant }: Props) => {
  return (
    <>
      <Input
        name="name"
        aria-label="テナント名"
        placeholder="テナント名"
        required
        maxLength={255}
        defaultValue={tenant?.name}
        className="w-80"
      />
      <select
        name="environment"
        aria-label="環境"
        defaultValue={tenant?.environment}
        className="h-8 rounded-lg border px-2 text-sm"
      >
        {ENVIRONMENTS.map((environment) => (
          <option key={environment}>{environment}</option>
        ))}
      </select>
    </>
  );
};
