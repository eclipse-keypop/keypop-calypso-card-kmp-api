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
 * [Normative definition -- Terminal Calypso Card API 3.0, Secure Extended Mode Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecureExtendedModeTransactionManager)
 *
 * @since 3.0.0
 */
public interface SecureExtendedModeTransactionManager :
    SecureSymmetricCryptoTransactionManager<SecureExtendedModeTransactionManager> {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Activate
   * Encryption](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureExtendedModeTransactionManager_prepareActivateEncryption)
   *
   * @since 3.0.0
   */
  public fun prepareActivateEncryption(): SecureExtendedModeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Deactivate
   * Encryption](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureExtendedModeTransactionManager_prepareDeactivateEncryption)
   *
   * @since 3.0.0
   */
  public fun prepareDeactivateEncryption(): SecureExtendedModeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Early Mutual
   * Authentication](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureExtendedModeTransactionManager_prepareEarlyMutualAuthentication)
   *
   * @since 3.0.0
   */
  public fun prepareEarlyMutualAuthentication(): SecureExtendedModeTransactionManager
}
