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
 * [Normative definition -- Terminal Calypso Card API 3.0, SV Debit Log
 * Record](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvDebitLogRecord)
 *
 * @since 3.0.0
 */
public data class SvDebitLogRecord(
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, SV Debit Log Record, row
     * `debitDate`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvDebitLogRecord)
     *
     * @since 3.0.0
     */
    val debitDate: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, SV Debit Log Record, row
     * `debitTime`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvDebitLogRecord)
     *
     * @since 3.0.0
     */
    val debitTime: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, SV Debit Log Record, row
     * `amount`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvDebitLogRecord)
     *
     * @since 3.0.0
     */
    val amount: Int,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, SV Debit Log Record, row
     * `balance`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvDebitLogRecord)
     *
     * @since 3.0.0
     */
    val balance: Int,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, SV Debit Log Record, row
     * `kvc`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvDebitLogRecord)
     *
     * @since 3.0.0
     */
    val kvc: Byte,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, SV Debit Log Record, row
     * `samId`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvDebitLogRecord)
     *
     * @since 3.0.0
     */
    val samId: ByteArray,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, SV Debit Log Record, row
     * `samTNum`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvDebitLogRecord)
     *
     * @since 3.0.0
     */
    val samTNum: Int,
    /**
     * [Normative definition -- Terminal Calypso Card API 3.0, SV Debit Log Record, row
     * `svTNum`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SvDebitLogRecord)
     *
     * @since 3.0.0
     */
    val svTNum: Int
) {

  /**
   * Declared explicitly because of the [ByteArray] content: the equality a data class generates
   * compares arrays by identity, so two instances carrying the same bytes would not be equal.
   *
   * @since 3.0.0
   */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is SvDebitLogRecord) return false
    return debitDate.contentEquals(other.debitDate) &&
        debitTime.contentEquals(other.debitTime) &&
        amount == other.amount &&
        balance == other.balance &&
        kvc == other.kvc &&
        samId.contentEquals(other.samId) &&
        samTNum == other.samTNum &&
        svTNum == other.svTNum
  }

  /** @since 3.0.0 */
  override fun hashCode(): Int {
    var result = debitDate.contentHashCode()
    result = 31 * result + debitTime.contentHashCode()
    result = 31 * result + amount.hashCode()
    result = 31 * result + balance.hashCode()
    result = 31 * result + kvc.hashCode()
    result = 31 * result + samId.contentHashCode()
    result = 31 * result + samTNum.hashCode()
    result = 31 * result + svTNum.hashCode()
    return result
  }

  /**
   * Declared explicitly for the same reason as [equals], the generated one printing the identity of
   * an array rather than its contents. Rendered in uppercase hexadecimal.
   *
   * @since 3.0.0
   */
  override fun toString(): String =
      "SvDebitLogRecord(" +
          "debitDate=${debitDate.toHexString(HexFormat.UpperCase)}" +
          ", debitTime=${debitTime.toHexString(HexFormat.UpperCase)}" +
          ", amount=$amount" +
          ", balance=$balance" +
          ", kvc=$kvc" +
          ", samId=${samId.toHexString(HexFormat.UpperCase)}" +
          ", samTNum=$samTNum" +
          ", svTNum=$svTNum)"
}
