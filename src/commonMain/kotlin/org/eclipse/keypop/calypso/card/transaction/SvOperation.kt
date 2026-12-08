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
package org.eclipse.keypop.calypso.card.transaction

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, SV
 * Operation](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvOperation)
 *
 * @since 3.0.0
 */
public enum class SvOperation {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, SV Operation, row
   * `RELOAD`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvOperation)
   *
   * @since 3.0.0
   */
  RELOAD,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, SV Operation, row
   * `DEBIT_UNDEBIT`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvOperation)
   *
   * @since 3.0.0
   */
  DEBIT_UNDEBIT
}
