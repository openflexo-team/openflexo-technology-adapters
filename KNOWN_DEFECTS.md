# openflexo-technology-adapters — Known defects

Defects of openflexo-technology-adapters that are known and not fixed yet: symptom, what is verified, how to reproduce. Identifiers are stable and never
reused: `TA-D-<n>`. Fixed defects go to `FIXED_DEFECTS.md`.

Status legend: `TODO` · `IN PROGRESS` · `BLOCKED` · `NOT REPRODUCED` · `DONE` · `DEFERRED`.

---

## DSL template

### TA-D-1 — The DSL template declares its unique fetch requests twice and not the multiple ones  ·  `TODO`

**GitHub:** [openflexo-team/openflexo-technology-adapters#5](https://github.com/openflexo-team/openflexo-technology-adapters/issues/5)

**Symptom.** `DSLModelSlot` declares `@DeclareFetchRequests({ SelectUniqueDSLComponent.class, SelectUniqueDSLComponent.class,
SelectUniqueDSLLink.class, SelectUniqueDSLLink.class })`: `SelectDSLComponent` and `SelectDSLLink`, which exist in
`fml.editionaction`, are not declared, so FML cannot select several components or links. A technology adapter copied from the
template inherits the mistake.

**What is verified (2026-11-26, read).** The declaration above; no script runs a select on the DSL template.

**Direction.** Declare the two multiple fetch requests, and add the `AutomatedTests` scripts that the template lacks.
