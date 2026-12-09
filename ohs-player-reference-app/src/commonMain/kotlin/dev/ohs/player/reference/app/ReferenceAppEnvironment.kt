/*
 * Copyright 2026 Open Health Stack Foundation
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package dev.ohs.player.reference.app

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

/** NPHIIS auth/provider API (login, /provider/me, reset-password, notifications). */
internal const val REFERENCE_AUTH_BASE_URL = "https://auth.nphiis.health.go.ke"

/**
 * FHIR server that FhirEngine syncs with on Android, iOS and desktop. Must end with "/".
 *
 * TODO: replace with the NPHIIS FHIR base URL; this still points at the IntelliSOFT test server.
 */
internal const val REFERENCE_FHIR_BASE_URL = "https://dsrkeycloak.intellisoftkenya.com/auth/fhir/"

@OptIn(ExperimentalUuidApi::class)
fun generateId(): String = Uuid.random().toString()
