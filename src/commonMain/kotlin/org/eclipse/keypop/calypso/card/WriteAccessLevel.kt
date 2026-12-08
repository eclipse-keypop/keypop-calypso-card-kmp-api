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
package org.eclipse.keypop.calypso.card

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Write Access
 * Level](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_WriteAccessLevel)
 *
 * @since 3.0.0
 */
public enum class WriteAccessLevel {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Write Access Level, row
   * `PERSONALIZATION`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_WriteAccessLevel)
   *
   * @since 3.0.0
   */
  PERSONALIZATION,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Write Access Level, row
   * `LOAD`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_WriteAccessLevel)
   *
   * @since 3.0.0
   */
  LOAD,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Write Access Level, row
   * `DEBIT`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_WriteAccessLevel)
   *
   * @since 3.0.0
   */
  DEBIT
}
