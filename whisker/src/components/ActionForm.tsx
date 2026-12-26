"use client";

import { useActionState } from "react";
import { Button } from "@/components/ui/button";

type Props = {
  /** 失敗した場合はエラーメッセージを返す */
  action: (
    prev: string | undefined,
    formData: FormData,
  ) => Promise<string | undefined>;
  submitLabel: string;
  /** 指定すると削除用の見た目になり、送信前に確認する */
  confirmMessage?: string;
  children?: React.ReactNode;
};

export const ActionForm = ({
  action,
  submitLabel,
  confirmMessage,
  children,
}: Props) => {
  const [error, formAction, isPending] = useActionState(action, undefined);

  return (
    <form
      action={formAction}
      onSubmit={(e) => {
        if (confirmMessage && !confirm(confirmMessage)) e.preventDefault();
      }}
      className="flex items-center gap-2"
    >
      {children}
      <Button
        type="submit"
        variant={confirmMessage ? "destructive" : "default"}
        disabled={isPending}
      >
        {submitLabel}
      </Button>
      {error && (
        <p role="alert" className="text-destructive text-sm">
          {error}
        </p>
      )}
    </form>
  );
};
