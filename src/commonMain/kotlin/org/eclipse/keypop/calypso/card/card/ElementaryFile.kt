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
 * [Normative definition -- Terminal Calypso Card API 3.0, Elementary
 * File](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFile)
 *
 * @since 3.0.0
 */
public data class ElementaryFile(
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Elementary File, row
     * `sfi`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFile)
     *
     * @since 3.0.0
     */
    val sfi: Byte,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Elementary File, row
     * `header`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFile)
     *
     * @since 3.0.0
     */
    val header: FileHeader?,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Elementary File, row
     * `records`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFile)
     *
     * @since 3.0.0
     */
    val records: Map<Int, ByteArray>
) {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 3.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is ElementaryFile) return false
    return sfi == other.sfi &&
        header == other.header &&
        records.keys == other.records.keys &&
        records.all { (key, value) -> value.contentEquals(other.records[key]) }
  }

  /** @since 3.0.0 */
  override fun hashCode(): Int {
    var result = sfi.hashCode()
    result = 31 * result + (header?.hashCode() ?: 0)
    result =
        31 * result +
            records.entries.fold(0) { acc, e -> acc + 31 * e.key + e.value.contentHashCode() }
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals], the generated one printing the identity of
   * an array rather than its contents. Rendered in uppercase hexadecimal.
   *
   * @since 3.0.0
   */
  override fun toString(): String =
      "ElementaryFile(" +
          "sfi=$sfi" +
          ", header=$header" +
          ", records=${records.entries.joinToString { it.key.toString() + "=" + it.value.toHexString(HexFormat.UpperCase) }})"
}
