 package com.example.bankmisr

import android.app.Activity
import android.os.Bundle
import android.os.Trace.isEnabled
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.os.LocaleListCompat
import com.example.bankmisr.ui.theme.BankMisrTheme
import com.example.bankmisr.ui.theme.Red

 class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BankMisrTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BankMisr(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BankMisr(modifier: Modifier = Modifier) {

    var userField by rememberSaveable { mutableStateOf("") }
    var passField by rememberSaveable { mutableStateOf("") }
    var passwordVisibility by remember { mutableStateOf(false) }
    var currentLocale by remember { mutableStateOf("en") }
    val icon = if (passwordVisibility)
        painterResource(R.drawable.visibility)
    else
        painterResource(R.drawable.baseline_visibility_off_24)

    val Enabled = (userField != "" && passField != "")



    Column(modifier = modifier.padding(horizontal = 20.dp))
    {
        Row(verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 64.dp)
        ) {

            Image(
                painter = painterResource(R.drawable.bm_icon),
                contentDescription = "Bank Misr icon",

            )
            Text(
                  text = "العربية",
                  color = Red,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 16.sp,
                modifier = Modifier.clickable {

                    currentLocale = "ar"

                    val locale = LocaleListCompat.forLanguageTags("ar")
                    AppCompatDelegate.setApplicationLocales(locale)

                }
            )



        }
        OutlinedTextField(
            value = userField,
            onValueChange = {
                userField = it
            },
            label = { Text("Username")},
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp)
        )
        OutlinedTextField(
            value = passField,
            onValueChange = {
                passField = it
            },
            label = { Text("Password")},
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp),

            trailingIcon = {
                IconButton(onClick =  {
                    passwordVisibility = !passwordVisibility
                }) {
                    Icon(painter = icon ,
                        contentDescription = "Visible Icon"
                    )
                }

            },
            visualTransformation = if (passwordVisibility) VisualTransformation.None
            else
                PasswordVisualTransformation(),




        )
        Text(
            text = stringResource(R.string.forgot),
            textDecoration = TextDecoration.Underline,
            modifier = Modifier.padding(top = 20.dp),
        )
        Button(

            onClick = {},
            enabled = Enabled,
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Red),

            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 40.dp)
                .height(60.dp)


        ) {

            Text(stringResource(R.string.login))
        }
        Text(
            text = buildAnnotatedString {
                append(stringResource(R.string.need_help))

                withStyle(
                    style = SpanStyle(color = Red, textDecoration = TextDecoration.Underline, fontWeight = FontWeight.Bold)
                ) {
                    append(stringResource(R.string.contact_us))
                }
            },
            modifier = Modifier
                .padding(top = 10.dp)
        )
        Row(verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .padding(top=70.dp , start = 10.dp)) {
            ShowImage(R.drawable.our_products, "Our_products")
            ShowImage(R.drawable.exchange_rate, "Exchange\n rate")
            ShowImage(R.drawable.security_tips, "Security tips")
            ShowImage(R.drawable.nearest_branch_or_atm , "Nearest\n branch or \n ATM ")
        }


    }
}

 @Composable
 fun ShowImage(imageRes: Int , string: String) {

    Column(
         horizontalAlignment = Alignment.CenterHorizontally,
         verticalArrangement = Arrangement.Center
     ) {
         Image(
             painter = painterResource(id = imageRes),
             contentDescription = string,
             modifier = Modifier
                 .padding(start = 5.dp)
                 .size(80.dp)

         )
         Text(
             text = string,
             textAlign = TextAlign.Center
             )
     }
 }

 @Preview(showBackground = false, showSystemUi = true)
 @Composable
 private fun BankMisrLog() {
     BankMisr()
 }