package dev.bhavna.techbrief
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.*
import dagger.hilt.android.AndroidEntryPoint
import dev.bhavna.techbrief.presentation.*

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val nav = rememberNavController()
                val vm: NewsViewModel = hiltViewModel()
                val state by vm.state.collectAsStateWithLifecycle()
                NavHost(navController = nav, startDestination = "feed") {
                    composable("feed") { NewsScreen(state, false, vm::refresh, vm::toggle) { nav.navigate("saved") } }
                    composable("saved") { NewsScreen(state, true, vm::refresh, vm::toggle) { nav.popBackStack() } }
                }
            }
        }
    }
}
