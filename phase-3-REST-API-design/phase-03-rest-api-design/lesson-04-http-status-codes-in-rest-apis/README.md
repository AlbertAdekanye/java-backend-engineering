# Lesson 4: HTTP Status Codes in REST APIs

## Overview

HTTP status codes communicate the outcome of an HTTP request. They help clients understand whether a request succeeded, failed, or requires additional action.

## Learning Objectives

- Understand HTTP status code categories.
- Identify common success status codes.
- Understand client and server errors.
- Differentiate 400, 401, 403, 404, 409 and 422.
- Select appropriate status codes when designing REST APIs.

## 1. HTTP Status Code Categories

| Range | Category | Description |
|---|---|---|
| 1xx | Informational | Request processing continues |
| 2xx | Success | Request succeeded |
| 3xx | Redirection | Further action is required |
| 4xx | Client Error | Problem with the request |
| 5xx | Server Error | Server-side failure |

## 2. Successful Responses (2xx)

| Code | Name | Description |
|---|---|---|
| 200 | OK | Request succeeded |
| 201 | Created | New resource created |
| 202 | Accepted | Request accepted for later processing |
| 204 | No Content | Successful request with no response body |

Examples:

- GET /products → 200 OK
- POST /products → 201 Created
- DELETE /products/15 → 204 No Content

## 3. Client Errors (4xx)

| Code | Name | Description |
|---|---|---|
| 400 | Bad Request | Invalid or malformed request |
| 401 | Unauthorized | Missing or invalid authentication |
| 403 | Forbidden | Authenticated user lacks permission |
| 404 | Not Found | Requested resource doesn't exist |
| 405 | Method Not Allowed | HTTP method isn't supported |
| 409 | Conflict | Request conflicts with current resource state |
| 422 | Unprocessable Content | Request is valid JSON but violates validation or business rules |

### Important distinctions

**401 vs 403**

- 401: The server cannot authenticate the user.
- 403: The server knows the user but denies permission.

**400 vs 422**

- 400: The request is malformed or invalid.
- 422: The request is understandable but its content cannot be processed under the API's rules.

## 4. Server Errors (5xx)

| Code | Name | Description |
|---|---|---|
| 500 | Internal Server Error | Unexpected server-side failure |
| 502 | Bad Gateway | Invalid response from an upstream server |
| 503 | Service Unavailable | Server temporarily unavailable |
| 504 | Gateway Timeout | Upstream server did not respond in time |

Production APIs should avoid exposing stack traces, database credentials and internal implementation details.

## 5. Inventory API Examples

| Scenario | Status |
|---|---|
| Retrieve a product | 200 |
| Create a product | 201 |
| Delete a product without a response body | 204 |
| Invalid request | 400 |
| User not authenticated | 401 |
| User lacks permission | 403 |
| Product doesn't exist | 404 |
| Duplicate SKU | 409 |
| Negative quantity violates validation | 422 |
| Unexpected database exception | 500 |

## Assessment

- Practical exercise: 8/8
- Knowledge check: 5/5
- Final reinforcement: Correct

**Status: Completed**