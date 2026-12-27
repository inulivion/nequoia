# Nequoia

<p>
  <img src="https://img.shields.io/badge/%23AuthNeko-000?style=flat" alt="#cat" />
  <img src="https://img.shields.io/badge/%23子猫ぐるぐる巻き-000?style=flat" alt="#cat" />
</p>

個人開発アプリのログインをまとめて管理するためのIdP。

- IdPの仕組みを学ぶための学習用リポジトリ。
- 開発環境でのみ使うことを想定。
- Auth0の無料プランの上限をNequoiaで回避する。

| 主な機能           | 概要                                                                 |
| ------------------ | -------------------------------------------------------------------- |
| ワークスペース管理 | テナントをまとめる単位の作成・編集・削除                             |
| テナント管理       | ワークスペースごとにテナントを作成し、環境（DEV / STG / PROD）を設定 |
| ログイン           | テナントごとの認可エンドポイントとログイン画面                       |

## モジュール構成

```
nequoia
├─ fluffy         # DB（Flyway / PostgreSQL）
├─ hiss           # ログイン画面（React / Vite）
├─ prowl          # バックエンド（Spring Boot）
│  ├─ catflap     # IdPのAPI（認可・ログイン）
│  ├─ groom       # 管理画面のAPI
│  ├─ knead       # こねこねする本体
│  └─ scritch     # 共通処理
├─ scratch        # ローカル環境（Docker Compose）
├─ whisker        # 管理画面（Next.js）
└─ README.md
```

## ローカルのポート

| モジュール | URL                   |
| ---------- | --------------------- |
| whisker    | http://localhost:3000 |
| hiss       | http://localhost:3001 |
| catflap    | http://localhost:8080 |
| groom      | http://localhost:8081 |
| PostgreSQL | localhost:5432        |
