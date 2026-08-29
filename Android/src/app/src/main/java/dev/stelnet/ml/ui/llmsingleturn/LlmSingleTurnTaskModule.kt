/*
 * Copyright 2025 StelNet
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

package dev.stelnet.ml.ui.llmsingleturn

import android.content.Context
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Widgets
import androidx.compose.runtime.Composable
import dev.stelnet.ml.R
import dev.stelnet.ml.customtasks.common.CustomTask
import dev.stelnet.ml.customtasks.common.CustomTaskDataForBuiltinTask
import dev.stelnet.ml.data.BuiltInTaskId
import dev.stelnet.ml.data.Category
import dev.stelnet.ml.data.Model
import dev.stelnet.ml.data.Task
import dev.stelnet.ml.ui.llmchat.LlmChatModelHelper
import com.google.ai.edge.litertlm.Contents
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import dagger.multibindings.IntoSet
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope

class LlmSingleTurnTask @Inject constructor(@ApplicationContext private val context: Context) :
  CustomTask {
  override val task: Task by lazy {
    Task(
      id = BuiltInTaskId.LLM_PROMPT_LAB,
      label = context.getString(R.string.task_label_prompt_lab),
      category = Category.LLM,
      icon = Icons.Outlined.Widgets,
      models = mutableListOf(),
      description = context.getString(R.string.task_desc_prompt_lab),
      shortDescription = context.getString(R.string.task_short_desc_prompt_lab),
      docUrl = "https://github.com/stelnetxcis-create/stelnet-ml/blob/main/docs/api-reference.md",
      sourceCodeUrl =
        "https://github.com/stelnetxcis-create/stelnet-ml/blob/main/Android/src/app/src/main/java/dev/stelnet/ml/ui/llmchat/LlmChatModelHelper.kt",
      textInputPlaceHolderRes = R.string.text_input_placeholder_llm_chat,
    )
  }

  override fun initializeModelFn(
    context: Context,
    coroutineScope: CoroutineScope,
    model: Model,
    systemInstruction: Contents?,
    onDone: (String) -> Unit,
  ) {
    LlmChatModelHelper.initialize(
      context = context,
      model = model,
      taskId = task.id,
      supportImage = false,
      supportAudio = false,
      onDone = onDone,
      systemInstruction = systemInstruction,
    )
  }

  override fun cleanUpModelFn(
    context: Context,
    coroutineScope: CoroutineScope,
    model: Model,
    onDone: () -> Unit,
  ) {
    LlmChatModelHelper.cleanUp(model = model, onDone = onDone)
  }

  @Composable
  override fun MainScreen(data: Any) {
    val myData = data as CustomTaskDataForBuiltinTask
    LlmSingleTurnScreen(
      modelManagerViewModel = myData.modelManagerViewModel,
      navigateUp = myData.onNavUp,
    )
  }
}

@Module
@InstallIn(SingletonComponent::class) // Or another component that fits your scope
internal object LlmSingleTurnTaskModule {
  @Provides
  @IntoSet
  fun provideTask(@ApplicationContext context: Context): CustomTask {
    return LlmSingleTurnTask(context)
  }
}
