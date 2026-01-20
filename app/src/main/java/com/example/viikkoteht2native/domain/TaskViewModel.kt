package com.example.viikkoteht2native.domain
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.Dp
import androidx.lifecycle.ViewModel


class TaskViewModel : ViewModel() {

    var taskilista by mutableStateOf(listOf<Task>())
    var taskilistakaikki = listOf<Task>()
    var toggledone: Boolean = false


    init
    {
            taskilista = listOf(
            Task(1, "ruokalista", "lista", 1, "15-12-2026", true),
            Task(2, "kotitehtävät", "lista", 1, "04-12-2026", true),
            Task(3, "siivous", "aktiiviteetti", 1, "15-06-2026", false),
            Task(4, "pelaaminen", "aktiiviteeti", 1, "22-12-2025", false),
            Task(5, "kuntosali", "aktiiviteetti", 1, "17-12-2025", false)
        )
    }


    fun showDone()
    {
        //Log.d("toggledone status?", "$toggledone")
        if(!toggledone)
        {
            taskilistakaikki = taskilista
            taskilista.forEach { task ->
                if(task.done)
                {
                    taskilista = taskilista - task
                }
            }
            toggledone = true
        }
        else
        {
            taskilista = taskilistakaikki
            toggledone = false
        }
    }
    fun addTask(uusitaski: Task)
    {
        if(!toggledone)
        {
            taskilista = taskilista + uusitaski
            taskilistakaikki = taskilista
        }
        else
        {
            taskilista = taskilista + uusitaski
            taskilistakaikki = taskilistakaikki + uusitaski
        }
    }
    fun removeTask(id: Int)
    {
        taskilista = taskilista - taskilista[id]
        Log.d("taskilista", "$taskilista")

        if(taskilistakaikki.isNotEmpty()) {
            taskilistakaikki = taskilistakaikki - taskilistakaikki[id]
            Log.d("taskilistakaikki", "$taskilistakaikki")

        }
    }
    fun toggleDone(id: Int)
    {
        if(!taskilista[id].done)
        {
            val muutaTaskiDone = Task(
                id = taskilista[id].id,
                title = taskilista[id].title,
                description = taskilista[id].description,
                priority = taskilista[id].priority,
                dueDate = taskilista[id].dueDate,
                done = true   )

            val newlist = taskilista.toMutableList()
            newlist[id] = muutaTaskiDone
            newlist.toList()
            taskilista = newlist

        }
        else
        {
            val muutaTaskiDone = Task(
                id = taskilista[id].id,
                title = taskilista[id].title,
                description = taskilista[id].description,
                priority = taskilista[id].priority,
                dueDate = taskilista[id].dueDate,
                done = false   )

            val newlist = taskilista.toMutableList()
            newlist[id] = muutaTaskiDone
            newlist.toList()
            taskilista = newlist

        }

    }
    fun sortByDate()
    {
        taskilista = taskilista.sortedBy{it.dueDate.substring(0, 2)} //sorttaillaan ekaks päivät, sitten kuut ja lopuks vuoden mukaan
        taskilista = taskilista.sortedBy{it.dueDate.substring(3, 5)}
        taskilista = taskilista.sortedBy{it.dueDate.substring(6, 10)}

    }
    fun isValidText(text: String): Boolean {
        return text.matches(Regex("^(?:[01]?[0-9]|2[0-3])-[0-5]?[0-9](?:-[0-5]?[0-9]?[0-9]?[0-9])?\$"))
    }

}