package com.aniruddha81.mediprompt

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import com.aniruddha81.mediprompt.alarm.AlarmSchedulerImpl
import com.aniruddha81.mediprompt.models.NavItem
import com.aniruddha81.mediprompt.pages.aiAsstPage.AiAsst
import com.aniruddha81.mediprompt.pages.alarmPage.HomeScreen
import com.aniruddha81.mediprompt.pages.profilePage.Profile
import com.aniruddha81.mediprompt.viewModels.AlarmActivityViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(modifier: Modifier = Modifier) {

    val navItemList = listOf(
        NavItem(
            label = "Home",
            icon = Icons.Default.Home,
            iconContentDescription = "Home"
        ),
        NavItem(
            "Ai Assistant",
            icon = Icons.Default.Notifications,
            iconContentDescription = "Ai Assistant"
        ),
        NavItem("Profile", icon = Icons.Default.Person, iconContentDescription = "Profile"),
    )

    var selectedIndex by remember {
        mutableIntStateOf(0)
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                navItemList.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = {
                            selectedIndex = index
                        },
                        icon = {
                            Icon(
                                imageVector = navItem.icon,
                                contentDescription = navItem.iconContentDescription
                            )
                        },
                        label = {
                            Text(text = navItem.label)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        ContentScreen(
            modifier = Modifier.padding(paddingValues = innerPadding),
            selectedIndex = selectedIndex
        )
    }
}


/****
 *
 * Look into creating a NavGraph using NavHost with routes.
 * This nav approach works fine for this small project
 * But its probably better to use something like this:
 * https://developer.android.com/develop/ui/compose/navigation#bottom-nav
 *
 *
 * Also -- you are creating a viewmodel here
 * and then passing it down into your composables
 * best to try and avoid doing this
 * best approach is to just pass down what you need from the viewmodel instead
 * all you are using further down is:
 *
 * viewModel.showAlertDialog.value
 * viewModel.insertAlarm
 * val alarms by viewModel.alarms.collectAsState()
 * viewModel.deleteAlarmItemById
 *
 * no need to pass entire viewmodel down thru all your composables
 * just pass the functions and state values
 *
 *
 * do something like this in mainactivity
 * private val alarmViewModel: AlarmViewModel by viewModels()
 * setContent {
 *  val alarms by viewModel.alarms.collectAsState()
 * }
 *
 * and then just pass down state and viewmodel functions to composables
 *
 * ****/

@Composable
fun ContentScreen(modifier: Modifier = Modifier, selectedIndex: Int) {
    val viewModel: AlarmActivityViewModel = hiltViewModel()
    val alarmSchedulerImpl = AlarmSchedulerImpl(LocalContext.current)
    when (selectedIndex) {
        0 -> HomeScreen(modifier, viewModel, alarmSchedulerImpl)
        1 -> AiAsst(modifier)
        2 -> Profile(modifier)
    }
}


















