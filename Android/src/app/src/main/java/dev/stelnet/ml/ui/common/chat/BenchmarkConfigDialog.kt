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

package dev.stelnet.ml.ui.common.chat

// import androidx.compose.ui.tooling.preview.Preview
// import dev.stelnet.ml.ui.theme.GalleryTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import dev.stelnet.ml.R
import dev.stelnet.ml.data.Config
import dev.stelnet.ml.data.ConfigKeys
import dev.stelnet.ml.data.NumberSliderConfig
import dev.stelnet.ml.data.ValueType
import dev.stelnet.ml.data.convertValueToTargetType
import dev.stelnet.ml.ui.common.ConfigDialog

private const val DEFAULT_BENCHMARK_WARM_UP_ITERATIONS = 50f
private const val DEFAULT_BENCHMARK_ITERATIONS = 200f

private val BENCHMARK_CONFIGS: List<Config> =
  listOf(
    NumberSliderConfig(
      key = ConfigKeys.WARM_UP_ITERATIONS,
      sliderMin = 10f,
      sliderMax = 200f,
      defaultValue = DEFAULT_BENCHMARK_WARM_UP_ITERATIONS,
      valueType = ValueType.INT,
    ),
    NumberSliderConfig(
      key = ConfigKeys.BENCHMARK_ITERATIONS,
      sliderMin = 50f,
      sliderMax = 500f,
      defaultValue = DEFAULT_BENCHMARK_ITERATIONS,
      valueType = ValueType.INT,
    ),
  )

private val BENCHMARK_CONFIGS_INITIAL_VALUES =
  mapOf(
    ConfigKeys.WARM_UP_ITERATIONS.label to DEFAULT_BENCHMARK_WARM_UP_ITERATIONS,
    ConfigKeys.BENCHMARK_ITERATIONS.label to DEFAULT_BENCHMARK_ITERATIONS,
  )

/**
 * Composable function to display a configuration dialog for benchmarking a chat message.
 *
 * This function renders a configuration dialog specifically tailored for setting up benchmark
 * parameters. It allows users to specify warm-up and benchmark iterations before running a
 * benchmark test on a given chat message.
 */
@Composable
fun BenchmarkConfigDialog(
  onDismissed: () -> Unit,
  messageToBenchmark: ChatMessage?,
  onBenchmarkClicked: (ChatMessage, warmUpIterations: Int, benchmarkIterations: Int) -> Unit,
) {
  ConfigDialog(
    title = stringResource(R.string.benchmark_config_dialog_title),
    okBtnLabel = stringResource(R.string.start),
    configs = BENCHMARK_CONFIGS,
    initialValues = BENCHMARK_CONFIGS_INITIAL_VALUES,
    onDismissed = onDismissed,
    onOk = { curConfigValues, _, _ ->
      // Hide config dialog.
      onDismissed()

      // Start benchmark.
      messageToBenchmark?.let { message ->
        val warmUpIterations =
          convertValueToTargetType(
            value = curConfigValues.getValue(ConfigKeys.WARM_UP_ITERATIONS.label),
            valueType = ValueType.INT,
          )
            as Int
        val benchmarkIterations =
          convertValueToTargetType(
            value = curConfigValues.getValue(ConfigKeys.BENCHMARK_ITERATIONS.label),
            valueType = ValueType.INT,
          )
            as Int
        onBenchmarkClicked(message, warmUpIterations, benchmarkIterations)
      }
    },
  )
}

// @Preview(showBackground = true)
// @Composable
// fun BenchmarkConfigDialogPreview() {
//   GalleryTheme {
//     BenchmarkConfigDialog(
//       onDismissed = {},
//       messageToBenchmark = null,
//       onBenchmarkClicked = { _, _, _ -> },
//     )
//   }
// }
