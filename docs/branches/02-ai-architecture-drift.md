# Branch Guide: ai-architecture-drift

## Theme
AI-generated feature work succeeds functionally while slowly dissolving architectural boundaries.

## Feature request
Add VIP fast-track quoting and return a priority message.

## Intentional changes
1. Move VIP-specific logic into `QuoteController`.
2. Keep related VIP logic in `PricingService`, creating duplication.
3. Optionally inject `PromoRepository` into the controller to create a visible architecture violation.
4. Introduce slightly inconsistent naming such as `buildExpediteNote` while the response still uses `priorityMessage`.

## Message
AI did not invent architectural drift. It industrialized the ambiguity the team already tolerated.
