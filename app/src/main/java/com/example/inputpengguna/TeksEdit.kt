package com.example.inputpengguna

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import java.lang.reflect.Modifier

@Composable
fun FormDataDiri(modifier: Modifier)
{
    var textNama by remember { mutableStateOf(value = "") }
}