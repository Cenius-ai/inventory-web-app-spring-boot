# Inventory Web App — Spring Boot monitoring dashboard reference implementation

**Inventory Web App** is a free, open-source monitoring dashboard built with Spring Boot. A self-contained Spring Boot web application with H2 in-memory database and Thymeleaf server-rendered HTML. Run it locally, deploy it as a self-hosted monitoring dashboard, or [remix it on cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) to make it your own — the whole application (code, design, seeded demo data) ships in this repository under the Apache-2.0 license.

[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE) ![Stack](https://img.shields.io/badge/Stack-Spring%20Boot-3b82f6) [![Built with cenius.ai](https://img.shields.io/badge/Built%20with-cenius.ai-8b5cf6)](https://cenius.ai)

[![Open in cenius.ai](https://img.shields.io/badge/▶%20Open%20%26%20edit%20in-cenius.ai-8b5cf6?style=for-the-badge)](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot)

> **▶ [Open & edit in cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot)** — one click to an editable workspace: describe changes in plain English, get an instant preview, one-click deploy and host. Modifications made on the platform come with full rebrand & relicense rights.

_Local clone? See [Quick start](#quick-start) below. cenius.ai is the zero-setup path._

## Demo

![Inventory Web App — monitoring dashboard](.github/media/poster.png)

![Inventory Web App demo — monitoring dashboard built with Spring Boot](.github/media/hero_flagship.gif)

▶ **[Watch the full demo video](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot)** — the complete walkthrough, playing on the project's cenius.ai page · [MP4 file](.github/media/demo.mp4)

## Screenshots

<img src=".github/media/shot-1.png" width="32%" alt="Inventory Web App monitoring dashboard screenshot 1"/> <img src=".github/media/shot-2.png" width="32%" alt="Inventory Web App monitoring dashboard screenshot 2"/> <img src=".github/media/shot-3.png" width="32%" alt="Inventory Web App monitoring dashboard screenshot 3"/>

## Features

- Seed initial inventory items
- View inventory dashboard
- Add inventory item
- Edit inventory item

## Quick start

```bash
./install.sh   # installs dependencies + seeds demo data
```

See [`INSTALL.md`](INSTALL.md) for full setup and usage instructions.

## Usage guide

Once the application is running, access it at `http://localhost:8080` (or the configured port). The following describes the user interface and available actions.

### Dashboard (`/`)

- **Purpose**: View all inventory items.
- **Description**: The main page lists every item with its name and quantity. From here you can navigate to add a new item or edit an existing one.

### Add Item (`/add-item`)

- **Method**: `GET` to view the form, `POST` to submit a new item.
- **Form fields**:
  - `name` (text, required)
  - `quantity` (number, required)
- **Behavior**: On successful submission, the new item is added and the user is redirected to the dashboard.

#### Example

##### View the form
```
curl -X GET http://localhost:8080/add-item
```

##### Submit a new item
```
curl -X POST http://localhost:8080/add-item \
  -d "name=Widget" \
  -d "quantity=10"
```

### Edit Item (`/edit-item/{id}`)

- **Method**: `GET` to view the edit form (pre‑filled with current values), `POST` to update the item.
- **Form fields**:
  - `name` (text)
  - `quantity` (number)
- **Behavior**: After updating, the changes are saved and the user is redirected to the dashboard.

#### Example

##### View the edit form for item with ID 1
```
curl -X GET http://localhost:8080/edit-item/1
```

##### Update item 1
```
curl -X POST http://localhost:8080/edit-item/1 \
  -d "name=Updated Widget" \
  -d "quantity=5"
```

### Error Pages

_Full guide: [`USAGE.md`](USAGE.md)_

## Architecture

Spring Boot application, delivered as a complete, runnable project (38 files). Top-level layout: `src/`. `install.sh` provisions dependencies and seeds demo data, so the app boots with something to show. Setup details live in [`INSTALL.md`](INSTALL.md).

## FAQ

### How do I self-host Inventory Web App?

Clone this repository and run `./install.sh`, then start the app as described in [`INSTALL.md`](INSTALL.md). Inventory Web App is fully self-hostable — no external services are required to try it.

### How do I make Inventory Web App my own brand?

Absolutely. [Open it on cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) and remix it there — platform modifications come with full rebrand and relicense rights over your derivative, so the result is entirely yours.

### Is there a no-code way to modify Inventory Web App?

Describe what you want changed on [cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) — no code editing needed; the platform produces a fresh build you can download and deploy.

### What is Inventory Web App built with?

The app is built with Spring Boot. What you see in this repo is the full production source, demo data included. Highlights include add inventory item.

### Can I use Inventory Web App in a commercial project?

Yes. The code is Apache-2.0-licensed — use it, modify it, and ship it commercially. See [LICENSE](LICENSE).

## License & rebranding

Released under the [Apache License 2.0](LICENSE) (© 2026 Cenius AI) — free for personal and commercial use. The Cenius name/logo are trademarks (see NOTICE).

**Need a customized version?** [Remix this app on cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) — modifications made on the platform come with **full rebrand & relicense rights** over your derivative.

## Built with cenius.ai

This entire application — code, design, seeded demo data — was generated on **[cenius.ai](https://cenius.ai)** from a plain-English description.

- 🚀 [Build your own app on cenius.ai](https://cenius.ai)
- 🎛️ [Remix Inventory Web App on the marketplace](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) — open it in a workspace, prompt for changes, and ship your own version.

More open-source apps: [the Cenius-ai catalog](https://github.com/Cenius-ai) · [showcase index](https://github.com/Cenius-ai/showcase)
