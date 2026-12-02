package kh.com.pengsong.androidfeature

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.fragment.app.FragmentActivity
import kh.com.pengsong.androidfeature.navigation.AppNavigation
import kh.com.pengsong.androidfeature.ui.theme.AndroidFeatureTheme

class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidFeatureTheme {
                AppNavigation()
            }
        }
    }
}
