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
 * [Normative definition -- Terminal Calypso Card API 3.0, Secure Symmetric Crypto Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SecureSymmetricCryptoTransactionManager)
 *
 * @since 3.0.0
 */
public interface SecureSymmetricCryptoTransactionManager<
    T : SecureSymmetricCryptoTransactionManager<T>> : SecureTransactionManager<T> {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Open Secure
   * Session](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureSymmetricCryptoTransactionManager_prepareOpenSecureSession)
   *
   * @since 3.0.0
   */
  public fun prepareOpenSecureSession(writeAccessLevel: WriteAccessLevel): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare SV
   * Get](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureSymmetricCryptoTransactionManager_prepareSvGet)
   *
   * @since 3.0.0
   */
  public fun prepareSvGet(svOperation: SvOperation): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare SV
   * Reload](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureSymmetricCryptoTransactionManager_prepareSvReload)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(TerminalApiException::class)
  public fun prepareSvReload(amount: Int, date: ByteArray, time: ByteArray, free: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare SV
   * Debit](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureSymmetricCryptoTransactionManager_prepareSvDebit)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(TerminalApiException::class)
  public fun prepareSvDebit(amount: Int, date: ByteArray, time: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare SV
   * Undebit](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureSymmetricCryptoTransactionManager_prepareSvUndebit)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(TerminalApiException::class)
  public fun prepareSvUndebit(amount: Int, date: ByteArray, time: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare
   * Invalidate](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureSymmetricCryptoTransactionManager_prepareInvalidate)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(TerminalApiException::class) public fun prepareInvalidate(): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare
   * Rehabilitate](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureSymmetricCryptoTransactionManager_prepareRehabilitate)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(TerminalApiException::class) public fun prepareRehabilitate(): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Change
   * Key](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_SecureSymmetricCryptoTransactionManager_prepareChangeKey)
   *
   * @since 3.0.0
   */
  public fun prepareChangeKey(
      keyIndex: Int,
      newKif: Byte,
      newKvc: Byte,
      issuerKif: Byte,
      issuerKvc: Byte
  ): T
}
