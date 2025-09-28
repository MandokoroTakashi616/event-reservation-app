# Event Reservation App

イベント管理・予約アプリ（バックエンド: Spring Boot / フロントエンド: Next.js / DB: Supabase）

## 構成
- Backend: Spring Boot (Java, Maven)
- Frontend: Next.js (React, TypeScript)
- Database: Supabase (PostgreSQL)

## 機能
- イベント一覧・詳細表示
- ユーザー登録 / ログイン
- イベント予約・キャンセル
- マイページで予約確認
- 管理者によるイベント管理

## API 設計

### 認証
- `POST /auth/login` : ログイン（JWT トークン発行）
  - Request Body
    ```json
    {
      "email": "user@example.com",
      "password": "plaintext"
    }
    ```
  - Response Body
    ```json
    {
      "token": "<jwt-token>",
      "user": { /* User エンティティ */ }
    }
    ```

### イベント
- `GET /events` : イベント一覧取得
- `GET /events/{id}` : イベント詳細取得
- `POST /events` : イベント作成（管理者）
- `PUT /events/{id}` : イベント更新（管理者）
- `DELETE /events/{id}` : イベント削除（管理者）

### 予約
- `POST /reservations` : 予約作成
  - Request Body（Reservation エンティティ準拠。サーバ側で `createdAt` を自動セット）
    ```json
    {
      "eventId": 1,
      "userId": 2
    }
    ```
- `GET /reservations?userId={id}` : 指定ユーザーの予約一覧取得（イベント名・イベント日のみを返却）
  - Response Body（配列）
    ```json
    [
      {
        "eventTitle": "Tech Conference 2025",
        "eventDate": "2025-10-01T10:00:00"
      }
    ]
    ```
- `GET /reservations/all` : 全予約一覧取得（管理者向け想定。ユーザー名・イベント名のみを返却）
  - Response Body（配列）
    ```json
    [
      {
        "userName": "Taro",
        "eventTitle": "Tech Conference 2025"
      }
    ]
    ```
- `DELETE /reservations/{id}` : 予約キャンセル

### ユーザー
- `POST /users` : ユーザー登録（パスワードはサーバ側でハッシュ化）
  - Request Body（例）
    ```json
    {
      "name": "Taro",
      "email": "taro@example.com",
      "password": "plaintext",
      "role": "USER"
    }
    ```
- `GET /users/{id}` : ユーザー情報取得（ソフトデリートされていないもの）
- `GET /users` : ユーザー一覧取得（管理者向け想定。`deletedAt IS NULL` のみ）
- `PUT /users/{id}` : ユーザー情報更新（管理者または本人想定。パスワードは再ハッシュ）
- `DELETE /users/{id}` : ユーザー削除（管理者向け想定。ソフトデリート）

## エンティティ（スキーマ概要）

### User (`users`)
- `id: Integer`
- `name: String`
- `email: String`
- `password: String`（ハッシュ保存）
- `role: Enum (USER|ADMIN)`
- `deletedAt: LocalDateTime | null`

### Event (`events`)
- `id: Integer`
- `title: String`
- `description: String`
- `date: LocalDateTime`
- `location: String`
- `capacity: Integer`
- `organizerId: Integer`

### Reservation (`reservations`)
- `id: Integer`
- `eventId: Integer`
- `userId: Integer`
- `createdAt: LocalDateTime`

## 認可/認証に関して
- 現状、`JwtUtil` にて JWT トークン発行ロジックあり（`/auth/login`）。
- Spring Security の詳細なアクセス制御設定は未実装のため、管理者専用の想定エンドポイント（例: `/events` の更新系、`/users` の一覧/削除、`/reservations/all` など）は将来的にロール制御を導入してください。
