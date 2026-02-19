package com.example.android.architecture.blueprints.todoapp.tasks

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.android.architecture.blueprints.todoapp.R
import com.google.common.base.CharMatcher.isNot
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.not
import org.hamcrest.CoreMatchers.nullValue
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class TasksViewModelTest {
    @Test
    fun addNewTask_setNewTaskEvent(){
        //Given a fresh view model
        val testContext: Application = ApplicationProvider.getApplicationContext()
        val viewModel = TasksViewModel(testContext)
        //When addNewTask
        viewModel.addNewTask()
        //Then Event value should not be null
        val value =  viewModel.newTaskEvent.getOrAwaitValue()
        assertThat(value, (not(nullValue())))
    }


    @Test
    fun setFilter_setFilterTypeAllTasks_updateAllTasksUiComponents(){
        //Given a fresh view model
        val testContext: Application = ApplicationProvider.getApplicationContext()
        val viewModel = TasksViewModel(testContext)
        //When setFiltering to ALL_TASKS
        viewModel.setFiltering(TasksFilterType.ALL_TASKS)
        //Then update the currentFilteringLabel, noTasksLabel, noTaskIconRes tasksAddViewVisible with ALL_TASKS values
        val currFilterLabel = viewModel.currentFilteringLabel.getOrAwaitValue()
        val noTasksLabel = viewModel.noTasksLabel.getOrAwaitValue()
        val noTaskIconRes = viewModel.noTaskIconRes.getOrAwaitValue()
        val tasksAddViewVisible = viewModel.tasksAddViewVisible.getOrAwaitValue()

        assertThat(currFilterLabel, `is`(R.string.label_all))
        assertThat(noTasksLabel, `is`(R.string.no_tasks_all))
        assertThat(noTaskIconRes, `is`(R.drawable.logo_no_fill))
        assertThat(tasksAddViewVisible, `is`(true))
    }

    @Test
    fun setFilter_setFilterTypeActiveTasks_updateActiveTasksUiComponents(){
        //Given a fresh view model
        val testContext: Application = ApplicationProvider.getApplicationContext()
        val viewModel = TasksViewModel(testContext)
        //When setFiltering to ACTIVE_TASKS
        viewModel.setFiltering(TasksFilterType.ACTIVE_TASKS)
        //Then update the currentFilteringLabel, noTasksLabel, noTaskIconRes tasksAddViewVisible with ACTIVE_TASKS values
        val currFilterLabel = viewModel.currentFilteringLabel.getOrAwaitValue()
        val noTasksLabel = viewModel.noTasksLabel.getOrAwaitValue()
        val noTaskIconRes = viewModel.noTaskIconRes.getOrAwaitValue()
        val tasksAddViewVisible = viewModel.tasksAddViewVisible.getOrAwaitValue()

        assertThat(currFilterLabel, `is`(R.string.label_active))
        assertThat(noTasksLabel, `is`(R.string.no_tasks_active))
        assertThat(noTaskIconRes, `is`(R.drawable.ic_check_circle_96dp))
        assertThat(tasksAddViewVisible, `is`(false))
    }
    @Test
    fun setFilter_setFilterTypeCompletedTasks_updateCompletedTasksUiComponents(){
        //Given a fresh view model
        val testContext: Application = ApplicationProvider.getApplicationContext()
        val viewModel = TasksViewModel(testContext)
        //When setFiltering to COMPLETED_TASKS
        viewModel.setFiltering(TasksFilterType.COMPLETED_TASKS)
        //Then update the currentFilteringLabel, noTasksLabel, noTaskIconRes tasksAddViewVisible with COMPLETED_TASKS values
        val currFilterLabel = viewModel.currentFilteringLabel.getOrAwaitValue()
        val noTasksLabel = viewModel.noTasksLabel.getOrAwaitValue()
        val noTaskIconRes = viewModel.noTaskIconRes.getOrAwaitValue()
        val tasksAddViewVisible = viewModel.tasksAddViewVisible.getOrAwaitValue()

        assertThat(currFilterLabel, `is`(R.string.label_completed))
        assertThat(noTasksLabel, `is`(R.string.no_tasks_completed))
        assertThat(noTaskIconRes, `is`(R.drawable.ic_verified_user_96dp))
        assertThat(tasksAddViewVisible, `is`(false))
    }
}