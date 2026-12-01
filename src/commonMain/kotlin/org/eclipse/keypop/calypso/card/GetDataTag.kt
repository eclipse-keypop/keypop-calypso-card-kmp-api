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
  /** @since 3.0.0 */
  FCP_FOR_CURRENT_FILE,
  /** @since 3.0.0 */
  FCI_FOR_CURRENT_DF,
  /** @since 3.0.0 */
  EF_LIST,
  /** @since 3.0.0 */
  TRACEABILITY_INFORMATION,
  /** @since 3.0.0 */
  CARD_PUBLIC_KEY,
  /** @since 3.0.0 */
  CARD_CERTIFICATE,
  /** @since 3.0.0 */
  CA_CERTIFICATE
}
