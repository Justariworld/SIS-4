package com.example.sis4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.sis4.ui.PostsScreen
import com.example.sis4.ui.PostsViewModel
import com.example.sis4.ui.theme.SIS4Theme

class MainActivity : ComponentActivity() {
    private val vm: PostsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SIS4Theme {
                MaterialTheme {
                    Surface {
                        PostsScreen(vm)
                    }
                }
            }
        }
    }
}
