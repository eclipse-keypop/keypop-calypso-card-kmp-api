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

import org.eclipse.keypop.calypso.card.GetDataTag
import org.eclipse.keypop.calypso.card.SelectFileControl
import org.eclipse.keypop.calypso.card.WriteAccessLevel
import org.eclipse.keypop.reader.selection.spi.IsoCardSelectionExtension

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card Selection
 * Extension](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardSelectionExtension)
 *
 * @since 3.0.0
 */
public interface CalypsoCardSelectionExtension : IsoCardSelectionExtension {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Accept Invalidated
   * Card](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardSelectionExtension_acceptInvalidatedCard)
   *
   * @since 3.0.0
   */
  public fun acceptInvalidatedCard(): CalypsoCardSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Select File By
   * LID](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardSelectionExtension_prepareSelectFileByLid)
   *
   * @since 3.0.0
   */
  public fun prepareSelectFileByLid(lid: Short): CalypsoCardSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Select File By
   * Control](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardSelectionExtension_prepareSelectFileByControl)
   *
   * @since 3.0.0
   */
  public fun prepareSelectFileByControl(
      selectFileControl: SelectFileControl
  ): CalypsoCardSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Get
   * Data](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardSelectionExtension_prepareGetData)
   *
   * @since 3.0.0
   */
  public fun prepareGetData(tag: GetDataTag): CalypsoCardSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Read
   * Record](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardSelectionExtension_prepareReadRecord)
   *
   * @since 3.0.0
   */
  public fun prepareReadRecord(sfi: Byte, recordNumber: Int): CalypsoCardSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Read
   * Binary](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardSelectionExtension_prepareReadBinary)
   *
   * @since 3.0.0
   */
  public fun prepareReadBinary(
      sfi: Byte,
      offset: Int,
      nbBytesToRead: Int
  ): CalypsoCardSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Read
   * Counter](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardSelectionExtension_prepareReadCounter)
   *
   * @since 3.0.0
   */
  public fun prepareReadCounter(sfi: Byte, nbCountersToRead: Int): CalypsoCardSelectionExtension

  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Prepare Pre Open Secure
   * Session](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CalypsoCardSelectionExtension_preparePreOpenSecureSession)
   *
   * @since 3.0.0
   */
  public fun preparePreOpenSecureSession(
      writeAccessLevel: WriteAccessLevel
  ): CalypsoCardSelectionExtension
}
