package com.example.studentprofileapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.studentprofileapp.ui.theme.StudentProfileAppTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.sp
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentProfileAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    Greeting(
                        name="Sai Shreeja Tedla"

                    )
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Text(
            text = "🎓 Student Profile",
            fontSize = 24.sp
        )
        Text(text = "")
        Text(text = "Name: Sai Shreeja Tedla")
        Text(text = "Branch: CSE")
        Text(text = "College: KL University")
        Text(text = "Year: 3rd Year")
        Text(text = "")
        Text(text = "Welcome to my Android App")
        Button(onClick = { }) {
            Text("View Profile")
        }
    }
}