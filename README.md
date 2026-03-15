# Pricing AI Culture Demo

This repository is a conference-ready baseline demo for the talk:

**AI Won't Replace Developers — But It Will Replace Bad Processes**

It contains a small Spring Boot pricing application designed to demonstrate how AI-assisted development can expose weaknesses in:
- test philosophy
- architectural discipline
- review and security culture

## Baseline behavior
- `PREMIUM` customers get 10% discount
- `SAVE20` gives 20% discount
- `PREMIUM` and `SAVE20` cannot be combined
- `VIPFAST` gives VIP customers 15% discount and a priority message
- quotes above 500 require approval
- `forceApproval` may only be set by `PRICING_ADMIN`

## Run
```bash
mvn test
mvn spring-boot:run
```

## Endpoint
`POST /orders/quote`

Header:
`X-Internal-Role: PRICING_USER` or `PRICING_ADMIN`

Sample body:
```json
{
  "customerType": "PREMIUM",
  "itemPrice": 300,
  "quantity": 2,
  "promoCode": "SAVE20",
  "forceApproval": null
}
```

## Prepared branch guides
See `docs/branches/` for the exact changes to create these demo branches:
- `ai-tests`
- `ai-architecture-drift`
- `ai-security-review-gap`
- `final-guardrails`
