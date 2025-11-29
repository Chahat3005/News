package com.brucode.mobileui.util

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.brucode.shoutnewsapplication.ui.theme.Black
import com.brucode.shoutnewsapplication.ui.theme.Inter

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    singleLine: Boolean = true,
    colors: TextFieldColors = TextFieldDefaults.colors(),
    shape: RoundedCornerShape = RoundedCornerShape(12.dp),
    readonly: Boolean = false,
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
    textStyle: TextStyle = TextStyle(
        color = Black,
        fontSize = 18.sp,
        fontFamily = Inter
    ),
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,

    visualTransformation: VisualTransformation = VisualTransformation.None,
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        textStyle = textStyle,
        singleLine = singleLine,
        placeholder = {
            Text(
                text = placeholder,
                color = Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = Inter
            )
        },
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        colors = colors,
        shape = shape,
        readOnly = readonly,
        interactionSource= interactionSource
    )
}