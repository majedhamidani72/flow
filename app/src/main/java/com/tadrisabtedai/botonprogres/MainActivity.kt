package com.tadrisabtedai.botonprogres

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tadrisabtedai.botonprogres.ui.theme.BotonProgresTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BotonProgresTheme {

                BotomClick()

            }


        }
    }

}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun BotomClick() {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val scope = rememberCoroutineScope()
        var data by remember { mutableStateOf("فعلا دیتایی دانلود نشده است") }
        var state by remember { mutableStateOf(false) }
        val context = LocalContext.current
        Button(
            onClick = {
                state = true
                data = "درحال دریافت اطلاعات"
                scope.launch(Dispatchers.IO) {
                    data = laoding()
                    state = false
                    withContext(Dispatchers.Main) {
                        Toast.makeText(context, data, Toast.LENGTH_SHORT).show()
                    }
                }

            }
            ) {
            Text("جهت آپلود عکس")
        }
        Spacer(Modifier.height(16.dp))

        Text(data, fontSize = 16.sp)

        AnimatedVisibility(visible = state) {
            CircularProgressIndicator()
        }

    }
}

suspend fun laoding(): String {
    delay(5000)
    return "داده ها دریافت شد"
}