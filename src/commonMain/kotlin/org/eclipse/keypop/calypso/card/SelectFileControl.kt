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
 * [Normative definition -- Terminal Calypso Card API 3.0, Select File
 * Control](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SelectFileControl)
 *
 * @since 3.0.0
 */
public enum class SelectFileControl {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Select File Control, row
   * `FIRST_EF`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SelectFileControl)
   *
   * @since 3.0.0
   */
  FIRST_EF,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Select File Control, row
   * `NEXT_EF`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SelectFileControl)
   *
   * @since 3.0.0
   */
  NEXT_EF,
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Select File Control, row
   * `CURRENT_DF`](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_SelectFileControl)
   *
   * @since 3.0.0
   */
  CURRENT_DF
}
