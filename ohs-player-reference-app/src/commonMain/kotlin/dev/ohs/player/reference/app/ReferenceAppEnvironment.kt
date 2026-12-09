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

/**
 * NPHIIS provider API used by icl-auth (login, /provider/me, reset-password, notifications). Set
 * `nphiis.authBaseUrl` in local.properties to override; defaults to live NPHIIS.
 */
internal const val REFERENCE_AUTH_BASE_URL = NphiisConfig.AUTH_BASE_URL

/**
 * FHIR server that FhirEngine syncs with on Android, iOS and desktop (ends with "/"). Set
 * `nphiis.baseUrl` in local.properties to override, e.g. the IntelliSOFT dev server
 * `https://dsrfhir.intellisoftkenya.com/v2/fhir/`; defaults to live NPHIIS.
 */
internal const val REFERENCE_FHIR_BASE_URL = NphiisConfig.FHIR_BASE_URL

@OptIn(ExperimentalUuidApi::class)
fun generateId(): String = Uuid.random().toString()
