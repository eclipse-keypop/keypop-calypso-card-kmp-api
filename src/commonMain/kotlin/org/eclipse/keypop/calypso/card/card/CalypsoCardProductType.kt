/* **************************************************************************************
 * Copyright (c) 2026 Calypso Networks Association https://calypsonet.org/
 *
 * See the NOTICE file(s) distributed with this work for additional information
 * regarding copyright ownership.
 *
 * This program and the accompanying materials are made available under the terms of the
 * MIT License which is available at https://opensource.org/licenses/MIT
 *
 * SPDX-License-Identifier: MIT
 ************************************************************************************** */
package org.eclipse.keypop.calypso.card.card

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card Product
 * Type](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardProductType)
 *
 * @since 3.0.0
 */
public enum class CalypsoCardProductType {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card Product Type, row
   * `PRIME_REVISION_1`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardProductType)
   *
   * @since 3.0.0
   */
  PRIME_REVISION_1,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card Product Type, row
   * `PRIME_REVISION_2`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardProductType)
   *
   * @since 3.0.0
   */
  PRIME_REVISION_2,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card Product Type, row
   * `PRIME_REVISION_3`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardProductType)
   *
   * @since 3.0.0
   */
  PRIME_REVISION_3,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card Product Type, row
   * `LIGHT`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardProductType)
   *
   * @since 3.0.0
   */
  LIGHT,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card Product Type, row
   * `BASIC`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardProductType)
   *
   * @since 3.0.0
   */
  BASIC,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card Product Type, row
   * `UNKNOWN`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardProductType)
   *
   * @since 3.0.0
   */
  UNKNOWN
}
