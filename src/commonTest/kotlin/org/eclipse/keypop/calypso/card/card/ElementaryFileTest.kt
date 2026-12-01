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

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

/**
 * The records are a map of [ByteArray], the subtlest case of all: a generated equality would
 * compare the values of the map by identity, so two files holding the same records would differ.
 */
internal class ElementaryFileTest {

  private fun file(record: ByteArray) =
      ElementaryFile(sfi = 1, header = null, records = mapOf(1 to record))

  @Test
  fun comparesTheContentOfEveryRecord() {
    assertEquals(file(byteArrayOf(1, 2)), file(byteArrayOf(1, 2)))
    assertEquals(file(byteArrayOf(1, 2)).hashCode(), file(byteArrayOf(1, 2)).hashCode())
  }

  @Test
  fun separatesDifferentRecords() {
    assertNotEquals(file(byteArrayOf(1, 2)), file(byteArrayOf(1, 3)))
  }

  @Test
  fun printsTheRecordsInHexadecimal() {
    assertTrue(file(byteArrayOf(0x0A, 0x0B)).toString().contains("1=0A0B"))
  }
}
