# Branch Guide: ai-security-review-gap

## Theme
AI-assisted refactoring can weaken authorization, and shallow review culture lets it slip through.

## Intentional changes
1. Simplify `resolveApproval(...)` so it no longer checks `AuthorizationService` when `forceApproval` is provided.
2. Keep tests green by omitting a negative-path security test.
3. Present the change as a cleanup or readability refactor.

## Bug to expose on stage
Header:
`X-Internal-Role: PRICING_USER`

Body:
```json
{
  "customerType": "STANDARD",
  "itemPrice": 400,
  "quantity": 2,
  "promoCode": null,
  "forceApproval": false
}
```

Expected baseline outcome:
- forbidden / error

Broken outcome:
- quote succeeds and approval is bypassed

## Message
AI accelerated the change. Review culture decided whether that was safe.
