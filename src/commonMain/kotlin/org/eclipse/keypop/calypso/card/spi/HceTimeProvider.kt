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
 * [Normative definition -- Terminal Calypso Card API 3.0, HCE Time
 * Provider](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_HceTimeProvider)
 *
 * @since 3.0.0
 */
public interface HceTimeProvider {
  /**
   * [Normative definition -- Terminal Calypso Card API 3.0, Provide Current Local Epoch
   * Seconds](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#op_HceTimeProvider_provideCurrentLocalEpochSeconds)
   *
   * @since 3.0.0
   */
  public fun provideCurrentLocalEpochSeconds(): Long
}
