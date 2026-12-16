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

import org.eclipse.keypop.calypso.card.transaction.spi.CaCertificate
import org.eclipse.keypop.calypso.card.transaction.spi.CaCertificateParser
import org.eclipse.keypop.calypso.card.transaction.spi.CardCertificateParser
import org.eclipse.keypop.calypso.card.transaction.spi.PcaCertificate
import org.eclipse.keypop.reader.TerminalApiException

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Asymmetric Crypto Security
 * Settings](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_AsymmetricCryptoSecuritySettings)
 *
 * @since 3.0.0
 */
public interface AsymmetricCryptoSecuritySettings :
    SecuritySettings<AsymmetricCryptoSecuritySettings> {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Add PCA
   * Certificate](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_AsymmetricCryptoSecuritySettings_addPcaCertificate)
   *
   * @throws InvalidCertificateException
   * @since 3.0.0
   */
  @Throws(TerminalApiException::class)
  public fun addPcaCertificate(pcaCertificate: PcaCertificate): AsymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Add CA
   * Certificate](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_AsymmetricCryptoSecuritySettings_addCaCertificate)
   *
   * @throws InvalidCertificateException
   * @since 3.0.0
   */
  @Throws(TerminalApiException::class)
  public fun addCaCertificate(caCertificate: CaCertificate): AsymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Add CA Certificate
   * Parser](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_AsymmetricCryptoSecuritySettings_addCaCertificateParser)
   *
   * @since 3.0.0
   */
  public fun addCaCertificateParser(
      caCertificateParser: CaCertificateParser
  ): AsymmetricCryptoSecuritySettings

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Add Card Certificate
   * Parser](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_AsymmetricCryptoSecuritySettings_addCardCertificateParser)
   *
   * @since 3.0.0
   */
  public fun addCardCertificateParser(
      cardCertificateParser: CardCertificateParser
  ): AsymmetricCryptoSecuritySettings
}
