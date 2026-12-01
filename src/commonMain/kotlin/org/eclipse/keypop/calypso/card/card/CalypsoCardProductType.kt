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
 * [Normative definition -- Terminal Calypso Card API 3.0, Calypso Card Product
 * Type](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CalypsoCardProductType)
 *
 * @since 3.0.0
 */
public enum class CalypsoCardProductType {
  /** @since 3.0.0 */
  PRIME_REVISION_1,
  /** @since 3.0.0 */
  PRIME_REVISION_2,
  /** @since 3.0.0 */
  PRIME_REVISION_3,
  /** @since 3.0.0 */
  LIGHT,
  /** @since 3.0.0 */
  BASIC,
  /** @since 3.0.0 */
  UNKNOWN
}
