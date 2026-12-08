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
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `productType`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_productType)
   *
   * @since 3.0.0
   */
  public val productType: CalypsoCardProductType

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isHce`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isHce)
   *
   * @since 3.0.0
   */
  public val isHce: Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isHceTokenValid`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isHceTokenValid)
   *
   * @since 3.0.0
   */
  public val isHceTokenValid: Boolean?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `hceTokenExpiryLocalEpochSeconds`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_hceTokenExpiryLocalEpochSeconds)
   *
   * @since 3.0.0
   */
  public val hceTokenExpiryLocalEpochSeconds: Long?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isDfInvalidated`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isDfInvalidated)
   *
   * @since 3.0.0
   */
  public val isDfInvalidated: Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isRevoked`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isRevoked)
   *
   * @since 3.0.0
   */
  public val isRevoked: Boolean?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `dfName`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_dfName)
   *
   * @since 3.0.0
   */
  public val dfName: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `applicationSerialNumber`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_applicationSerialNumber)
   *
   * @since 3.0.0
   */
  public val applicationSerialNumber: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `startupInfoRawData`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_startupInfoRawData)
   *
   * @since 3.0.0
   */
  public val startupInfoRawData: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `platform`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_platform)
   *
   * @since 3.0.0
   */
  public val platform: Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `applicationType`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_applicationType)
   *
   * @since 3.0.0
   */
  public val applicationType: Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `applicationSubtype`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_applicationSubtype)
   *
   * @since 3.0.0
   */
  public val applicationSubtype: Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `softwareIssuer`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_softwareIssuer)
   *
   * @since 3.0.0
   */
  public val softwareIssuer: Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `softwareVersion`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_softwareVersion)
   *
   * @since 3.0.0
   */
  public val softwareVersion: Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `softwareRevision`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_softwareRevision)
   *
   * @since 3.0.0
   */
  public val softwareRevision: Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `sessionModification`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_sessionModification)
   *
   * @since 3.0.0
   */
  public val sessionModification: Byte

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `traceabilityInformation`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_traceabilityInformation)
   *
   * @since 3.0.0
   */
  public val traceabilityInformation: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `cardPublicKey`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_cardPublicKey)
   *
   * @since 3.0.0
   */
  public val cardPublicKey: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `cardCertificate`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_cardCertificate)
   *
   * @since 3.0.0
   */
  public val cardCertificate: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `caCertificate`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_caCertificate)
   *
   * @since 3.0.0
   */
  public val caCertificate: ByteArray

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `directoryHeader`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_directoryHeader)
   *
   * @since 3.0.0
   */
  public val directoryHeader: DirectoryHeader?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `files`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_files)
   *
   * @since 3.0.0
   */
  public val files: Set<ElementaryFile>

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isDfRatified`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isDfRatified)
   *
   * @since 3.0.0
   */
  public val isDfRatified: Boolean?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `transactionCounter`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_transactionCounter)
   *
   * @since 3.0.0
   */
  public val transactionCounter: Int?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isPkiModeSupported`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isPkiModeSupported)
   *
   * @since 3.0.0
   */
  public val isPkiModeSupported: Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isExtendedModeAvailable`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isExtendedModeAvailable)
   *
   * @since 3.0.0
   */
  public val isExtendedModeAvailable: Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isRatificationOnDeselectSupported`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isRatificationOnDeselectSupported)
   *
   * @since 3.0.0
   */
  public val isRatificationOnDeselectSupported: Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isPinFeatureSupported`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isPinFeatureSupported)
   *
   * @since 3.0.0
   */
  public val isPinFeatureSupported: Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isPinBlocked`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isPinBlocked)
   *
   * @since 3.0.0
   */
  public val isPinBlocked: Boolean?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `remainingPinAttempts`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_remainingPinAttempts)
   *
   * @since 3.0.0
   */
  public val remainingPinAttempts: Int?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `isSvFeatureSupported`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_isSvFeatureSupported)
   *
   * @since 3.0.0
   */
  public val isSvFeatureSupported: Boolean

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `svBalance`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_svBalance)
   *
   * @since 3.0.0
   */
  public val svBalance: Int?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `lastSvTransactionNumber`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_lastSvTransactionNumber)
   *
   * @since 3.0.0
   */
  public val lastSvTransactionNumber: Int?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `svLoadLogRecord`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_svLoadLogRecord)
   *
   * @since 3.0.0
   */
  public val svLoadLogRecord: SvLoadLogRecord?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `svLoadLogRecordRawData`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_svLoadLogRecordRawData)
   *
   * @since 3.0.0
   */
  public val svLoadLogRecordRawData: ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `lastSvDebitLogRecord`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_lastSvDebitLogRecord)
   *
   * @since 3.0.0
   */
  public val lastSvDebitLogRecord: SvDebitLogRecord?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `lastSvDebitLogRecordRawData`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_lastSvDebitLogRecordRawData)
   *
   * @since 3.0.0
   */
  public val lastSvDebitLogRecordRawData: ByteArray?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `allSvDebitLogRecords`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_allSvDebitLogRecords)
   *
   * @since 3.0.0
   */
  public val allSvDebitLogRecords: List<SvDebitLogRecord>

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0,
   * `allSvDebitLogRecordsRawData`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#prop_CalypsoCard_allSvDebitLogRecordsRawData)
   *
   * @since 3.0.0
   */
  public val allSvDebitLogRecordsRawData: List<ByteArray>

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, File By
   * SFI](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_fileBySfi)
   *
   * @since 3.0.0
   */
  public fun fileBySfi(sfi: Byte): ElementaryFile?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, File By
   * LID](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_fileByLid)
   *
   * @since 3.0.0
   */
  public fun fileByLid(lid: Short): ElementaryFile?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Counter Values By
   * SFI](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_counterValuesBySfi)
   *
   * @since 3.0.0
   */
  public fun counterValuesBySfi(sfi: Byte): Map<Int, Int>?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Counter Values By
   * LID](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_counterValuesByLid)
   *
   * @since 3.0.0
   */
  public fun counterValuesByLid(lid: Short): Map<Int, Int>?

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Matching Record
   * Numbers](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCard_matchingRecordNumbers)
   *
   * @since 3.0.0
   */
  public fun matchingRecordNumbers(commandId: Int): List<Int>?
}
