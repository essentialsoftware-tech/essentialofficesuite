package tech.essentialsoftware.officesuite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import tech.essentialsoftware.officesuite.ui.EssentialOfficeApp
import tech.essentialsoftware.officesuite.ui.theme.EssentialOfficeSuiteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EssentialOfficeSuiteTheme {
                EssentialOfficeApp()
            }
        }
    }
}
