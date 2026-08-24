# Inventory Web App — Spring Boot monitoring dashboard reference implementation

This repository contains the complete source for **Inventory Web App**, an open-source monitoring dashboard built with Spring Boot. A self-contained Spring Boot web application with H2 in-memory database and Thymeleaf server-rendered HTML. Everything Inventory Web App needs to run is here — code, seed data, install scripts. Apache-2.0-licensed — use Inventory Web App commercially, self-host it, or [remix Inventory Web App on cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) to make it yours.


[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](LICENSE) ![Stack](https://img.shields.io/badge/Stack-Spring%20Boot-3b82f6) [![Built with cenius.ai](https://img.shields.io/badge/Built%20with-cenius.ai-8b5cf6)](https://cenius.ai)

[![Open in cenius.ai](https://img.shields.io/badge/▶%20Open%20%26%20edit%20in-cenius.ai-8b5cf6?style=for-the-badge)](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot)

> **▶ [Open & edit in cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot)** — one click to an editable workspace: describe changes in plain English, get an instant preview, one-click deploy and host. Modifications made on the platform come with full rebrand & relicense rights.

_Local clone? See [Quick start](#quick-start) below. cenius.ai is the zero-setup path._

## Demo

![Inventory Web App — monitoring dashboard](.github/media/poster.png)

![Inventory Web App demo — monitoring dashboard built with Spring Boot](.github/media/hero_flagship.gif)

▶ **[Full demo walkthrough](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot)** — watch it on the project page · [download MP4](.github/media/demo.mp4)

## Screenshots

<img src=".github/media/shot-1.png" width="32%" alt="Inventory Web App monitoring dashboard screenshot 1"/> <img src=".github/media/shot-2.png" width="32%" alt="Inventory Web App monitoring dashboard screenshot 2"/> <img src=".github/media/shot-3.png" width="32%" alt="Inventory Web App monitoring dashboard screenshot 3"/>

## Quick start

```bash
./install.sh   # installs dependencies + seeds demo data
```

See [`INSTALL.md`](INSTALL.md) for full setup and usage instructions.

## Features

- Seed initial inventory items
- View inventory dashboard
- Add inventory item
- Edit inventory item

## Architecture

Spring Boot project, delivered as a complete runnable codebase (25 files). Top-level layout: `src/`. Dependency management and data seeding are both handled by `./install.sh` — run it once, then start the server. Installation walkthrough: [`INSTALL.md`](INSTALL.md).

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

## FAQ

### How do I self-host Inventory Web App?

Clone this repository and run `./install.sh`, then start the app as described in [`INSTALL.md`](INSTALL.md). Inventory Web App is fully self-hostable — no external services are required to try it.

### How do I customise Inventory Web App's branding?

Absolutely. [Open it on cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) and remix it there — platform modifications come with full rebrand and relicense rights over your derivative, so the result is entirely yours.

### Is it OK to ship Inventory Web App as part of a product?

Confirmed free for commercial use — MIT terms let you incorporate, resell, or ship it in any product. [LICENSE](LICENSE).

### What is Inventory Web App built with?

Inventory Web App runs on Spring Boot. This repo holds the full production source: you can inspect every part of it before deploying. Highlights include add inventory item.

### Is there a no-code way to modify Inventory Web App?

Describe what you want changed on [cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) — no code editing needed; the platform produces a fresh build you can download and deploy.

## License & rebranding

Released under the [Apache License 2.0](LICENSE) (© 2026 Cenius AI) — free for personal and commercial use. The Cenius name/logo are trademarks (see NOTICE).

**Need a customized version?** [Remix this app on cenius.ai](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) — modifications made on the platform come with **full rebrand & relicense rights** over your derivative.

## Built with cenius.ai

This entire application — code, design, seeded demo data — was generated on **[cenius.ai](https://cenius.ai)** from a plain-English description.

- 🚀 [Build your own app on cenius.ai](https://cenius.ai)
- 🎛️ [Remix Inventory Web App on the marketplace](https://cenius.ai/marketplace/p/inventory-web-app?ref=gh&utm_campaign=inventory-web-app-spring-boot) — open it in a workspace, prompt for changes, and ship your own version.

More open-source apps: [the Cenius-ai catalog](https://github.com/Cenius-ai) · [showcase index](https://github.com/Cenius-ai/showcase)
