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
package org.eclipse.keypop.calypso.card.spi

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Card Revocation Status
 * Provider](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CardRevocationStatusProvider)
 *
 * @since 3.0.0
 */
public interface CardRevocationStatusProvider {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Is Card
   * Revoked](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_CardRevocationStatusProvider_isCardRevoked)
   *
   * @since 3.0.0
   */
  public fun isCardRevoked(applicationSerialNumber: ByteArray): Boolean
}
