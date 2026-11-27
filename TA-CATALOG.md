# OpenFlexo Technology Adapters — Catalogue & classification

This document maps the 24 technology adapters (TAs) of the 3.0 release against a multi-dimensional
set of criteria (nature/capabilities **and** code state), and derives "gold" references per family
plus an upgrade roadmap.

All TAs share the same template (`TechnologyAdapter` + `ModelSlot` + `ResourceFactory` +
`Resource`) but diverge widely in nature and maturity.
This catalogue is **living**: keep it up to date as the adapters evolve.

---

## 1. Classification criteria

### A. Nature (what the TA is / can do)

| Code | Criterion | Values |
|---|---|---|
| **N1** | Resource acquisition model | `DOC` exhaustive document (file fully parsed into a tree, symmetric load/save) · `SVC` queried service (config-only resource, live/ephemeral data) · `HYB` hybrid (service client that materializes a catalogue) |
| **N2** | Model provenance | `NATIF` serialized PAMELA model · `WRAP` wraps an external framework's object graph · `PARSER` dedicated grammar/parser · `CLIENT` protocol client |
| **N3** | Typing / metamodel | `TYPED` instances typed by a metamodel exposed to FML · `STRUCT` fixed hard-coded entity schema · `FLAT` untyped / no domain model |
| **N4** | Directionality | `R` read-only · `R/W` read-write · `R/W+GEN` + generation · `ACT` write = remote action |
| **N5** | FML integration depth (increasing) | `roles/actions` < `+fetch` < `+bindings/path` < `+reflection (VMI/FCI)` |
| **N6** | Technological space | standard-mature · specialized-heavy · aging · custom |

### B. Code state

| Code | Criterion |
|---|---|
| **C1** | Maturity — volume (LOC), git history depth, recency |
| **C2** | Module completeness — presence of `-ui`, `-test`, `-test-rc`, `-parser` |
| **C3** | Functional completeness — real `save` vs stub/placeholder/"Not implemented" |
| **C4** | Test quality — real & numerous / brittle (network) / auto-skipped (`assumeTrue`) / absent |
| **C5** | Conventions — license headers, `logger` vs `System.out`, PAMELA idioms, dead code |
| **C6** | Documentation — README, records (KNOWN_DEFECTS / BACKLOG), javadoc |

---

## 2. Classification grid

| TA | N1 | N2 | N3 | N4 | FML | Maturity | State signals |
|---|---|---|---|---|---|---|---|
| **xml** | DOC | PARSER (XSOM) | TYPED | R/W | reflection | **mature** | license 83/83 ; real tests (ReqIF/OTAWA/XSD) ; JDOM/auto-catch debt |
| emf | DOC | WRAP (EObject) | TYPED | R/W | high | **mature** | 576 commits ; model + metamodel ; structured converters |
| owl | DOC | WRAP (Jena) | TYPED | R/W | high | **mature** | 550 commits ; rich UI ; proven legacy base |
| **diagram** | DOC | NATIVE | STRUCT | R/W+GEN | high | **mature** | 46k LOC ; palettes/specs ; "native PAMELA" reference |
| **docx** | DOC | WRAP (docx4j) | STRUCT | R/W | medium | **mature** | 45 test files (best coverage) ; real WordML save |
| **xlsx** | DOC | WRAP (POI) | STRUCT | R/W+GEN | medium | **mature** | clean PAMELA model ; 15 converters ; generation |
| **jdbc** | SVC | CLIENT | FLAT→ORM | R/W+ACT | reflection | **mature** | dual SQL + Hibernate path ; 324 assertions |
| json | DOC | WRAP (Jackson) | STRUCT | R/W | medium | inter. | cleanest (1 TODO) ; small clean reference |
| markdown | DOC | WRAP (flexmark) | STRUCT | R/W | medium | inter. | clean ; real load/save |
| csv | DOC | PARSER | FLAT | R/W | fetch (broken) | inter. | path bindings broken (CSV-D-1) ; model-slot URI lookup stub (CSV-D-2) |
| pptx | DOC | WRAP (POI/XSLF) | STRUCT | R/W | select+roles | inter. | real `.pptx` (OOXML/XSLF, POI 5.5.1) + PAMELA model ; 9 `.fmlscript` + save round-trip test ; see its README and records |
| pdf | DOC | WRAP (PDFBox) | STRUCT (thin) | R (+save) | low | inter. | 2 entities ; very thin domain model |
| opc-ua | SVC | CLIENT (Milo) | STRUCT | R (no FML SetValue) | medium | inter. | recent/clean, javadoc ; license 20/74 ; embedded test server |
| http *(repository not part of 3.0)* | SVC | CLIENT | FLAT | R + limited write | fetch | inter. | XML-RPC stubbed ; residual FR debug ; brittle tests (GitHub) |
| rest | SVC | CLIENT (rest-assured) | FLAT | R/W (endpoints) | fetch | inter. | modern design but young ; `LeTestQueJexecute` (WIP) |
| oslc | HYB | CLIENT (Wink) | STRUCT | R/W (add/upd/rm) | medium | inter. | 2 modules ; aging lib ; dead code |
| **rhapsody** | DOC | PARSER (SableCC) | STRUCT (rich) | **R (write NOT IMPL)** | medium | inter. debt | 35 entities, large parser ; license 69/147 ; auto-catch |
| java | DOC | WRAP (Spoon) | STRUCT | **R (performSave stub)** | low | inter. weak | read-only AST |
| kafka | SVC | CLIENT | FLAT | R/W stream | low | **POC** | 0 tests ; 2 modules ; clean but unvalidated code |
| odt | DOC | WRAP | STRUCT | **save stubbed** | low | **POC** | 1 test, ~1000 LOC ; non-functional save |
| capella | DOC | `XX*` scaffold | — | R raw text | low | **POC** | unspecialized template ; target format not implemented |
| **mcp** | SVC | CLIENT (JSON-RPC) | FLAT | ACT (call tool) | actions (connect, select, call) | **POC** | ported to 3.0 (2026-11-27) ; typed FML errors ; live-server tests run apart ; no `-ui` module ; see MCP-F-1 |
| b (formod) | DOC | PARSER (SableCC) | STRUCT (rich, 144 entities) | — | roles/actions | **active** (formod) | 2 model slots ; 17 edition actions ; no buildplugin helper ; lives in the formod repository |
| gina | DOC | NATIVE (GINA components) | STRUCT | — | roles/actions | **retired** (removed from 3.0) | replaced by the container-based user interfaces (a `.fib` / `.inspector` in the `.fml` directory) |
| dsl | DOC | PARSER (SableCC) | STRUCT | R | roles/actions/fetch | **template** | parser-based TA template |
| xx | DOC | scaffold | STRUCT | R/W | roles/actions/fetch | **template** | scaffold copied by new TAs |

---

## 3. "Gold" references per family

| Family | Reference | Backups |
|---|---|---|
| Typed / metamodel document | **xml** | emf, owl |
| Native PAMELA document | **diagram** | — |
| Office document R/W | **docx**, **xlsx** | — |
| Small clean document | **json** | markdown |
| Queried service | **jdbc** | opc-ua (recent) |

### Standards and tiers

Every TA converges to the same organisation. Each pattern has an identifier, used in the conformity grid (§6),
in the records and in commit messages. Patterns marked ★ are required for every TA; the others for the
**Active** TAs and the **Template** ones (`xx`, `dsl`). Other statuses: **Frozen** (works, no evolution),
**POC**, **Deprecated**, **Retired**; gina-ta is removed from 3.0. A TA's status is the same in its README and here; the technology-adapter registry of the
website (`src/data/technology-adapters.json`) is aligned on it separately.

- **Repository** — R1★ README (purpose, technology, family, status, FML surface, example, build, records) ·
  R2★ LICENSE · R3★ `KNOWN_DEFECTS.md` + `BACKLOG.md` (+ `FIXED_DEFECTS.md`), identifiers `<PREFIX>-D-n` /
  `<PREFIX>-F-n`, user requests in `BACKLOG.md`, no `KNOWN_ISSUES.md` · R4★ status declared · R5 no leftovers
  (Maven `src/site/`, orphan modules, `.old`, `.fml.xml`, template names in a real TA).
- **Build** — B1 modules `-ta`, `-ta-ui`, `-ta-test`, `-ta-test-rc` (+ `-ta-parser`, `-ta-rc` with its own RC URI) ·
  B2 dependencies through buildplugin helpers only (no hard-coded coordinates, no SNAPSHOT, no open range) ·
  B3 a `<x>Connector()` helper · B4 no dependency on another TA.
- **Code** — C1 package: existing TAs keep theirs, new TAs use `org.openflexo.technologyadapter.<x>`, tests in the
  main package · C2 sub-packages `model`, `rm`, `fml`, `fml.editionaction`, `fml.binding` (+ `metamodel`) ·
  C3 thin TA class · C4 every role/action/fetch request declared once, nothing commented out · C5 PAMELA rules, no
  `new XxxFactory(null, null)` in main code · C6 typed FML errors · C7 `Logger` only (no `System.out/err`, no
  `printStackTrace`) · C8 licence header on every `.java` · C9 javadoc on the TA class, model slots, roles, actions;
  `package-info.java` in new TAs · C10 `save` symmetric to `load` and tested, or an explicit read-only TA.
- **Service TAs** — S1 configuration-only resource · S2 lazy connection, closed on unload · S3 tests on local
  infrastructure only (in-memory DB, embedded server) · S4 secrets through `SecretsService`, never committed.
- **Localization** — L1★ `FlexoLocalization/<Name>TechnologyAdapter/{English,French,Dutch}.dict`, same keys, real values.
- **UI** — U1 controller + icon library registered, module view · U2 inspectors for user-visible objects, roles and
  actions, in `-ui` only · U3 headless validation of every `.fib` / `.inspector` (`GenericFIB*TestCase`, never tagged
  `UITest`); only tests that open a window are tagged `UITest`.
- **Tests** — T1 `AutomatedTests` runner over `TestResourceCenter/AutomatedTests/*.fmlscript` · T2 `PrivateRC`
  descriptor (`http://openflexo.org/<x>-test`), VirtualModels in `TestResourceCenter/FML/` · T3 `<X>ErrorKinds`
  scripts for the typed errors · T4 save round-trip test · T5 no silent skip (`assume*`, `@Ignore` without a record),
  no test that can only fail in CI.
- **Documentation** — D1 README as entry point, test-RC scripts as examples · D2 this catalogue kept current ·
  D3 (later) a user page per Active TA on the website.

---

## 4. Upgrade roadmap

**Priority 1 — POCs to harden / decide**
- **mcp** — add a `-ui` module ; license headers ; move `callToolWith*` logic out of the `MCPServer`
  interface ; fix `new MCPModelFactory(null, null)` ; un-skip tests (server fixture). Decide the
  "service" pattern (§5).
- **kafka** — add tests (`-test`/`-test-rc`), otherwise assume POC status.
- **odt** — implement a real save or explicitly mark it POC.
- **capella** — specialize the `XX*` scaffold (EMF/Sirius format) or drop from scope.

**Priority 2 — Read-only to complete**
- **rhapsody** — implement `write()`. · **java** — implement `performSave`.

**Priority 3 — Targeted gaps**
- **csv** — FML path bindings + `parseAndRetrieveObject`. · **http** — XML-RPC. · **rest** — clean up
  exploratory tests. · **oslc** — migrate off Apache Wink.

**Priority 4 — Cross-cutting hygiene** (C7, C8, C9, B2), applied when a TA is worked on
- Licence headers still missing (main + test sources, 2026-11-26): opc-ua 27, json 24, pdf 14, rest 13, csv 10,
  b 7, diagram 4, oslc 4, and 1–2 files in docx, emf, java, jdbc, kafka, rhapsody, xlsx.
- `System.out/err` and `printStackTrace` in main code: see the `logs` column of §6.

---

## 5. Open question — "service" nature

The `SVC` family (jdbc, http, rest, kafka, opc-ua, oslc, mcp) is in tension with the
`Resource/ResourceData` model designed for documents. To be decided: formalize a dedicated
**service Resource pattern** (config-only resource + fetch requests + connect/query lifecycle) to
frame these TAs, rather than forcing them to look like document resources.

**Deferred** — full analysis and entry points captured in
[`BACKLOG.md`](./BACKLOG.md) → `TA-F-2`.

---

## 6. Conformity grid

Measured on 2026-11-26 from the files of each repository (✓ conforms · ~ partial · ✗ missing).
`logs` = calls to `System.out/err` and `printStackTrace` in main code; `gaps` = number of patterns that
fail for the TA's tier. C6, C10, S\*, T4 and the coverage of U2 need reading the code: not in the grid.

| TA | tier | R1 | R2 | R3 | R4 | R5 | B1 | B2 | B3 | C1 | C4 | C5 | C7 | C8 | L1 | U1 | U3 | T1 | T2 | T3 | T5 | logs | gaps |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| b | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ~ | ✓ | ✗ | ✗ | ✓ | ✓ | ~ | ~ | ~ | ✓ | ✓ | 49 | 8 |
| capella | POC | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✗ | ✗ | ~ | ✓ | ✗ | ✓ | ✓ | ✓ | ~ | ~ | ✓ | ✗ | ✓ | 13 | 0 |
| csv | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ~ | ✗ | ✓ | ✓ | ✓ | ~ | ~ | ✗ | ✓ | 5 | 7 |
| diagram | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✗ | ~ | ✗ | ✗ | 150 | 8 |
| docx | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✗ | ✓ | ✗ | ✓ | 64 | 6 |
| emf | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✗ | ~ | ✗ | ~ | 78 | 8 |
| java | Frozen | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ | ✗ | ✓ | 18 | 0 |
| jdbc | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ~ | 25 | 8 |
| json | Active | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ~ | ~ | ~ | ✗ | ✓ | 25 | 9 |
| kafka | POC | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ~ | ✓ | ✓ | ✓ | ✓ | ~ | ✗ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✓ | 2 | 0 |
| markdown | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✗ | ~ | ~ | ✗ | ✓ | 3 | 7 |
| mcp | POC | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ~ | ✓ | ✗ | ✓ | ✗ | ~ | ✗ | ✓ | ✗ | ✗ | ~ | ~ | ✗ | ✗ | 3 | 0 |
| odt | POC | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✓ | 11 | 0 |
| opc-ua | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✗ | ~ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ~ | ✗ | ✓ | 28 | 8 |
| oslc | Retired | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✓ | 39 | 0 |
| owl | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✗ | ✓ | ✗ | ✓ | ✓ | ✓ | ✓ | ✗ | ~ | ✗ | ✓ | 40 | 7 |
| pdf | Frozen | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ~ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ | ✗ | ✗ | 22 | 0 |
| pptx | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | 0 | 2 |
| rest | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ~ | ✓ | ~ | ✗ | ✓ | ✓ | ✓ | ~ | ~ | ✓ | ~ | 3 | 8 |
| rhapsody | Retired | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ | ✗ | ~ | 42 | 0 |
| dsl | Template | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✗ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✗ | ✓ | 22 | 5 |
| xx | Template | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | 0 | 0 |
| xlsx | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | 30 | 4 |
| xml | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ~ | 51 | 5 |

---

*Method: objective metrics (LOC, git history, license/`System.out` counts, module presence) +
targeted reading of each TA's `*ResourceImpl`, `ResourceFactory`, `TechnologyAdapter` and PAMELA
models. Re-assess whenever an adapter changes significantly.*
