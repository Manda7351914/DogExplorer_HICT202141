package com.abc.dogexplorer_hict202141

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.abc.dogexplorer_hict202141.ui.screen.DogExplorerScreen
import com.abc.dogexplorer_hict202141.ui.theme.DogExplorer_HICT202141Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DogExplorer_HICT202141Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DogExplorerScreen()
                }
            }
        }
    }
}