/*
 * Copyright 2026 StelNet
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package dev.stelnet.ml.customtasks.agentchat

import dev.stelnet.ml.agent.AgentChatExecutor
import dev.stelnet.ml.agent.AgentRuntimeExecutor
import dev.stelnet.ml.agent.sessions.LlmSessionManager
import dev.stelnet.ml.data.ChatSessionRepository
import dev.stelnet.ml.data.SystemPromptRepository
import dev.stelnet.ml.ui.llmchat.LlmChatViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AgentChatViewModel
@Inject
constructor(
  systemPromptRepository: SystemPromptRepository,
  chatSessionRepository: ChatSessionRepository,
  @AgentChatExecutor runtimeExecutor: AgentRuntimeExecutor,
  llmSessionManager: LlmSessionManager,
) :
LlmChatViewModel(systemPromptRepository, chatSessionRepository, runtimeExecutor,
llmSessionManager)
