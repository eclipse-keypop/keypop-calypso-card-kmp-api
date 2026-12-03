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
package org.eclipse.keypop.calypso.card.transaction

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull

/**
 * The default values are normative: the specification states them in the Default column of the
 * type, and a caller that omits them relies on them.
 */
internal class SearchCommandDataTest {

  @Test
  fun appliesTheDefaultsOfTheSpecification() {
    val data = SearchCommandData(sfi = 1, searchData = byteArrayOf(1, 2))
    assertEquals(1, data.startAtRecord)
    assertEquals(0, data.offset)
    assertFalse(data.shouldRepeatOffset)
    assertNull(data.mask)
    assertFalse(data.shouldFetchFirstMatchingResult)
  }
}
