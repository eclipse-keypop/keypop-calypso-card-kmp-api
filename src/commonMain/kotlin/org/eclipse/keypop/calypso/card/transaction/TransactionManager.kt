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

import org.eclipse.keypop.calypso.card.GetDataTag
import org.eclipse.keypop.calypso.card.PutDataTag
import org.eclipse.keypop.calypso.card.SelectFileControl
import org.eclipse.keypop.reader.transaction.spi.IsoCardTransactionManager

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Transaction
 * Manager](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_TransactionManager)
 *
 * @since 3.0.0
 */
public interface TransactionManager<T : TransactionManager<T>> : IsoCardTransactionManager {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Exchanged
   * APDUs](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_getExchangedApdus)
   *
   * @since 3.0.0
   */
  public fun getExchangedApdus(): List<ByteArray>

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Secure Session
   * State](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_getSecureSessionState)
   *
   * @since 3.0.0
   */
  public fun getSecureSessionState(): SecureSessionState

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Append
   * Record](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareAppendRecord)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareAppendRecord(sfi: Byte, recordData: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Change
   * PIN](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareChangePin)
   *
   * @since 3.0.0
   */
  public fun prepareChangePin(newPin: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Check PIN
   * Status](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareCheckPinStatus)
   *
   * @since 3.0.0
   */
  public fun prepareCheckPinStatus(): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Decrease
   * Counter](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareDecreaseCounter)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareDecreaseCounter(sfi: Byte, counterNumber: Int, decValue: Int): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Decrease
   * Counters](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareDecreaseCounters)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareDecreaseCounters(sfi: Byte, decrementValues: Map<Int, Int>): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Generate Asymmetric Key
   * Pair](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareGenerateAsymmetricKeyPair)
   *
   * @since 3.0.0
   */
  public fun prepareGenerateAsymmetricKeyPair(): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Get
   * Data](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareGetData)
   *
   * @since 3.0.0
   */
  public fun prepareGetData(tag: GetDataTag): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Increase
   * Counter](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareIncreaseCounter)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareIncreaseCounter(sfi: Byte, counterNumber: Int, incValue: Int): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Increase
   * Counters](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareIncreaseCounters)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareIncreaseCounters(sfi: Byte, incrementValues: Map<Int, Int>): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Put
   * Data](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_preparePutData)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun preparePutData(tag: PutDataTag, data: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Read
   * Binary](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareReadBinary)
   *
   * @since 3.0.0
   */
  public fun prepareReadBinary(sfi: Byte, offset: Int, nbBytesToRead: Int): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Read
   * Counter](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareReadCounter)
   *
   * @since 3.0.0
   */
  public fun prepareReadCounter(sfi: Byte, nbCountersToRead: Int): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Read
   * Record](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareReadRecord)
   *
   * @since 3.0.0
   */
  public fun prepareReadRecord(sfi: Byte, recordNumber: Int): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Read
   * Records](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareReadRecords)
   *
   * @since 3.0.0
   */
  public fun prepareReadRecords(
      sfi: Byte,
      fromRecordNumber: Int,
      toRecordNumber: Int,
      recordSize: Int
  ): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Read Records
   * Partially](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareReadRecordsPartially)
   *
   * @since 3.0.0
   */
  public fun prepareReadRecordsPartially(
      sfi: Byte,
      fromRecordNumber: Int,
      toRecordNumber: Int,
      offset: Int,
      nbBytesToRead: Int
  ): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Search
   * Records](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareSearchRecords)
   *
   * @since 3.0.0
   */
  public fun prepareSearchRecords(commandId: Int, data: SearchCommandData): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Select File By
   * Control](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareSelectFileByControl)
   *
   * @since 3.0.0
   */
  public fun prepareSelectFileByControl(selectFileControl: SelectFileControl): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Select File By
   * LID](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareSelectFileByLid)
   *
   * @since 3.0.0
   */
  public fun prepareSelectFileByLid(lid: Short): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Set
   * Counter](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareSetCounter)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareSetCounter(sfi: Byte, counterNumber: Int, newValue: Int): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare SV Read All
   * Logs](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareSvReadAllLogs)
   *
   * @since 3.0.0
   */
  public fun prepareSvReadAllLogs(): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Update
   * Binary](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareUpdateBinary)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareUpdateBinary(sfi: Byte, offset: Int, data: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Update
   * Record](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareUpdateRecord)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareUpdateRecord(sfi: Byte, recordNumber: Int, recordData: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Verify
   * PIN](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareVerifyPin)
   *
   * @since 3.0.0
   */
  public fun prepareVerifyPin(pin: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Write
   * Binary](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareWriteBinary)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareWriteBinary(sfi: Byte, offset: Int, data: ByteArray): T

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Write
   * Record](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_TransactionManager_prepareWriteRecord)
   *
   * @throws SessionBufferOverflowException
   * @since 3.0.0
   */
  @Throws(SessionBufferOverflowException::class)
  public fun prepareWriteRecord(sfi: Byte, recordNumber: Int, recordData: ByteArray): T
}
