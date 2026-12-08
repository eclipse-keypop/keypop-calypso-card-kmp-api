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
 * [Normative definition -- Terminal Calypso Card API 3.0, Get Data
 * Tag](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_GetDataTag)
 *
 * @since 3.0.0
 */
public enum class GetDataTag {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Data Tag, row
   * `FCP_FOR_CURRENT_FILE`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_GetDataTag)
   *
   * @since 3.0.0
   */
  FCP_FOR_CURRENT_FILE,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Data Tag, row
   * `FCI_FOR_CURRENT_DF`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_GetDataTag)
   *
   * @since 3.0.0
   */
  FCI_FOR_CURRENT_DF,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Data Tag, row
   * `EF_LIST`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_GetDataTag)
   *
   * @since 3.0.0
   */
  EF_LIST,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Data Tag, row
   * `TRACEABILITY_INFORMATION`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_GetDataTag)
   *
   * @since 3.0.0
   */
  TRACEABILITY_INFORMATION,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Data Tag, row
   * `CARD_PUBLIC_KEY`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_GetDataTag)
   *
   * @since 3.0.0
   */
  CARD_PUBLIC_KEY,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Data Tag, row
   * `CARD_CERTIFICATE`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_GetDataTag)
   *
   * @since 3.0.0
   */
  CARD_CERTIFICATE,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Get Data Tag, row
   * `CA_CERTIFICATE`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_GetDataTag)
   *
   * @since 3.0.0
   */
  CA_CERTIFICATE
}
