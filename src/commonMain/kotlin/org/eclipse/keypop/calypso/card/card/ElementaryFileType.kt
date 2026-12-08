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
 * [Normative definition -- Terminal Calypso Card API 3.0, Elementary File
 * Type](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFileType)
 *
 * @since 3.0.0
 */
public enum class ElementaryFileType {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Elementary File Type, row
   * `LINEAR`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFileType)
   *
   * @since 3.0.0
   */
  LINEAR,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Elementary File Type, row
   * `BINARY`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFileType)
   *
   * @since 3.0.0
   */
  BINARY,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Elementary File Type, row
   * `CYCLIC`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFileType)
   *
   * @since 3.0.0
   */
  CYCLIC,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Elementary File Type, row
   * `COUNTERS`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFileType)
   *
   * @since 3.0.0
   */
  COUNTERS,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Elementary File Type, row
   * `SIMULATED_COUNTERS`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_ElementaryFileType)
   *
   * @since 3.0.0
   */
  SIMULATED_COUNTERS
}
