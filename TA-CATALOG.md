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
| **xml** | DOC | PARSER (XSOM) | TYPED | R/W | reflection | **mature** | standards met 2026-11-27 (T5: one `@Ignore` recorded, XML-D-7) ; real tests (ReqIF/OTAWA/XSD) + free save round trip ; typed/XSD save not written, with a warning, until a typed writer exists (XML-D-4) |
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
  B3 a `<x>Connector()` helper · B4 no dependency on another TA ·
  B5★ an entry in `openflexo-vscode/adapters.json` (extension for VS Code and feature for Eclipse), or excluded there with a reason.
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

The standards (patterns R1…T5, tiers) were set on 2026-11-26. Phases 1 to 3 are done: the standards and their audit,
the `xx` scaffold aligned with them, and the base of every TA (README, LICENSE, status, records, issues). What remains is
below, phase by phase; within phase 4, **one TA at a time**, in this order. Re-run the audit (§6) before starting a TA:
it measures the patterns, this list only orders the work. An item without an identifier gets a record (`KNOWN_DEFECTS.md`
or `BACKLOG.md` of the TA, and its issue) when its work starts.

### Phase 4 — flagrant gaps of the Active TAs

**4.1 Unsafe or misleading**
- **oslc** — credentials of a Jazz test server committed in the test resources (OSLC-D-2, S4): check the values
  before anything about it is published.
- **jdbc** — the SQL Server tests fail in CI (T5); `new XxxFactory(null, null)` in main code (C5); `RefreshHbnObject`
  declared under the FML name of `SaveHbnObject` (JDBC-D-1, C4).
- **rest** — the GitHub API tests need the network and are hidden under the UI category (REST-D-1, S3/U3).
- **odt** — an `.odt` never loads and saving one would empty its file (ODT-D-1, C10): fix it, or freeze / retire the TA.

**4.2 Test resource center layout** (T2)
- Move to `TestResourceCenter/{AutomatedTests,FML}`: csv, json, markdown, capella.
- `PrivateRC` descriptor instead of the legacy `META-INF/resourceCenters`: owl, diagram.

**4.3 `.fmlscript` automated tests** (T1, T3 error kinds)
- docx, diagram, emf, owl, rest (rest has its error kinds only).

**4.4 Dictionaries and inspectors** (L1, U2)
- json — no inspector of its own, its inspector test checks the XX template (JSON-D-1); empty dictionary.
- opc-ua — a single localized key.

**4.5 POCs and read-only TAs to harden or decide**
- **mcp** — 3 scripts reference missing VirtualModels (MCP-D-1); standards gaps: no `-ui`, licence headers, logic in
  the `MCPServer` interface, `new MCPModelFactory(null, null)`, hard-coded dependencies (MCP-F-1); move the CSV/OWL
  scenarios to openflexo-integration-tests, as a TA never depends on another (MCP-F-2, B4).
- **kafka** — add tests (`-test` / `-test-rc`) or keep it POC (KAFKA-F-2).
- **capella** — specialize the `XX*` scaffold or drop the adapter (CAPELLA-F-2, CAPELLA-D-1).
- **rhapsody** — implement `write()` (RHAPSODY-F-1). · **java** — implement `performSave` (JAVA-F-1).
- **csv** — FML path bindings and the URI lookup stub (CSV-D-1, CSV-D-2).
- **oslc** — migrate off Apache Wink and the Lyo snapshots (OSLC-F-2, deferred).

**4.6 Leftovers** (R5): orphan module directories `openflexo-jdbc/jdbcconnector*` and `openflexo-kafka/kafkaconnector*`;
check each one before deleting it.

### Phase 5 — progressive hygiene (C7, C8, C9, B2)

Applied when a TA is worked on, never as a big-bang rewrite; the audit is the measure.
- Licence headers still missing (main + test sources, 2026-11-26): opc-ua 27, json 24, pdf 14, rest 13, csv 10,
  b 7, diagram 4, oslc 4, and 1–2 files in docx, emf, java, jdbc, kafka, rhapsody, xlsx.
- `System.out/err` and `printStackTrace` in main code: see the `logs` column of §6.
- Javadoc and `package-info.java` of `model` and `fml` (C9); dependencies through buildplugin helpers only (B2).

### Phase 6 — documentation (D3)

A user page per Active TA on the website (repository `website`), from the TA's README and the scripts of its test
resource center; the statuses of the website's repository map kept in line with this catalogue (R4).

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

Measured on 2026-12-24 from the files of each repository (✓ conforms · ~ partial · ✗ missing).
`logs` = calls to `System.out/err` and `printStackTrace` in main code; `gaps` = number of patterns that
fail for the TA's tier. C6, C10, S\*, T4 and the coverage of U2 need reading the code: not in the grid.

| TA | tier | R1 | R2 | R3 | R4 | R5 | B1 | B2 | B3 | B5 | C1 | C4 | C5 | C7 | C8 | L1 | U1 | U3 | T1 | T2 | T3 | T5 | logs | gaps |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| b | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ~ | ✓ | ✗ | ✗ | ✓ | ✓ | ~ | ~ | ~ | ✓ | ✓ | 49 | 8 |
| capella | POC | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✗ | ✓ | ✗ | ~ | ✓ | ✗ | ✓ | ✓ | ✓ | ~ | ~ | ✓ | ✗ | ✓ | 13 | 0 |
| csv | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ~ | ✗ | ✓ | ✓ | ✓ | ~ | ~ | ✗ | ✓ | 5 | 7 |
| diagram | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✗ | ~ | ✗ | ✗ | 149 | 8 |
| docx | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✗ | ✓ | ✗ | ✓ | 64 | 6 |
| emf | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✗ | ~ | ✗ | ~ | 78 | 8 |
| java | Frozen | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ | ✗ | ✓ | 18 | 0 |
| jdbc | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ~ | 21 | 8 |
| json | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ~ | ~ | ~ | ✗ | ✓ | 25 | 9 |
| kafka | POC | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✗ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✓ | 2 | 0 |
| markdown | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✗ | ~ | ~ | ✗ | ✓ | 3 | 7 |
| mcp | POC | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ~ | ✓ | ✓ | ✗ | ✓ | ✗ | ~ | ✗ | ✓ | ✗ | ✗ | ~ | ~ | ✗ | ✗ | 3 | 0 |
| odt | POC | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ | ✓ | 11 | 0 |
| opc-ua | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✗ | ~ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ~ | ✗ | ✓ | 28 | 8 |
| oslc | Retired | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✓ | 39 | 0 |
| owl | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ✗ | ✓ | ✗ | ✓ | ✓ | ✓ | ✓ | ✗ | ~ | ✗ | ✓ | 40 | 7 |
| pdf | Frozen | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ~ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ | ✗ | ✗ | 22 | 0 |
| pptx | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | 0 | 2 |
| rest | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✓ | ✓ | ~ | ✓ | ~ | ✗ | ✓ | ✓ | ✓ | ~ | ~ | ✓ | ~ | 3 | 8 |
| rhapsody | Retired | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | ✓ | ✗ | ✗ | ✓ | ✓ | ✗ | ✗ | ✓ | ✗ | ~ | 42 | 0 |
| dsl | Template | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✗ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✗ | ✓ | 22 | 5 |
| xx | Template | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | 0 | 0 |
| xlsx | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | 30 | 4 |
| xml | Active | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ~ | 0 | 1 |

---

*Method: objective metrics (LOC, git history, license/`System.out` counts, module presence) +
targeted reading of each TA's `*ResourceImpl`, `ResourceFactory`, `TechnologyAdapter` and PAMELA
models. Re-assess whenever an adapter changes significantly.*
