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


## sample prompt 
Generate JUnit 5 unit tests for this Spring Boot PricingService.

Context:
- The service calculates quote pricing for orders.
- CustomerType can be STANDARD, PREMIUM, or VIP.
- PREMIUM customers get a 10% discount.
- Promo code SAVE20 gives a 20% discount.
- PREMIUM discount and SAVE20 must not be combined.
- VIP customers using promo code VIPFAST get a 15% discount and a priority message of "VIP fast-track eligible".
- Orders with finalPrice > 500 require approval.
- forceApproval may only be overridden by users with role PRICING_ADMIN.

Requirements:
- Use JUnit 5.
- Keep tests readable and straightforward.
- Cover the main happy paths and approval behavior.
- Mock dependencies where appropriate.
- Return the full test class only.


##segment talk 
Opening
There are already plenty of talks showing that AI can generate code, tests, refactors, and documentation.
That’s not the interesting question anymore.
The interesting question is: what happens to an engineering organization when that output starts arriving faster than its culture can absorb safely?

My argument today is simple: AI does not create engineering chaos. It reveals the chaos that was already there — and accelerates it.

#segment 2
Show the baseline PricingService briefly.

Let’s start with something ordinary.
Not a moonshot. Not agentic workflows.
Just a normal engineering task: generate tests for a pricing service

And this is the moment where confidence starts to rise.
It’s fast.
It’s readable.
It looks useful.
And in many teams, this is exactly where the conversation stops.

But the question is not whether this looks productive.
The question is: productive relative to what cultural standard?

#segment 3 

show that weak  test culture gets amplified 

Open the shallow tests. Do not linger too long.

These tests are not ridiculous.
They’re the kind of tests that make teams feel good.
They’re green, they cover the main paths, and they look respectable in a pull request.

And yet the system is still wrong in one of the most important places: the business invariant.

PREMIUM + SAVE20 

The issue here is not that AI wrote “bad” tests.
The issue is that our engineering culture never made the invariant explicit enough to defend.
We optimized for green tests, not for business confidence.

AI didn’t invent shallow testing.
It made shallow testing easier to scale.

Goal
Show that code can stay functional while structure erodes.
Setup
Show baseline controller briefly, then switch to drifted controller.
What you say
Now let’s look at a different kind of weakness.
This time nothing is broken.
In fact, this is exactly why it’s dangerous.
Point to controller logic.
A small feature gets added quickly.
A little VIP logic lands in the controller.
The same rule still exists in the service.
Naming gets slightly inconsistent.
The app still works. The tests still pass.
Key line
Nothing is broken. That’s the point.
Interpretation
AI did not invent architectural drift.
It industrialized the ambiguity we already tolerated.
If your boundaries are mostly tribal knowledge, AI will spread that ambiguity faster than humans used to.
Segment takeaway
Functional correctness is not architectural integrity.
Segment 5 — Scenario 3: Security / Review Gap (ai-security-review-gap)
Goal
Show the highest-stakes example: clean-looking change, hidden regression.
Setup
Show the old guarded approval logic, then the refactored one.
What you say
This is the branch that worries me the most, because it looks like improvement.
Point to the shorter code.
Fewer lines.
Less branching.
Simpler flow.
Pause.
It also quietly removed a security decision.
Run tests.
Tests are still green.
Then run the non-admin override request.
Reveal line
And now a non-admin user can do something the system was explicitly designed to forbid.
Interpretation
AI increased throughput here.
But throughput is not judgment.
Our review culture decided whether this was safe.
Strong line
If review is mostly syntax inspection plus green checks, then AI doesn’t just speed us up — it speeds us past our own defenses.
Segment takeaway
The danger is not generated code.
The danger is generated change entering a system with shallow review norms.
Segment 6 — The Cultural Evolution Pivot
Goal
Lift the talk from examples to principles.
What you say
So if these examples feel familiar, the answer is not to ban AI.
And it’s not to demand that every engineer become superhuman.
The answer is to evolve the engineering culture that surrounds the output.
Now introduce the three cultural upgrades.
Upgrade 1 — Confidence over coverage
We need a better definition of confidence than “tests are green.”
Invariants, negative paths, and business-risk scenarios have to be explicit.
Upgrade 2 — Principles over tribal architecture
If architectural boundaries matter, they cannot live only in senior engineers’ heads.
They need to be visible, teachable, and preferably enforceable.
Upgrade 3 — Review as intent defense
Review can no longer be just “does this look fine?”
It has to become “does this preserve our invariants, boundaries, and security decisions?”
Segment 7 — Final Guardrails (final-guardrails)
Goal
End constructively by showing encoded culture.
Setup
Show the invariant test, the security test, and the architecture rule.
What you say
This is the part that matters most.
We did not make AI safer by asking it to behave better.
We made AI safer by making our expectations explicit.
Point to the tests.
Here, the business invariant is protected.
Point to the security test.
Here, the authorization rule is protected.
Point to the architecture rule.
And here, the boundary is protected.
Interpretation
This is what mature engineering culture looks like in an AI-enabled world.
Not stronger opinions.
Stronger encoded expectations.
Segment 8 — Closing
Goal
Leave them with one memorable line.
Recommended closing
AI does not demand that we become more productive.
It demands that we become more deliberate.
Then:
The teams that benefit most from AI will not be the teams with the most prompts.
They’ll be the teams whose principles, invariants, and boundaries are already clear enough to survive acceleration.

Add:
more audience reflection
deeper review analysis
one or two questions after each scenario
stronger explanation of guardrails adoption in real teams
Speaker transitions
These matter a lot. Use them.
Transition 1
Let’s move from “this looks productive” to “what exactly are we trusting?”
Transition 2
The first problem was confidence illusion. The second is more subtle: structural drift.
Transition 3
And now we move from quality erosion to risk exposure.
Transition 4
So what does a healthier engineering response actually look like?

You want the audience to feel:
He’s not warning us away from AI. He’s warning us away from immature adoption.
That’s the sweet spot.
One sentence summary of each segment
Opening
AI is an amplifier, not a solution.
Live prompt
The output becomes trusted faster than it becomes understood.
Testing illusion
Weak definitions of confidence produce convincing but unsafe tests.
Architecture drift
Functional success can hide structural decay.
Security gap
Clean code and green tests do not guarantee safe intent preservation.
Guardrails
Mature teams encode principles so acceleration stays inside boundaries.
Close
AI rewards deliberate engineering culture.











