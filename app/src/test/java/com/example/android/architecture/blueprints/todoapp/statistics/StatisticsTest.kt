package com.example.android.architecture.blueprints.todoapp.statistics

import com.example.android.architecture.blueprints.todoapp.data.Task
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Test

class StatisticsTest {
    @Test
    fun getActiveAndCompletedStats_noComplete_hundredActiveZeroComplete(){
        // Given Active tasks only with no completed tasks as input
        val tasks = listOf<Task>(
            Task("ssss","ssss",false),
            Task("aaaa","aaaa",false),
            Task("dasd","asddas",false),
            Task("aasdasdaaa","aaasdasaa",false),
            Task("dsa","aaasddasaa",false),
        )
        //When we call getActiveAndCompletedStats with the given input
        val result = getActiveAndCompletedStats(tasks)
        //Then we get 0 completed and 100% active

        assertThat(result, `is` (StatsResult(100f, 0f)))
    }
    @Test
    fun getActiveAndCompletedStats_twoCompletedThreeActive_sixtyActiveFortyComplete(){
        // Given 2 Active tasks and three completed tasks as input
        val tasks = listOf<Task>(
            Task("ssss","ssss",false),
            Task("aaaa","aaaa",true),
            Task("dasd","asddas",true),
            Task("aasdasdaaa","aaasdasaa",false),
            Task("dsa","aaasddasaa",false),
        )
        //When we call getActiveAndCompletedStats with the given input
        val result = getActiveAndCompletedStats(tasks)
        //Then we get 40% completed and 60% active

        assertThat(result, `is` (StatsResult(60f, 40f)))
    }
    @Test
    fun getActiveAndCompletedStats_emptyList_zeroActiveZeroCompleted(){
        // Given Empty List as input
        val tasks = emptyList<Task>()
        //When we call getActiveAndCompletedStats with the given input
        val result = getActiveAndCompletedStats(tasks)
        //Then we get 0 completed and 0 active

        assertThat(result, `is` (StatsResult(0f, 0f)))
    }

    @Test
    fun getActiveAndCompletedStats_null_zeroActiveZeroCompleted(){
        // Given null as input
        val tasks = null
        //When we call getActiveAndCompletedStats with the given input
        val result = getActiveAndCompletedStats(tasks)
        //Then we get 0 completed and 0 active

        assertThat(result, `is` (StatsResult(0f, 0f)))
    }
}