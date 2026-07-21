# Usage Guide

Once the application is running, access it at `http://localhost:8080` (or the configured port). The following describes the user interface and available actions.

## Dashboard (`/`)

- **Purpose**: View all inventory items.
- **Description**: The main page lists every item with its name and quantity. From here you can navigate to add a new item or edit an existing one.

## Add Item (`/add-item`)

- **Method**: `GET` to view the form, `POST` to submit a new item.
- **Form fields**:
  - `name` (text, required)
  - `quantity` (number, required)
- **Behavior**: On successful submission, the new item is added and the user is redirected to the dashboard.

### Example

#### View the form
```
curl -X GET http://localhost:8080/add-item
```

#### Submit a new item
```
curl -X POST http://localhost:8080/add-item \
  -d "name=Widget" \
  -d "quantity=10"
```

## Edit Item (`/edit-item/{id}`)

- **Method**: `GET` to view the edit form (pre‑filled with current values), `POST` to update the item.
- **Form fields**:
  - `name` (text)
  - `quantity` (number)
- **Behavior**: After updating, the changes are saved and the user is redirected to the dashboard.

### Example

#### View the edit form for item with ID 1
```
curl -X GET http://localhost:8080/edit-item/1
```

#### Update item 1
```
curl -X POST http://localhost:8080/edit-item/1 \
  -d "name=Updated Widget" \
  -d "quantity=5"
```

## Error Pages

- **404 Not Found**: Displayed when an unknown route or missing item is requested. Template: `src/main/resources/templates/error-404.html`
- **500 Internal Server Error**: Shown if an unexpected server error occurs. Template: `src/main/resources/templates/error-500.html`