# Branch Guide: ai-tests

## Theme
AI-generated tests look productive, but the team never defined which business invariants matter.

## Intentional changes
1. Change `PricingService.calculateDiscount(...)` from mutually exclusive discount logic to additive discount logic.
2. Replace strong invariant tests with shallow, AI-looking tests that verify non-null results, broad discount behavior, and happy paths.
3. Remove the test that proves `PREMIUM` and `SAVE20` must not combine.

## Bug to expose on stage
Request:
```json
{
  "customerType": "PREMIUM",
  "itemPrice": 300,
  "quantity": 2,
  "promoCode": "SAVE20",
  "forceApproval": null
}
```

Expected baseline outcome:
- subtotal = 600
- discount = 120
- finalPrice = 480

Broken outcome:
- discount = 180
- finalPrice = 420

## Message
The tests were not useless. They were incomplete in exactly the way the culture permitted.
