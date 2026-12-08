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

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, File
 * Header](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_FileHeader)
 *
 * @since 3.0.0
 */
public data class FileHeader(
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, File Header, row
     * `lid`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_FileHeader)
     *
     * @since 3.0.0
     */
    val lid: Short,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, File Header, row
     * `dfStatus`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_FileHeader)
     *
     * @since 3.0.0
     */
    val dfStatus: Byte?,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, File Header, row
     * `efType`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_FileHeader)
     *
     * @since 3.0.0
     */
    val efType: ElementaryFileType,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, File Header, row
     * `recordsNumber`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_FileHeader)
     *
     * @since 3.0.0
     */
    val recordsNumber: Int,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, File Header, row
     * `recordSize`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_FileHeader)
     *
     * @since 3.0.0
     */
    val recordSize: Int,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, File Header, row
     * `accessConditions`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_FileHeader)
     *
     * @since 3.0.0
     */
    val accessConditions: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, File Header, row
     * `keyIndexes`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_FileHeader)
     *
     * @since 3.0.0
     */
    val keyIndexes: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, File Header, row
     * `sharedReference`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_FileHeader)
     *
     * @since 3.0.0
     */
    val sharedReference: Short?
) {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 3.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is FileHeader) return false
    return lid == other.lid &&
        dfStatus == other.dfStatus &&
        efType == other.efType &&
        recordsNumber == other.recordsNumber &&
        recordSize == other.recordSize &&
        accessConditions.contentEquals(other.accessConditions) &&
        keyIndexes.contentEquals(other.keyIndexes) &&
        sharedReference == other.sharedReference
  }

  /** @since 3.0.0 */
  override fun hashCode(): Int {
    var result = lid.hashCode()
    result = 31 * result + (dfStatus?.hashCode() ?: 0)
    result = 31 * result + efType.hashCode()
    result = 31 * result + recordsNumber.hashCode()
    result = 31 * result + recordSize.hashCode()
    result = 31 * result + accessConditions.contentHashCode()
    result = 31 * result + keyIndexes.contentHashCode()
    result = 31 * result + (sharedReference?.hashCode() ?: 0)
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals], the generated one printing the identity of
   * an array rather than its contents. Rendered in uppercase hexadecimal.
   *
   * @since 3.0.0
   */
  override fun toString(): String =
      "FileHeader(" +
          "lid=$lid" +
          ", dfStatus=$dfStatus" +
          ", efType=$efType" +
          ", recordsNumber=$recordsNumber" +
          ", recordSize=$recordSize" +
          ", accessConditions=${accessConditions.toHexString(HexFormat.UpperCase)}" +
          ", keyIndexes=${keyIndexes.toHexString(HexFormat.UpperCase)}" +
          ", sharedReference=$sharedReference)"
}
