package com.example.viikkoteht2native

import android.os.Bundle
import android.util.DisplayMetrics
import android.view.WindowManager
import android.view.WindowMetrics

import androidx.compose.runtime.getValue
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxColors
import android.util.Log
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.viikkoteht2native.ui.theme.Viikkoteht2NativeTheme
import com.example.viikkoteht2native.domain.TaskViewModel
import com.example.viikkoteht2native.domain.Task
import com.example.viikkoteht2native.domain.Alert


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Viikkoteht2NativeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Homescreen(modifier = Modifier.padding(innerPadding))
                }

            }
        }
    }
}

@Composable
fun Homescreen(taskiViewModeli: TaskViewModel = viewModel(), modifier: Modifier = Modifier)
{
    var newTask by remember { mutableStateOf("") }
    var newTaskDate by remember { mutableStateOf("") }
    var showDialog = remember { mutableStateOf(false) }

    val configuration = LocalConfiguration.current
    val screenHeight = configuration.screenHeightDp.dp
    val screenWidth = configuration.screenWidthDp.dp

    //stackoverflowista lainattu funktio
    if (showDialog.value) {
        Alert(
            showDialog = showDialog.value,
            onDismiss = {showDialog.value = false})
    }

    Column(modifier
        .padding(15.dp)
        .verticalScroll(rememberScrollState())
        .height(screenHeight),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(fontSize = 35.sp,
            fontWeight = FontWeight.Bold,
            text = "Tehtävälista")
        LazyColumn(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .height(screenHeight/2) //sidotaan lazycolumnin koko näytön kokoon. plus, verticalscrollit heittää erroria ilman heightin määrittelyä.
                .border(2.dp, Color.Black),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            itemsIndexed(taskiViewModeli.taskilista) { index, task ->
                Text(
                    text = "${task.title} - Due: ${task.dueDate}",
                    fontSize = 25.sp
                )
                if (!taskiViewModeli.toggledone) {
                    Row(modifier = Modifier.height(40.dp))
                    {
                        Checkbox(
                            colors = CheckboxDefaults.colors(
                                checkedColor = Color.DarkGray,
                                uncheckedColor = Color.DarkGray,
                                checkmarkColor = Color.White),

                            checked = taskiViewModeli.taskilista[index].done,
                            onCheckedChange = {
                                taskiViewModeli.toggleDone(index)
                            })
                        Spacer(Modifier.weight(1f))
                        ElevatedButton(
                            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                            border = BorderStroke(1.dp, Color.Black),
                            onClick = {
                                taskiViewModeli.removeTask(index)
                            },
                        )
                        {
                            Text(text = "poista")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(5.dp))
                HorizontalDivider(
                    color = Color.Black
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Box(
            modifier = Modifier
                .padding(15.dp)
        ) {
            Row(
                modifier = Modifier
                    .border(2.dp, Color.Black),
                verticalAlignment = Alignment.CenterVertically

            )
            {
                Column()
                {
                TextField(
                modifier = Modifier.width(200.dp),
                value = newTask,
                onValueChange = { newTask = it },
                label = { Text("nimeä uusi taski:") }
                )
                TextField(
                modifier = Modifier.width(200.dp),
                value = newTaskDate,
                onValueChange = { newTaskDate = it },
                label = { Text("Anna takaraja taskille:") }
                )
                }
                Spacer(Modifier.weight(1f))
                ElevatedButton(
                    colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                    border = BorderStroke(1.dp, Color.Black),
                    onClick = {
                        if(taskiViewModeli.isValidText(newTaskDate)) //regex tsekkaa pvm oikean formaatin, muotoon 00-00-0000
                        {
                        val uusiTaski =
                            Task(
                                id = taskiViewModeli.taskilista.size + 1,
                                title = newTask,
                                description = "testi taski",
                                priority = 5,
                                dueDate = newTaskDate,
                                done = false
                            )
                        taskiViewModeli.addTask(uusiTaski)
                        newTask = ""
                        newTaskDate = ""
                        }
                        else
                        {
                            showDialog.value = true
                            newTask = ""
                            newTaskDate = ""
                        }
                    },
                )
                {
                    Text(text = "lisää taski")
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Column(
            modifier = Modifier.padding(10.dp)
                                .height(screenHeight/3),
            horizontalAlignment = Alignment.CenterHorizontally
        )
        {
            ElevatedButton(
                colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                border = BorderStroke(1.dp, Color.Black),
                onClick = {
                    taskiViewModeli.showDone()
                },
            )
            {
                Text(text = "näytä tekemättömät")
            }
            Spacer(Modifier.padding(10.dp))
            ElevatedButton(
                colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
                border = BorderStroke(1.dp, Color.Black),
                onClick = {
                    taskiViewModeli.sortByDate()
                },
            )
            {
                Text(text = "järjestele")
            }
        }
    }
}

