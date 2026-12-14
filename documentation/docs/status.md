# Project status

Regulus is pre-1.0 and not yet published to Maven Central. Parts of these docs describe the
target design. This page says what the code does today (December 2026), so you can read the rest
of the site with that in mind. Open work is on the
[roadmap board](https://github.com/orgs/esploro-group/projects/1).

## Works today, with tests

- **Regulation profiles**: EU AI Act, GDPR, UK GDPR, DORA, NIS2, FCA SYSC, PRA SS1/23 and SS2/21,
  NHS DSPT, EHDS (`regulus-ai-compliance`). Clause citations are under domain review
  ([#14](https://github.com/esploro-group/regulus/issues/14),
  [#15](https://github.com/esploro-group/regulus/issues/15)).
- **Governance framework catalogues**: NIST AI RMF and the 600-1 GenAI Profile, ISO/IEC 42001,
  23894 and 23053, and the Statement of Applicability generator (`regulus-ai-governance`).
- **Decision logic behind the controls**: `DefaultPolicyEngine`, the PII patterns in
  `BuiltInPatterns`, `KillSwitchStore`, `ModelRegistry`, `AuditSink`
  (`regulus-ai-adk-plugins`).
- **Tamper-evident audit chain**: `HashChainAuditChain` seals events with a SHA-256 hash chain,
  and `regulus audit verify <chain.jsonl>` checks a chain offline.
- **Identity**: the canonical `Identity` model, the OIDC adapter and `OidcSecurityContextFilter`,
  and identity-gated dual control in `regulus-ai-kill-switch`.
- **ADK services**: the session, memory and artifact service wrappers check data residency at
  construction; `RegulusRetentionEventCompactor`; `RegulusComplianceBaseComputer`.
- **GRC adapters**: ServiceNow IRM, OneTrust, MetricStream, webhook, Kafka, stdout. Unit tests
  cover construction and the stdout and webhook paths, not live vendor APIs.
- **Tooling**: the CLI (`regulus init`, `regulus doctor`, `regulus audit verify`) and the Gradle
  plugin tasks.

## Not wired up yet

- **ADK plugins.** `RegulusPolicyPlugin`, `RegulusPrivacyPlugin`, `RegulusAuditPlugin`,
  `RegulusKillSwitchPlugin`, `RegulusModelRiskPlugin` and `RegulusDataResidencyPlugin` hold their
  configuration but do not override any ADK callback, and nothing registers them with an ADK
  `Runner`. An agent behaves the same with or without them. The plugin pages describe the intended
  behaviour. Tracked in [#4](https://github.com/esploro-group/regulus/issues/4).
- **RFC 9421 signing for A2A calls.** `HttpMessageSignatureSigner.sign()` and `verify()` throw.
  Tracked in [#22](https://github.com/esploro-group/regulus/issues/22).
- **Per-event audit signatures.** The chain records a key id but never signs. Tracked in
  [#23](https://github.com/esploro-group/regulus/issues/23).
- **The scaffolded `/chat` endpoint** is a stub that echoes the request. It does not call a model.

## Not published yet

- Maven Central (`group.esploro:*`), the Gradle Plugin Portal (`group.esploro.compliance`) and the
  GHCR demo image. Build from source and use `./gradlew publishToMavenLocal`; see
  [Install the CLI](getting-started/install-cli.md) and
  [#6](https://github.com/esploro-group/regulus/issues/6).
- The released CLI jar (v0.2.1) predates the move to `group.esploro`. Projects it scaffolds depend
  on `com.neullabs` coordinates that were never published and will not build.
- This docs site is not deployed yet ([#11](https://github.com/esploro-group/regulus/issues/11));
  read it on GitHub or build it locally with `mkdocs serve` in `documentation/`.
