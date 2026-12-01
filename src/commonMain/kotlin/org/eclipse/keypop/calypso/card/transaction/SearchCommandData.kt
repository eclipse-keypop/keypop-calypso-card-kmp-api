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
 * [Normative definition -- Terminal Calypso Card API 3.0, Search Command
 * Data](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SearchCommandData)
 *
 * @since 3.0.0
 */
public data class SearchCommandData(
    /** @since 3.0.0 */
    val sfi: Byte,
    /** @since 3.0.0 */
    val searchData: ByteArray,
    /** @since 3.0.0 */
    val startAtRecord: Int = 1,
    /** @since 3.0.0 */
    val offset: Int = 0,
    /** @since 3.0.0 */
    val repeatedOffset: Boolean = false,
    /** @since 3.0.0 */
    val mask: ByteArray? = null,
    /** @since 3.0.0 */
    val fetchFirstMatchingResult: Boolean = false
) {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 3.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is SearchCommandData) return false
    return sfi == other.sfi &&
        searchData.contentEquals(other.searchData) &&
        startAtRecord == other.startAtRecord &&
        offset == other.offset &&
        repeatedOffset == other.repeatedOffset &&
        mask.contentEquals(other.mask) &&
        fetchFirstMatchingResult == other.fetchFirstMatchingResult
  }

  /** @since 3.0.0 */
  override fun hashCode(): Int {
    var result = sfi.hashCode()
    result = 31 * result + searchData.contentHashCode()
    result = 31 * result + startAtRecord.hashCode()
    result = 31 * result + offset.hashCode()
    result = 31 * result + repeatedOffset.hashCode()
    result = 31 * result + (mask?.contentHashCode() ?: 0)
    result = 31 * result + fetchFirstMatchingResult.hashCode()
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals], the generated one printing the identity of
   * an array rather than its contents. Rendered in uppercase hexadecimal.
   *
   * @since 3.0.0
   */
  override fun toString(): String =
      "SearchCommandData(" +
          "sfi=$sfi" +
          ", searchData=${searchData.toHexString(HexFormat.UpperCase)}" +
          ", startAtRecord=$startAtRecord" +
          ", offset=$offset" +
          ", repeatedOffset=$repeatedOffset" +
          ", mask=${mask?.toHexString(HexFormat.UpperCase)}" +
          ", fetchFirstMatchingResult=$fetchFirstMatchingResult)"
}
