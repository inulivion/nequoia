import { Input } from "@/components/ui/input";
import { ENVIRONMENTS, type Tenant } from "./api";

type Props = {
  tenant?: Tenant;
};

export const TenantFields = ({ tenant }: Props) => {
  return (
    <>
      {/* IDは作成後に変更できない */}
      {!tenant && (
        <Input
          name="id"
          aria-label="テナントID"
          placeholder="テナントID"
          required
          maxLength={63}
          pattern="[a-z0-9]([a-z0-9\-]*[a-z0-9])?"
          title="半角英小文字、数字、ハイフンで入力してください（先頭と末尾のハイフンは不可）"
          className="w-80"
        />
      )}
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
