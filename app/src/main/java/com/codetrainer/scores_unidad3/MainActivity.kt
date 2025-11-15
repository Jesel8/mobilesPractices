package com.codetrainer.scores_unidad3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import com.codetrainer.scores_unidad3.data.datastore.DataStoreDarkMode
import com.codetrainer.scores_unidad3.data.local.AppDatabase
import com.codetrainer.scores_unidad3.data.repository.StudentRepository
import com.codetrainer.scores_unidad3.ui.AppNavigation
import com.codetrainer.scores_unidad3.ui.theme.Scores_unidad3Theme
import com.codetrainer.scores_unidad3.viewmodel.StudentViewModel
import com.codetrainer.scores_unidad3.viewmodel.StudentViewModelFactory
import com.codetrainer.scores_unidad3.viewmodel.ThemeViewModel
import com.codetrainer.scores_unidad3.viewmodel.ThemeViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var studentViewModel: StudentViewModel
    private lateinit var themeViewModel: ThemeViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(applicationContext)
        val repository = StudentRepository(database.studentDao())
        val studentViewModelFactory = StudentViewModelFactory(repository)
        studentViewModel = ViewModelProvider(this, studentViewModelFactory)[StudentViewModel::class.java]

        val dataStoreDarkMode = DataStoreDarkMode(applicationContext)
        val themeViewModelFactory = ThemeViewModelFactory(dataStoreDarkMode)
        themeViewModel = ViewModelProvider(this, themeViewModelFactory)[ThemeViewModel::class.java]

        setContent {
            val isDarkMode by themeViewModel.isDarkMode.collectAsState()

            Scores_unidad3Theme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(
                        studentViewModel = studentViewModel,
                        themeViewModel = themeViewModel
                    )
                }
            }
        }
    }
}