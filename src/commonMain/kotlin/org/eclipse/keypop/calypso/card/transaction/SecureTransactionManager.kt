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

import org.eclipse.keypop.calypso.card.transaction.spi.CardTransactionCryptoExtension

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Secure Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecureTransactionManager)
 *
 * @since 3.0.0
 */
public interface SecureTransactionManager<T : SecureTransactionManager<T>> : TransactionManager<T> {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Crypto
   * Extension](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureTransactionManager_getCryptoExtension)
   *
   * @since 3.0.0
   */
  public fun getCryptoExtension(): CardTransactionCryptoExtension

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Cancel Secure
   * Session](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureTransactionManager_prepareCancelSecureSession)
   *
   * @since 3.0.0
   */
  public fun prepareCancelSecureSession(): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Close Secure
   * Session](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureTransactionManager_prepareCloseSecureSession)
   *
   * @since 3.0.0
   */
  public fun prepareCloseSecureSession(): T
}
