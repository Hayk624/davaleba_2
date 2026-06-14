package com.example.davaleba2.ui

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentForm() {
    val context = LocalContext.current
    // სტეიტ ცვლადები მომხმარებლის მიერ შეყვანილი ინფორმაციის შესანახად
    var nameState by rememberSaveable { mutableStateOf("") }
    var dateState by rememberSaveable { mutableStateOf("") }
    var emailState by rememberSaveable { mutableStateOf("") }
    var selectedOption by rememberSaveable { mutableStateOf("") }
    var isAgreed by rememberSaveable { mutableStateOf(false) }

    // თარიღის ასარჩევის მდგომარეობა
    var showDatePicker by rememberSaveable { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    // აპლიკაციის ძირითადი მწვანე ფერი
    val myGreen = Color(0xFF239C70)

    // კალენდრის დიალოგური ფანჯრის ლოგიკა
    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            // თარიღის ფორმატირება
                            val date = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(millis))
                            dateState = date
                        }
                        showDatePicker = false
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = myGreen)
                ) { Text("OK") }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDatePicker = false },
                    colors = ButtonDefaults.textButtonColors(contentColor = myGreen)
                ) { Text("Cancel") }
            }
        ) {
            DatePicker(
                state = datePickerState,
                colors = DatePickerDefaults.colors(
                    todayContentColor = myGreen,
                    todayDateBorderColor = myGreen,
                    selectedDayContainerColor = myGreen,
                    headlineContentColor = myGreen,
                    titleContentColor = myGreen
                )
            )
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            // ქვედა პანელი Submit ღილაკით
            Row(modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,) {
                Button(
                    modifier = Modifier
                        .padding(start = 15.dp, end = 15.dp, top = 6.dp, bottom = 44.dp)
                        .weight(1f)
                        .height(50.dp),
                    onClick = {
                        // ვალიდაციის შემოწმება ღილაკზე დაჭერისას
                        if (validator(nameState, dateState, emailState, selectedOption, isAgreed)) {
                            Toast.makeText(context, "Form submitted", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = myGreen,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = "Submit", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    )
    { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()
            // სქროლვის შესაძლებლობა მცირე ზომის ეკრანებისთვის
            .verticalScroll(rememberScrollState())
        ) {
            // სათაურის სექცია
            Column(modifier = Modifier.fillMaxWidth().background(color = myGreen).padding(18.dp)
            ) {
                Text(text = "Student Form",
                    style=MaterialTheme.typography.headlineLarge,
                    color=Color.White)
                Spacer(modifier = Modifier.height(14.dp))
                Text(text = "Fill in your details",
                    style=MaterialTheme.typography.titleMedium,
                    color=Color.White)
            }
            Spacer(modifier=Modifier.height(15.dp))

            // სახელის შეყვანის ველი
            Text(text="Your Name", modifier=Modifier.padding(horizontal=30.dp, vertical=10.dp),
                style=MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = nameState,
                onValueChange = {nameState=it},
                modifier=Modifier.padding(horizontal=30.dp).fillMaxWidth(),
                label = { Text(text = "Enter your name") },
                colors= OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = myGreen,
                    focusedLabelColor = myGreen,
                    cursorColor = myGreen,
                    selectionColors = TextSelectionColors(
                        handleColor = myGreen,
                        backgroundColor = myGreen.copy(alpha = 0.4f)
                    )
                )
            )

            Spacer(modifier=Modifier.height(13.dp))

            // დაბადების თარიღის სექცია
            Text(text="Date of Birth", modifier=Modifier.padding(horizontal=30.dp, vertical=10.dp),
                style=MaterialTheme.typography.titleMedium
            )

            Box(modifier = Modifier
                .padding(horizontal = 30.dp)
                .fillMaxWidth()
                .clickable { showDatePicker = true }
            ) {
                OutlinedTextField(
                    value = dateState,
                    onValueChange = { },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(text = "Pick a date") },
                    readOnly = true,
                    enabled = false,
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledBorderColor = if (showDatePicker) myGreen else MaterialTheme.colorScheme.outline,
                        disabledLabelColor = if (showDatePicker) myGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                        disabledTrailingIconColor = if (showDatePicker) myGreen else MaterialTheme.colorScheme.onSurfaceVariant,
                        disabledTextColor = MaterialTheme.colorScheme.onSurface
                    ),
                    trailingIcon = {
                        Icon(imageVector=Icons.Default.DateRange, contentDescription = "Date Icon")
                    }
                )
            }

            Spacer(modifier=Modifier.height(13.dp))

            // ელ-ფოსტის შეყვანის ველი
            Text(text="Email Address", modifier=Modifier.padding(horizontal=30.dp, vertical=10.dp),
                style=MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = emailState,
                onValueChange = {emailState=it},
                modifier=Modifier.padding(horizontal=30.dp).fillMaxWidth(),
                label = { Text(text = "Enter your email")},
                colors= OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = myGreen,
                    focusedLabelColor = myGreen,
                    cursorColor = myGreen,
                    selectionColors = TextSelectionColors(
                        handleColor = myGreen,
                        backgroundColor = myGreen.copy(alpha = 0.4f)
                    )
                )
            )
            Spacer(modifier=Modifier.height(13.dp))

            // არჩევანის გაკეთება (RadioButtons)
            Text(text="Select your favorite subject", modifier=Modifier.padding(horizontal=30.dp, vertical=10.dp),
                style=MaterialTheme.typography.titleMedium)

            Row(modifier=Modifier.padding(horizontal=30.dp), verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedOption == "Android",
                    onClick = { selectedOption = "Android" },
                    colors = RadioButtonDefaults.colors(selectedColor = myGreen))
                Text(text = "Android", style = MaterialTheme.typography.bodyMedium)
            }
            Row(modifier=Modifier.padding(horizontal=30.dp), verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedOption == "iOS",
                    onClick = { selectedOption = "iOS" },
                    colors = RadioButtonDefaults.colors(selectedColor = myGreen))
                Text(text = "iOS", style = MaterialTheme.typography.bodyMedium)
            }
            Row(modifier=Modifier.padding(horizontal=30.dp), verticalAlignment = Alignment.CenterVertically){
                RadioButton(
                    selected = selectedOption == "Web",
                    onClick = { selectedOption = "Web" },
                    colors = RadioButtonDefaults.colors(selectedColor = myGreen)
                )
                Text(text = "Web", style = MaterialTheme.typography.bodyMedium)
            }
            Spacer(modifier=Modifier.height(13.dp))
            // წესებზე დათანხმების სვიჩი
            Row(
                modifier = Modifier
                    .padding(horizontal = 30.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically, 
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "I agree to the Terms and Conditions", style = MaterialTheme.typography.titleMedium)
                Switch(
                    checked = isAgreed, 
                    onCheckedChange = { isAgreed = it },
                    colors = SwitchDefaults.colors(checkedTrackColor = myGreen)
                )
            }
        }
    }
}

// ვალიდაციის ფუნქცია - ამოწმებს არის თუ არა ველები ცარიელი
fun validator(name: String, date: String, email: String, selectedOption: String, isAgreed: Boolean): Boolean {
    return name.isNotEmpty() && date.isNotEmpty() && email.isNotEmpty() && selectedOption.isNotEmpty() && isAgreed
}

@Preview(showBackground = true)
@Composable
fun StudentFormPreview() {
    StudentForm()
}
