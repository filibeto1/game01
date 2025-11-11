    package mx.edu.utng.arg.security001

    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.material3.MaterialTheme
    import androidx.compose.material3.Surface
    import androidx.compose.ui.Modifier
    import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
    import androidx.navigation.compose.rememberNavController
    import mx.edu.utng.arg.security001.navigation.NavigationGraph
    import mx.edu.utng.arg.security001.ui.theme.Security01Theme

    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            installSplashScreen()
            super.onCreate(savedInstanceState)

            setContent {
                Security01Theme {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        val navController = rememberNavController()
                        NavigationGraph(navController = navController)
                    }
                }
            }
        }
    }