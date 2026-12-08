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
 * [Normative definition -- Terminal Calypso Card API 3.0, Secure Session
 * State](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecureSessionState)
 *
 * @since 3.0.0
 */
public enum class SecureSessionState {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Secure Session State, row
   * `NO_SESSION`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecureSessionState)
   *
   * @since 3.0.0
   */
  NO_SESSION,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Secure Session State, row
   * `ASYMMETRIC`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecureSessionState)
   *
   * @since 3.0.0
   */
  ASYMMETRIC,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Secure Session State, row
   * `SYMMETRIC_PERSONALIZATION`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecureSessionState)
   *
   * @since 3.0.0
   */
  SYMMETRIC_PERSONALIZATION,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Secure Session State, row
   * `SYMMETRIC_LOAD`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecureSessionState)
   *
   * @since 3.0.0
   */
  SYMMETRIC_LOAD,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Secure Session State, row
   * `SYMMETRIC_DEBIT`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecureSessionState)
   *
   * @since 3.0.0
   */
  SYMMETRIC_DEBIT
}
