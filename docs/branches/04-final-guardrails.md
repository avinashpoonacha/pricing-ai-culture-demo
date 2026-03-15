# Branch Guide: final-guardrails

## Theme
The answer is not better prompts. The answer is a more explicit engineering system.

## Guardrails to add
1. Restore invariant-focused tests such as `shouldNotCombinePremiumAndSave20`.
2. Restore security tests such as `shouldRejectNonAdminApprovalOverride`.
3. Keep the ArchUnit rule that blocks controllers from depending on repositories.
4. Add small, explicit code comments for invariants and security-sensitive behavior.

## Message
AI scales best where engineering culture has already been made explicit.
