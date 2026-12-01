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
 * [Normative definition -- Terminal Calypso Card API 3.0, Security
 * Settings](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecuritySettings)
 *
 * @since 3.0.0
 */
public interface SecuritySettings<T : SecuritySettings<T>> {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Authorize Expired HCE
   * Token](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecuritySettings_authorizeExpiredHceToken)
   *
   * @since 3.0.0
   */
  public fun authorizeExpiredHceToken(): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Authorize File Not Found
   * Error](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecuritySettings_authorizeFileNotFoundError)
   *
   * @since 3.0.0
   */
  public fun authorizeFileNotFoundError(): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Authorize Record Not Found
   * Error](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecuritySettings_authorizeRecordNotFoundError)
   *
   * @since 3.0.0
   */
  public fun authorizeRecordNotFoundError(): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Authorize Revoked
   * Card](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecuritySettings_authorizeRevokedCard)
   *
   * @since 3.0.0
   */
  public fun authorizeRevokedCard(): T
}
