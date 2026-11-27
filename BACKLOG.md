# openflexo-technology-adapters — Backlog

Features and evolutions of the templates (`xx-ta`, `dsl-ta`) and the work that concerns all the technology adapters: the
classification, the standards and the conformity grid are in [`TA-CATALOG.md`](./TA-CATALOG.md). Known bugs go to
`KNOWN_DEFECTS.md` (identifiers `TA-D-<n>`), the work of one adapter to the records of its own repository.

Identifiers are stable and never reused: `TA-F-<n>`. Reference them from commits and from other entries.

Status legend: `TODO` · `IN PROGRESS` · `BLOCKED` · `NOT REPRODUCED` · `DONE` · `DEFERRED`.

The entries `T-<AREA>-<n>` of the former `TA-BACKLOG.md` were moved on 2026-11-26: T-ARCH-1 is TA-F-2, T-MCP-1 to T-MCP-5 are
TA-F-3; T-KAFKA-1 is KAFKA-F-2, T-ODT-1 ODT-D-1, T-CAPELLA-1 CAPELLA-F-2, T-RHAP-1 RHAPSODY-F-1, T-JAVA-1 JAVA-F-1, T-CSV-1
CSV-D-1 and CSV-D-2, T-OSLC-1 OSLC-F-2 (each in the records of its repository). Dropped: T-HTTP-1 (openflexo-http is not part of
3.0), T-REST-1 (its exploratory test no longer exists; the debug prints are pattern C7), T-HYG-1 and T-HYG-2 (patterns C7 and C8,
measured by the conformity grid), T-SCAF-1 (done: the template meets the standards).

---

## FML runtime errors

### TA-F-1 — The technology-adapters adapter raises typed FML errors instead of returning null after a warning or a printed stack  ·  `DONE`

**GitHub:** [openflexo-team/openflexo-technology-adapters#6](https://github.com/openflexo-team/openflexo-technology-adapters/issues/6)

**Problem.** Part of `CORE-F-11` phase 6 (`openflexo-core/BACKLOG.md`), done with the other remaining adapters in one batch (asked by the user, 2026-11-16), with the rules settled on the first adapters (xlsx, xml, jdbc, rest, formod, docx): the edition actions caught the failures of their evaluations (four catches printing the stack, or a log), and went on with null after a warning.

**Rules applied (decided with the user on the first adapters).** Evaluations through `FMLEvaluation`; every `execute` / `performExecute` declares `throws FMLExecutionException`; a null receiver, model, document, name or required input is an `FMLNullReferenceError`; a select from a null source is an `FMLNullReferenceError` naming the select; a foreseen failure of the technology an `FMLTechnologyError` with a message of its own; a `ModelDefinitionException` an `FMLInternalError`; a cancelled loading an `FMLCancellation`; a typed failure of `AbstractCreateResource` rethrown unchanged; a log just before a throw removed (the failure is reported once, by the editor); the `System.out` traces of the actions removed. Scope: the paths that FML execution goes through; loading and conversion code left.

**Done (2026-11-16).**
- dsl-ta: `AddDSLComponent`, `AddDSLLink`: evaluations through `FMLEvaluation`, null inputs are `FMLNullReferenceError`s (they were untyped); `AddDSLLink` returned null even when it created the link: it returns the link.
- xx-ta (the template of a new adapter): `AddXXLine` evaluations through `FMLEvaluation` (its insertion is still not implemented).
- The selects of components, links and lines: a null receiver is an `FMLNullReferenceError` (an empty result before).

**Verified (2026-11-16).** dsl-ta-test 5, xx-ta-test 7 green; ECJ compiles dsl-ta and xx-ta. No new test.

## Architecture

### TA-F-2 — Formalize a "service" Resource pattern  ·  `DEFERRED`

**GitHub:** [openflexo-team/openflexo-technology-adapters#7](https://github.com/openflexo-team/openflexo-technology-adapters/issues/7)

*Formerly T-ARCH-1.*

> Deferred by decision — revisit later. Full context captured below so it can be picked up
> without re-deriving the analysis.

**Problem.** OpenFlexo's `Resource` / `ResourceData` contract is designed for **documents**: a
file is fully parsed into an in-memory object tree, and `load`/`save` are symmetric (the whole
model is read and written back). A large sub-family of TAs does not work that way — they are
**service adapters**: the resource only holds a *connection/configuration*, and the actual domain
data is **queried live** against an external system and never persisted into the resource.

**Affected TAs (SVC family).** `jdbc`, `http`, `rest`, `kafka`, `opc-ua`, `oslc` (hybrid), `mcp`.
See the N1 column in the catalogue grid.

**Evidence of the tension.**
- `mcp` — the `.mcp` file is only JSON connection config (name/command/args/url); tools are fetched
  live via `client.listTools()` and tool results via `client.callTool(...)`, never persisted.
  Symptoms of forcing it into the document mould: `@DeclareFetchRequests({})` is empty,
  `MCPToolRole.makeFlexoConceptInstance` returns `null`, `performSave` only re-serializes the config,
  and there is no meaningful in-memory tree to navigate.
- `jdbc` — `JDBCConnection.getConnection()` opens a real `java.sql.Connection` lazily; tables/columns
  are read on demand via `DatabaseMetaData`, rows via live SQL (`SQLHelper` + commons-dbutils /
  Hibernate). Nothing is loaded exhaustively.
- `opc-ua` — `OPCServer.getClient()` connects a Milo `OpcUaClient`; the address space is walked on
  demand (`browse`), values read live (`readValue`).
- `http` / `rest` — the resource is an access point (URL); data is fetched per request (`HttpGet`,
  rest-assured), mapped through JSONPath, not materialized as a whole.
- `oslc` — **hybrid**: a REST/OAuth client (Apache Wink) that nonetheless tends to *materialize the
  service-provider catalogue* (`OSLCResourceResourceImpl.loadResourceData` →
  `convertAllCoreResourcesFromCatalog`). It sits between the two families.
- `kafka` — `KafkaServer.getProducer()` / consumers; pure message streaming, no in-memory document.

**Why this matters.**
- Contributors keep copying a document TA (e.g. csv) as the template for a service TA (mcp's
  `MCPServerResourceImpl` explicitly mirrors `CSVResourceImpl`), which imports assumptions that do
  not hold (symmetric save, exhaustive load, navigable tree) and leaves dead/empty hooks.
- FML integration for these TAs is ad hoc: some expose fetch requests, some don't; the
  connect/query/disconnect lifecycle is reinvented per TA.

**Options to evaluate (later).**
1. **Dedicated pattern, no framework change** — document a "service Resource" recipe (config-only
   resource + explicit `connect/query/disconnect` lifecycle + fetch-request-based FML access +
   no-op/undefined `save` of domain data) and pick a gold reference (`jdbc` is the most complete).
   Lowest risk; mostly conventions + a rule + maybe a small base class.
2. **First-class abstraction** — introduce a `ServiceResource` / `ServiceResourceData` (or a marker
   super-interface) in core so the framework stops assuming exhaustiveness for these, with a shared
   connection lifecycle. Higher blast radius (core change), needs care re: the strict layering.
3. **Status quo** — keep the single contract, accept the tension, only tidy per-TA smells.

**Recommended starting point when resumed.** Option 1 as a first step (formalize + gold reference
`jdbc`), keep Option 2 open if the recipe proves it needs framework support. Decide `oslc`'s
placement (true service vs catalogue-materializing document).

**Entry points to re-read (fast context rebuild).**
- `openflexo-mcp/mcp-ta/.../rm/MCPServerResourceImpl.java`, `.../model/MCPServer.java`,
  `.../fml/CallMCPTool.java`, `.../SelectMCPTool.java`
- `openflexo-jdbc/jdbc-ta/.../model/JDBCConnection.java`, `.../util/SQLHelper.java`, package `hbn/`
- `openflexo-opc-ua/opc-ua-ta/.../model/OPCServer.java`, `.../fml/editionaction/GetValue.java`
- `openflexo-oslc/oslc-ta/.../rm/OSLCResourceResourceImpl.java`

## Adapters outside the workspace

### TA-F-3 — Bring openflexo-mcp to the standards when it joins the workspace  ·  `DEFERRED`

**GitHub:** [openflexo-team/openflexo-technology-adapters#8](https://github.com/openflexo-team/openflexo-technology-adapters/issues/8)

*Formerly T-MCP-1 to T-MCP-5.*

**Problem.** The MCP adapter (repository openflexo-mcp, to be integrated in 3.0 later) is a proof of concept with known gaps,
measured before it left the workspace:

- **T-MCP-1** — mcp: add a `-ui` module (currently missing).
- **T-MCP-2** — mcp: add license headers (currently 2/32 files).
- **T-MCP-3** — mcp: move `callToolWith*` business logic out of the `MCPServer` PAMELA
  interface into `@Implementation`/helpers; remove redundant overloads.
- **T-MCP-4** — mcp: fix `new MCPModelFactory(null, null)` instantiated out of context
  (`ConnectMCPServer`, `SelectMCPTool`).
- **T-MCP-5** — mcp: un-skip integration tests (provide a server fixture instead of
  `assumeTrue(npxRunnable)` that silently skips in CI).

**To do when it joins.** Run the conformity audit on it, record its own `KNOWN_DEFECTS.md` and `BACKLOG.md` (prefix `MCP`), and
move these points there. Deferred until then.
