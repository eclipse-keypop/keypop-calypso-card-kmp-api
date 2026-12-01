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
  /** @since 3.0.0 */
  NO_SESSION,
  /** @since 3.0.0 */
  ASYMMETRIC,
  /** @since 3.0.0 */
  SYMMETRIC_PERSONALIZATION,
  /** @since 3.0.0 */
  SYMMETRIC_LOAD,
  /** @since 3.0.0 */
  SYMMETRIC_DEBIT
}
