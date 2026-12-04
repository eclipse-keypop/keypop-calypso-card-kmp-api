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
package org.eclipse.keypop.calypso.card.card

import org.eclipse.keypop.reader.selection.spi.IsoSmartCard

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Calypso
 * Card](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCard)
 *
 * @since 3.0.0
 */
public interface CalypsoCard : IsoSmartCard {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Product
   * Type](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getProductType)
   *
   * @since 3.0.0
   */
  public fun getProductType(): CalypsoCardProductType

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is
   * HCE](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isHce)
   *
   * @since 3.0.0
   */
  public fun isHce(): Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is HCE Token
   * Valid](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isHceTokenValid)
   *
   * @since 3.0.0
   */
  public fun isHceTokenValid(): Boolean?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get HCE Token Expiry Local Epoch
   * Seconds](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getHceTokenExpiryLocalEpochSeconds)
   *
   * @since 3.0.0
   */
  public fun getHceTokenExpiryLocalEpochSeconds(): Long?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is DF
   * Invalidated](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isDfInvalidated)
   *
   * @since 3.0.0
   */
  public fun isDfInvalidated(): Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is
   * Revoked](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isRevoked)
   *
   * @since 3.0.0
   */
  public fun isRevoked(): Boolean?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get DF
   * Name](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getDfName)
   *
   * @since 3.0.0
   */
  public fun getDfName(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Application Serial
   * Number](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getApplicationSerialNumber)
   *
   * @since 3.0.0
   */
  public fun getApplicationSerialNumber(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Startup Info Raw
   * Data](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getStartupInfoRawData)
   *
   * @since 3.0.0
   */
  public fun getStartupInfoRawData(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get
   * Platform](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getPlatform)
   *
   * @since 3.0.0
   */
  public fun getPlatform(): Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Application
   * Type](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getApplicationType)
   *
   * @since 3.0.0
   */
  public fun getApplicationType(): Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Application
   * Subtype](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getApplicationSubtype)
   *
   * @since 3.0.0
   */
  public fun getApplicationSubtype(): Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Software
   * Issuer](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getSoftwareIssuer)
   *
   * @since 3.0.0
   */
  public fun getSoftwareIssuer(): Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Software
   * Version](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getSoftwareVersion)
   *
   * @since 3.0.0
   */
  public fun getSoftwareVersion(): Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Software
   * Revision](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getSoftwareRevision)
   *
   * @since 3.0.0
   */
  public fun getSoftwareRevision(): Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Session
   * Modification](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getSessionModification)
   *
   * @since 3.0.0
   */
  public fun getSessionModification(): Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Traceability
   * Information](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getTraceabilityInformation)
   *
   * @since 3.0.0
   */
  public fun getTraceabilityInformation(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Card Public
   * Key](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getCardPublicKey)
   *
   * @since 3.0.0
   */
  public fun getCardPublicKey(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Card
   * Certificate](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getCardCertificate)
   *
   * @since 3.0.0
   */
  public fun getCardCertificate(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get CA
   * Certificate](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getCaCertificate)
   *
   * @since 3.0.0
   */
  public fun getCaCertificate(): ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Directory
   * Header](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getDirectoryHeader)
   *
   * @since 3.0.0
   */
  public fun getDirectoryHeader(): DirectoryHeader?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get File By
   * SFI](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getFileBySfi)
   *
   * @since 3.0.0
   */
  public fun getFileBySfi(sfi: Byte): ElementaryFile?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get File By
   * LID](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getFileByLid)
   *
   * @since 3.0.0
   */
  public fun getFileByLid(lid: Short): ElementaryFile?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get
   * Files](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getFiles)
   *
   * @since 3.0.0
   */
  public fun getFiles(): Set<ElementaryFile>

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Counter Values By
   * SFI](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getCounterValuesBySfi)
   *
   * @since 3.0.0
   */
  public fun getCounterValuesBySfi(sfi: Byte): Map<Int, Int>?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Counter Values By
   * LID](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getCounterValuesByLid)
   *
   * @since 3.0.0
   */
  public fun getCounterValuesByLid(lid: Short): Map<Int, Int>?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Matching Record
   * Numbers](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getMatchingRecordNumbers)
   *
   * @since 3.0.0
   */
  public fun getMatchingRecordNumbers(commandId: Int): List<Int>?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is DF
   * Ratified](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isDfRatified)
   *
   * @since 3.0.0
   */
  public fun isDfRatified(): Boolean?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Transaction
   * Counter](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getTransactionCounter)
   *
   * @since 3.0.0
   */
  public fun getTransactionCounter(): Int?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is PKI Mode
   * Supported](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isPkiModeSupported)
   *
   * @since 3.0.0
   */
  public fun isPkiModeSupported(): Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is Extended Mode
   * Available](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isExtendedModeAvailable)
   *
   * @since 3.0.0
   */
  public fun isExtendedModeAvailable(): Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is Ratification On Deselect
   * Supported](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isRatificationOnDeselectSupported)
   *
   * @since 3.0.0
   */
  public fun isRatificationOnDeselectSupported(): Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is PIN Feature
   * Supported](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isPinFeatureSupported)
   *
   * @since 3.0.0
   */
  public fun isPinFeatureSupported(): Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is PIN
   * Blocked](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isPinBlocked)
   *
   * @since 3.0.0
   */
  public fun isPinBlocked(): Boolean?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Remaining PIN
   * Attempts](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getRemainingPinAttempts)
   *
   * @since 3.0.0
   */
  public fun getRemainingPinAttempts(): Int?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is SV Feature
   * Supported](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_isSvFeatureSupported)
   *
   * @since 3.0.0
   */
  public fun isSvFeatureSupported(): Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get SV
   * Balance](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getSvBalance)
   *
   * @since 3.0.0
   */
  public fun getSvBalance(): Int?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Last SV Transaction
   * Number](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getLastSvTransactionNumber)
   *
   * @since 3.0.0
   */
  public fun getLastSvTransactionNumber(): Int?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get SV Load Log
   * Record](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getSvLoadLogRecord)
   *
   * @since 3.0.0
   */
  public fun getSvLoadLogRecord(): SvLoadLogRecord?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get SV Load Log Record Raw
   * Data](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getSvLoadLogRecordRawData)
   *
   * @since 3.0.0
   */
  public fun getSvLoadLogRecordRawData(): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Last SV Debit Log
   * Record](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getLastSvDebitLogRecord)
   *
   * @since 3.0.0
   */
  public fun getLastSvDebitLogRecord(): SvDebitLogRecord?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Last SV Debit Log Record Raw
   * Data](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getLastSvDebitLogRecordRawData)
   *
   * @since 3.0.0
   */
  public fun getLastSvDebitLogRecordRawData(): ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get All SV Debit Log
   * Records](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getAllSvDebitLogRecords)
   *
   * @since 3.0.0
   */
  public fun getAllSvDebitLogRecords(): List<SvDebitLogRecord>

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get All SV Debit Log Records Raw
   * Data](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_getAllSvDebitLogRecordsRawData)
   *
   * @since 3.0.0
   */
  public fun getAllSvDebitLogRecordsRawData(): List<ByteArray>
}
