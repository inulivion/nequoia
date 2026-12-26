# NequoiaDB

## 開発コマンド（ローカル）

```sh
# 移動
cd ../scratch/local

# DB起動
docker compose up -d db

# Flywayの状況確認
docker compose run --rm flyway info

# マイグレーションの実行
docker compose run --rm flyway migrate

# マイグレーション履歴の修復（内容を確認してから実行）
docker compose run --rm flyway repair
docker compose run --rm flyway migrate

# DBクリーン（スキーマ内のオブジェクトをすべて削除）
# ※ Flyway 10以降はcleanがデフォルト無効。FLYWAY_CLEAN_DISABLED=false で明示的に許可する
docker compose run --rm -e FLYWAY_CLEAN_DISABLED=false flyway clean
# または Docker ボリュームごと削除する場合
docker compose down -v

# ログイン
docker compose exec db psql -U user -d nequoia
```
