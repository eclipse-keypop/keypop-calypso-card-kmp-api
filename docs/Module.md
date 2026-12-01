# Module Keypop Calypso Card KMP API

Kotlin Multiplatform transcription of the **Terminal Calypso Card API** specification proposed by the
[Calypso Networks Association](https://calypsonet.org/), part of the [Keypop](https://keypop.org/) open-source
project hosted by the [Eclipse Foundation](https://www.eclipse.org/).

This API selects Calypso cards and runs transactions with them: reading and writing files and counters,
stored-value operations, PIN handling, and secure sessions in symmetric or PKI mode. It is the largest of the
Terminal APIs. It declares no behaviour and carries no platform-specific code -- everything lives in the common
source set.

The [UML class diagram of the specification](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#sec_class_diagram) gives the overall
picture; the signatures below give the Kotlin one.

## Reading this documentation

Each type and each operation carries a link to its **normative definition** in the specification, and nothing
more. The descriptions are deliberately not duplicated here: the specification is the reference, and a copy
would age silently as the specification is corrected.

Those links target the `latest-3.0` alias of the published specification, which always resolves to the latest
patch of that minor version: this library and the specification share their major and minor version, each
advancing its own patch level.

- [Specification of the Terminal Calypso Card API](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/)
- [All Terminal API specifications](https://docs.terminal-api.calypsonet.org/)

## Structure

Five packages, following the logical namespaces of the specification: `calypso.card` holds the entry point and
the tags, `calypso.card.card` what a selected card exposes, `calypso.card.spi` the two services the application
supplies, `calypso.card.transaction` the transaction managers, their security settings and the errors, and
`calypso.card.transaction.spi` the markers a crypto extension implements.

The transaction managers form a hierarchy whose fluent operations return the receiver's own type. The
specification writes that `Self`; Kotlin expresses it, as Java does, with a recursive type parameter --
`TransactionManager<T : TransactionManager<T>>` -- threaded down to the leaves.

Three interfaces extend their counterparts in the Terminal Reader API, which this module therefore carries to
its consumers as an `api` dependency.

## Platforms

Published for the **JVM** -- which also serves Android, the artifact being a Java 8 jar -- and for **iOS**
(`iosArm64`, `iosSimulatorArm64`, `iosX64`).
