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

import kotlin.jvm.JvmOverloads
import org.eclipse.keypop.reader.TerminalApiException

/**
 * [Normative definition -- Terminal Calypso Card API 3.0, Card Signature Not
 * Verifiable](https://docs.terminal-api.calypsonet.org/calypso-card/latest-3.0/#type_CardSignatureNotVerifiable)
 *
 * @since 3.0.0
 */
public open class CardSignatureNotVerifiableException
@JvmOverloads
constructor(message: String, cause: Throwable? = null) : TerminalApiException(message, cause)
