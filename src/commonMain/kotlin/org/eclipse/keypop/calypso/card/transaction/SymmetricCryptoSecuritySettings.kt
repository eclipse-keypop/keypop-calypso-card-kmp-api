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

import org.eclipse.keypop.calypso.card.WriteAccessLevel
import org.eclipse.keypop.reader.TerminalApiException

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Symmetric Crypto Security
 * Settings](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SymmetricCryptoSecuritySettings)
 *
 * @since 3.0.0
 */
public interface SymmetricCryptoSecuritySettings :
    SecuritySettings<SymmetricCryptoSecuritySettings> {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Enable Multiple
   * Session](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_enableMultipleSession)
   *
   * @since 3.0.0
   */
  public fun enableMultipleSession(): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Enable Ratification
   * Mechanism](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_enableRatificationMechanism)
   *
   * @since 3.0.0
   */
  public fun enableRatificationMechanism(): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Enable PIN Plain
   * Transmission](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_enablePinPlainTransmission)
   *
   * @since 3.0.0
   */
  public fun enablePinPlainTransmission(): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Enable SV Load And Debit
   * Log](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_enableSvLoadAndDebitLog)
   *
   * @since 3.0.0
   */
  public fun enableSvLoadAndDebitLog(): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Authorize SV Negative
   * Balance](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_authorizeSvNegativeBalance)
   *
   * @since 3.0.0
   */
  public fun authorizeSvNegativeBalance(): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Disable Read On Session
   * Opening](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_disableReadOnSessionOpening)
   *
   * @since 3.0.0
   */
  public fun disableReadOnSessionOpening(): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Assign
   * KIF](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_assignKif)
   *
   * @since 3.0.0
   */
  public fun assignKif(
      writeAccessLevel: WriteAccessLevel,
      kvc: Byte,
      kif: Byte
  ): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Assign Default
   * KIF](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_assignDefaultKif)
   *
   * @since 3.0.0
   */
  public fun assignDefaultKif(
      writeAccessLevel: WriteAccessLevel,
      kif: Byte
  ): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Assign Default
   * KVC](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_assignDefaultKvc)
   *
   * @since 3.0.0
   */
  public fun assignDefaultKvc(
      writeAccessLevel: WriteAccessLevel,
      kvc: Byte
  ): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Add Authorized Session
   * Key](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_addAuthorizedSessionKey)
   *
   * @since 3.0.0
   */
  public fun addAuthorizedSessionKey(kif: Byte, kvc: Byte): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Add Authorized SV
   * Key](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_addAuthorizedSvKey)
   *
   * @since 3.0.0
   */
  public fun addAuthorizedSvKey(kif: Byte, kvc: Byte): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Set PIN Verification Ciphering
   * Key](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_setPinVerificationCipheringKey)
   *
   * @since 3.0.0
   */
  public fun setPinVerificationCipheringKey(kif: Byte, kvc: Byte): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Set PIN Modification Ciphering
   * Key](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_setPinModificationCipheringKey)
   *
   * @since 3.0.0
   */
  public fun setPinModificationCipheringKey(kif: Byte, kvc: Byte): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Init Crypto Context For Next
   * Transaction](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SymmetricCryptoSecuritySettings_initCryptoContextForNextTransaction)
   *
   * @throws CryptoException
   * @throws CryptoCommunicationException
   * @since 3.0.0
   */
  @Throws(TerminalApiException::class) public fun initCryptoContextForNextTransaction()
}
