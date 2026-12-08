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

import kotlin.jvm.JvmName
import kotlin.jvm.JvmOverloads

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Search Command
 * Data](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SearchCommandData)
 *
 * @since 3.0.0
 */
public data class SearchCommandData
@JvmOverloads
constructor(
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Search Command Data, row
     * `sfi`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SearchCommandData)
     *
     * @since 3.0.0
     */
    val sfi: Byte,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Search Command Data, row
     * `searchData`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SearchCommandData)
     *
     * @since 3.0.0
     */
    val searchData: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Search Command Data, row
     * `startAtRecord`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SearchCommandData)
     *
     * @since 3.0.0
     */
    val startAtRecord: Int = 1,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Search Command Data, row
     * `offset`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SearchCommandData)
     *
     * @since 3.0.0
     */
    val offset: Int = 0,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Search Command Data, row
     * `shouldRepeatOffset`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SearchCommandData)
     *
     * @since 3.0.0
     */
    @get:JvmName("shouldRepeatOffset") val shouldRepeatOffset: Boolean = false,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Search Command Data, row
     * `mask`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SearchCommandData)
     *
     * @since 3.0.0
     */
    val mask: ByteArray? = null,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Search Command Data, row
     * `shouldFetchFirstMatchingResult`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SearchCommandData)
     *
     * @since 3.0.0
     */
    @get:JvmName("shouldFetchFirstMatchingResult")
    val shouldFetchFirstMatchingResult: Boolean = false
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
        shouldRepeatOffset == other.shouldRepeatOffset &&
        mask.contentEquals(other.mask) &&
        shouldFetchFirstMatchingResult == other.shouldFetchFirstMatchingResult
  }

  /** @since 3.0.0 */
  override fun hashCode(): Int {
    var result = sfi.hashCode()
    result = 31 * result + searchData.contentHashCode()
    result = 31 * result + startAtRecord.hashCode()
    result = 31 * result + offset.hashCode()
    result = 31 * result + shouldRepeatOffset.hashCode()
    result = 31 * result + (mask?.contentHashCode() ?: 0)
    result = 31 * result + shouldFetchFirstMatchingResult.hashCode()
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
          ", shouldRepeatOffset=$shouldRepeatOffset" +
          ", mask=${mask?.toHexString(HexFormat.UpperCase)}" +
          ", shouldFetchFirstMatchingResult=$shouldFetchFirstMatchingResult)"
}
