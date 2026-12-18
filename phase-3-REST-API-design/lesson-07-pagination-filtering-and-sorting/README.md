# Lesson 7: Pagination, Filtering and Sorting

## Overview

This lesson covers techniques used by REST APIs to retrieve large datasets efficiently and allow clients to control the records they receive.

## Learning Objectives

- Understand pagination.
- Implement page and limit query parameters.
- Calculate database offsets.
- Filter records using query parameters.
- Sort records using ascending and descending order.
- Combine pagination, filtering and sorting.
- Understand offset and cursor pagination.

## 1. Pagination

Pagination divides large collections into smaller groups called pages.

Example:

```http
GET /api/products?page=1&limit=10
```

- `page`: requested page.
- `limit`: maximum records per page.

### Offset calculation

```text
offset = (page - 1) * limit
```

Example:

```text
page = 3
limit = 10

offset = (3 - 1) * 10
offset = 20
```

The database skips 20 records and returns the next 10.

## 2. Pagination Response

Example:

```json
{
  "data": [
    {
      "id": 15,
      "name": "Laptop",
      "price": 750000
    },
    {
      "id": 16,
      "name": "Keyboard",
      "price": 45000
    }
  ],
  "pagination": {
    "currentPage": 2,
    "pageSize": 10,
    "totalItems": 45,
    "totalPages": 5
  }
}
```

Pagination metadata helps frontend applications build navigation controls.

## 3. Filtering

Filtering returns records that match specified conditions.

Examples:

```http
GET /api/products?category=electronics
```

```http
GET /api/products?minPrice=100000
```

```http
GET /api/products?inStock=true
```

Multiple filters can be combined:

```http
GET /api/products?category=phone&minPrice=100000&inStock=true
```

## 4. Sorting

Sorting controls the order of returned records.

Ascending:

```http
GET /api/products?sortBy=price&order=asc
```

Descending:

```http
GET /api/products?sortBy=price&order=desc
```

Common sorting fields:

- `name`
- `price`
- `createdAt`

### SQL sorting

Ascending:

```sql
SELECT * FROM products
ORDER BY price ASC;
```

Descending:

```sql
SELECT * FROM products
ORDER BY price DESC;
```

Only allow approved sorting fields and directions to prevent unsafe SQL construction.

## 5. SQL Pagination

```sql
SELECT * FROM products
LIMIT 10 OFFSET 20;
```

- `LIMIT 10`: return at most 10 records.
- `OFFSET 20`: skip the first 20 records.

## 6. Combining SQL Operations

```sql
SELECT * FROM products
WHERE price >= 50000
ORDER BY price ASC
LIMIT 10 OFFSET 10;
```

This query:

1. Filters products costing at least 50,000.
2. Sorts by price from cheapest to most expensive.
3. Skips the first 10 records.
4. Returns the next 10 records.

## 7. Offset vs Cursor Pagination

| Offset pagination | Cursor pagination |
|---|---|
| Uses page and limit | Uses a cursor/token |
| Easy to implement | Suitable for large changing datasets |
| Large offsets can become expensive | Can be more efficient with suitable indexes |
| Records may shift between pages | Supports continuation from a defined position |

## 8. API Design Best Practices

- Set a reasonable default page size.
- Enforce a maximum page size.
- Reject invalid page numbers and limits.
- Use consistent sorting, preferably with a unique tie-breaker.
- Whitelist allowed sorting fields.
- Return useful pagination metadata.
- Use database indexes where appropriate.
- Use parameterized SQL queries for user-provided values.

## Key Takeaways

- Pagination controls how many records are returned.
- Filtering restricts results based on conditions.
- Sorting controls the order of results.
- Offset determines where database retrieval starts.
- Cursor pagination uses continuation tokens.
- These features can be combined in one REST API endpoint.

## Assessment Results

- Practical exercises: completed.
- Knowledge check: 8/8 (100%).
- Reinforcement exercise: 3/3 (100%).

**Status: Completed**
