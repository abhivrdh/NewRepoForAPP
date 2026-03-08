package com.liquorkiosk.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import io.github.sceneview.SceneView
import io.github.sceneview.loaders.ModelLoader
import io.github.sceneview.node.ModelNode

@Composable
fun Avatar3DView(
    modifier: Modifier = Modifier
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->

            val sceneView = SceneView(context)
            // Example: If you meant to pass it to a function
            val modelLoader = ModelLoader(
                sceneView.engine,
                context = TODO(),
                coroutineScope = TODO()
            )
            val modelNode = null

            // Camera position (Float3 / Position)
            sceneView.cameraNode.position =
                io.github.sceneview.math.Position(0f, 1.4f, 3.0f)

            sceneView
        }
    )
}