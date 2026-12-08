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

import org.eclipse.keypop.calypso.card.WriteAccessLevel

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Directory
 * Header](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_DirectoryHeader)
 *
 * @since 3.0.0
 */
public data class DirectoryHeader(
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Directory Header, row
     * `lid`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_DirectoryHeader)
     *
     * @since 3.0.0
     */
    val lid: Short,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Directory Header, row
     * `dfStatus`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_DirectoryHeader)
     *
     * @since 3.0.0
     */
    val dfStatus: Byte,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Directory Header, row
     * `accessConditions`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_DirectoryHeader)
     *
     * @since 3.0.0
     */
    val accessConditions: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Directory Header, row
     * `keyIndexes`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_DirectoryHeader)
     *
     * @since 3.0.0
     */
    val keyIndexes: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Directory Header, row
     * `kifByAccessLevel`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_DirectoryHeader)
     *
     * @since 3.0.0
     */
    val kifByAccessLevel: Map<WriteAccessLevel, Byte>,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, Directory Header, row
     * `kvcByAccessLevel`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_DirectoryHeader)
     *
     * @since 3.0.0
     */
    val kvcByAccessLevel: Map<WriteAccessLevel, Byte>
) {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 3.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is DirectoryHeader) return false
    return lid == other.lid &&
        dfStatus == other.dfStatus &&
        accessConditions.contentEquals(other.accessConditions) &&
        keyIndexes.contentEquals(other.keyIndexes) &&
        kifByAccessLevel == other.kifByAccessLevel &&
        kvcByAccessLevel == other.kvcByAccessLevel
  }

  /** @since 3.0.0 */
  override fun hashCode(): Int {
    var result = lid.hashCode()
    result = 31 * result + dfStatus.hashCode()
    result = 31 * result + accessConditions.contentHashCode()
    result = 31 * result + keyIndexes.contentHashCode()
    result = 31 * result + kifByAccessLevel.hashCode()
    result = 31 * result + kvcByAccessLevel.hashCode()
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals], the generated one printing the identity of
   * an array rather than its contents. Rendered in uppercase hexadecimal.
   *
   * @since 3.0.0
   */
  override fun toString(): String =
      "DirectoryHeader(" +
          "lid=$lid" +
          ", dfStatus=$dfStatus" +
          ", accessConditions=${accessConditions.toHexString(HexFormat.UpperCase)}" +
          ", keyIndexes=${keyIndexes.toHexString(HexFormat.UpperCase)}" +
          ", kifByAccessLevel=$kifByAccessLevel" +
          ", kvcByAccessLevel=$kvcByAccessLevel)"
}
