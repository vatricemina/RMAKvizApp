package ba.etf.rma26.projekat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import ba.etf.rma26.projekat.data.repositories.AccountRepository
import ba.etf.rma26.projekat.navigation.NavGraph
import ba.etf.rma26.projekat.ui.theme.KvizAppTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        CoroutineScope(Dispatchers.IO).launch {
            AccountRepository.postaviHash("demo")
        }
        setContent {
            KvizAppTheme {
                Surface {
                    NavGraph()
                }
            }
        }
    }
}