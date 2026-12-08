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
package org.eclipse.keypop.calypso.card

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Put Data
 * Tag](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_PutDataTag)
 *
 * @since 3.0.0
 */
public enum class PutDataTag {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Put Data Tag, row
   * `CARD_KEY_PAIR`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_PutDataTag)
   *
   * @since 3.0.0
   */
  CARD_KEY_PAIR,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Put Data Tag, row
   * `CARD_CERTIFICATE`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_PutDataTag)
   *
   * @since 3.0.0
   */
  CARD_CERTIFICATE,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Put Data Tag, row
   * `CA_CERTIFICATE`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_PutDataTag)
   *
   * @since 3.0.0
   */
  CA_CERTIFICATE,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Put Data Tag, row
   * `APPLICATION_AID`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_PutDataTag)
   *
   * @since 3.0.0
   */
  APPLICATION_AID,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Put Data Tag, row
   * `STORED_VALUE_LINK`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_PutDataTag)
   *
   * @since 3.0.0
   */
  STORED_VALUE_LINK
}
