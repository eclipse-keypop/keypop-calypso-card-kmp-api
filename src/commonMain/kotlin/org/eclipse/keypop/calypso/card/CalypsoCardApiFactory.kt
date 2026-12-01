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

import org.eclipse.keypop.calypso.card.card.CalypsoCard
import org.eclipse.keypop.calypso.card.card.CalypsoCardSelectionExtension
import org.eclipse.keypop.calypso.card.spi.CardRevocationStatusProvider
import org.eclipse.keypop.calypso.card.spi.HceTimeProvider
import org.eclipse.keypop.calypso.card.transaction.AsymmetricCryptoSecuritySettings
import org.eclipse.keypop.calypso.card.transaction.FreeTransactionManager
import org.eclipse.keypop.calypso.card.transaction.SecureExtendedModeTransactionManager
import org.eclipse.keypop.calypso.card.transaction.SecurePkiModeTransactionManager
import org.eclipse.keypop.calypso.card.transaction.SecureRegularModeTransactionManager
import org.eclipse.keypop.calypso.card.transaction.SymmetricCryptoSecuritySettings
import org.eclipse.keypop.calypso.card.transaction.spi.AsymmetricCryptoCardTransactionManagerFactory
import org.eclipse.keypop.calypso.card.transaction.spi.SymmetricCryptoCardTransactionManagerFactory
import org.eclipse.keypop.reader.CardReader

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card API
 * Factory](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardApiFactory)
 *
 * @since 3.0.0
 */
public interface CalypsoCardApiFactory {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Create Asymmetric Crypto Security
   * Settings](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardApiFactory_createAsymmetricCryptoSecuritySettings)
   *
   * @since 3.0.0
   */
  public fun createAsymmetricCryptoSecuritySettings(
      cryptoCardTransactionManagerFactory: AsymmetricCryptoCardTransactionManagerFactory
  ): AsymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Create Calypso Card Selection
   * Extension](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardApiFactory_createCalypsoCardSelectionExtension)
   *
   * @since 3.0.0
   */
  public fun createCalypsoCardSelectionExtension(): CalypsoCardSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Create Free Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardApiFactory_createFreeTransactionManager)
   *
   * @since 3.0.0
   */
  public fun createFreeTransactionManager(
      cardReader: CardReader,
      card: CalypsoCard
  ): FreeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Create Secure Extended Mode Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardApiFactory_createSecureExtendedModeTransactionManager)
   *
   * @since 3.0.0
   */
  public fun createSecureExtendedModeTransactionManager(
      cardReader: CardReader,
      card: CalypsoCard,
      securitySettings: SymmetricCryptoSecuritySettings
  ): SecureExtendedModeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Create Secure PKI Mode Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardApiFactory_createSecurePkiModeTransactionManager)
   *
   * @since 3.0.0
   */
  public fun createSecurePkiModeTransactionManager(
      cardReader: CardReader,
      card: CalypsoCard,
      securitySettings: AsymmetricCryptoSecuritySettings
  ): SecurePkiModeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Create Secure Regular Mode Transaction
   * Manager](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardApiFactory_createSecureRegularModeTransactionManager)
   *
   * @since 3.0.0
   */
  public fun createSecureRegularModeTransactionManager(
      cardReader: CardReader,
      card: CalypsoCard,
      securitySettings: SymmetricCryptoSecuritySettings
  ): SecureRegularModeTransactionManager

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Create Symmetric Crypto Security
   * Settings](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardApiFactory_createSymmetricCryptoSecuritySettings)
   *
   * @since 3.0.0
   */
  public fun createSymmetricCryptoSecuritySettings(
      cryptoCardTransactionManagerFactory: SymmetricCryptoCardTransactionManagerFactory
  ): SymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Set Card Revocation Status
   * Provider](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardApiFactory_setCardRevocationStatusProvider)
   *
   * @since 3.0.0
   */
  public fun setCardRevocationStatusProvider(
      provider: CardRevocationStatusProvider
  ): CalypsoCardApiFactory

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Set HCE Time
   * Provider](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardApiFactory_setHceTimeProvider)
   *
   * @since 3.0.0
   */
  public fun setHceTimeProvider(provider: HceTimeProvider): CalypsoCardApiFactory
}
