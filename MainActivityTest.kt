package ma.forevertechnology.missionflow.presentation

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withText
import ma.forevertechnology.missionflow.R
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun dashboard_is_displayed_on_launch() {
        onView(withText("Pilotage SI & Missions")).check(matches(isDisplayed()))
    }

    @Test
    fun bottom_navigation_shows_main_sections() {
        onView(withText(R.string.dashboard)).check(matches(isDisplayed()))
        onView(withText(R.string.missions)).check(matches(isDisplayed()))
        onView(withText(R.string.consultants)).check(matches(isDisplayed()))
    }
}
