package github.tom2433.lifttracker.ui.viewModels.models

import github.tom2433.lifttracker.data.utils.DateTimeCalculator

/**
 * enum to distinguish between different types of time frame filters
 */
enum class TimeFrameTarget {
    SCREEN,
    SESSION
}

/**
 * Time Frame State data class object to track the state of any time frame. Each method which
 * updates this "state" must return an updated instance of this object.
 */
data class TimeFrameState(
    val filterMap: Map<TimeFrameType, TimeFrameOptionState> = TimeFrameType.getDefaultFilterMap(),
    val pendingRefresh: Boolean = false,
    val displayLabel: String =
        TimeFrameOptionState(TimeFrameType.getDefaultTimeFrameType()).getDisplayLabel(),
    val sectionExpanded: Boolean = false,
    val sectionStage1Expanded: Boolean = false,
    val sectionStage2Expanded: Boolean = false,
    val activeTimeFrameOptionState: TimeFrameOptionState = TimeFrameOptionState(TimeFrameType.getDefaultTimeFrameType())
) {
    /**
     * Update the multiplier of the given timeFrameType by the given amount, and update
     */
    fun changeMultiplier(timeFrameType: TimeFrameType, amount: Int): TimeFrameState {
        val timeFrameOptionState: TimeFrameOptionState = filterMap[timeFrameType]
            ?: return this

        if (timeFrameType.defaultMultiplier == -1) {
            return this
        }

        val newMultiplier: Int = timeFrameOptionState.multiplier + amount

        if (newMultiplier < 1) {
            return this
        }

        // update multiplier
        var updatedTimeFrameState: TimeFrameState =  this.copy(
            filterMap = this.filterMap.mapValues { (thisTimeFrameType, thisTimeFrameOptionState) ->
                if (thisTimeFrameType == timeFrameType) {
                    thisTimeFrameOptionState.copy(
                        multiplier = newMultiplier
                    )
                } else {
                    thisTimeFrameOptionState
                }
            }
        )

        // update activeTimeFrameOptionState
        updatedTimeFrameState = updatedTimeFrameState.copy(
            activeTimeFrameOptionState = this.filterMap.getActiveTimeFrameOptionState()
                ?: return this
        )

        return updatedTimeFrameState
    }

    /**
     * Updates the active time frame and display label; does not hide the refresh button.
     */
    fun timeFrameSelected(timeFrameType: TimeFrameType): TimeFrameState {
        // set time frame to active
        var updatedTimeFrame: TimeFrameState = this.copy(
            filterMap = this.filterMap.mapValues { (thisTimeFrameType, thisTimeFrameOptionState) ->
                if (thisTimeFrameType == timeFrameType) {
                    thisTimeFrameOptionState.copy(
                        active = true
                    )
                } else {
                    thisTimeFrameOptionState.copy(
                        active = false
                    )
                }
            }
        )

        // update active time frame option state
        updatedTimeFrame = updatedTimeFrame.copy(
            activeTimeFrameOptionState = updatedTimeFrame.filterMap[timeFrameType] ?: return this
        )

        // update display label
        updatedTimeFrame = updatedTimeFrame.copy(
            displayLabel = updatedTimeFrame.activeTimeFrameOptionState.getDisplayLabel()
        )

        return updatedTimeFrame
    }

    /**
     * Shows/hides the refresh button
     */
    fun setPendingRefresh(isPendingRefresh: Boolean): TimeFrameState {
        return this.copy(
            pendingRefresh = isPendingRefresh
        )
    }

    /**
     * flips the status of open/closed.
     */
    fun toggleSection(): TimeFrameState {
        return this.copy(
            sectionExpanded = !this.sectionExpanded
        )
    }

    /**
     * Starts stage 1 of open animation
     */
    fun openStage1(): TimeFrameState {
        return this.copy(
            sectionStage1Expanded = true
        )
    }

    /**
     * Starts stage 2 of open animation
     */
    fun openStage2(): TimeFrameState {
        return this.copy(
            sectionStage2Expanded = true
        )
    }

    /**
     * Starts stage 1 of close animation (chronologically this is stage 2)
     */
    fun closeStage1(): TimeFrameState {
        return this.copy(
            sectionStage1Expanded = false
        )
    }

    /**
     * Starts stage 2 of close animation (chronologically this is stage 1)
     */
    fun closeStage2(): TimeFrameState {
        return this.copy(
            sectionStage2Expanded = false
        )
    }
}

fun Map<TimeFrameType, TimeFrameOptionState>.getActiveTimeFrameOptionState(): TimeFrameOptionState? {
    for (timeFrameOptionState in this.values) {
        if (timeFrameOptionState.active) {
            return timeFrameOptionState
        }
    }

    return null
}

data class FilterState(
    val selectedElementName: String? = null,
    val elementList: List<Pair<String, Int>> = emptyList(),
    val dropdownExpanded: Boolean = false,
    val fetchLimit: Int = 10,
    val totalNumberOfElements: Int = 0
)

enum class FilterType(
    val label: String,
    val defaultElementLabel: String
) {
    SESSION_NAME(
        label = "Session name:",
        defaultElementLabel = "Any"
    ),
    MUSCLE_GROUP(
        label = "Contains Muscle group:",
        defaultElementLabel = "Any"
    ),
    LIFT_NAME(
        label = "Contains lift:",
        defaultElementLabel = "Any"
    )
}

enum class TimeFrameType(
    val defaultMultiplier: Int,
    val label: String,
    val defaultActiveStatus: Boolean = false,
) {
    ALL_TIME(-1, "All time", true),
    PAST_WEEK(1, "Past # of weeks:"),
    PAST_MONTH(1, "Past # of months:"),
    PAST_YEAR(1, "Past # of years:"),
    LAST_SESSION_ONLY(1, "Last # of sessions:"),
    CUSTOM_DATE_RANGE(-1, "Custom date range");

    fun getNumSessionsToFetch(multiplier: Int): Int? {
        return when (this) {
            ALL_TIME -> null
            PAST_WEEK -> null
            PAST_MONTH -> null
            PAST_YEAR -> null
            CUSTOM_DATE_RANGE -> null
            LAST_SESSION_ONLY -> multiplier
        }
    }

    fun getStartDate(sessionDate: String, multiplier: Int): String? {
        return when (this) {
            ALL_TIME -> null
            PAST_WEEK -> DateTimeCalculator.calculateStartDate(
                today = sessionDate,
                daysBeforeToday = DateTimeCalculator.DAYS_PER_WEEK * multiplier.toLong()
            )
            PAST_MONTH -> DateTimeCalculator.calculateStartDate(
                today = sessionDate,
                daysBeforeToday = DateTimeCalculator.DAYS_PER_MONTH * multiplier.toLong()
            )
            PAST_YEAR -> DateTimeCalculator.calculateStartDate(
                today = sessionDate,
                daysBeforeToday = DateTimeCalculator.DAYS_PER_YEAR * multiplier.toLong()
            )
            else -> null
        }
    }

    companion object {
        fun getDefaultFilterMap(): Map<TimeFrameType, TimeFrameOptionState> {
            return mapOf(
                ALL_TIME to TimeFrameOptionState(ALL_TIME),
                PAST_WEEK to TimeFrameOptionState(PAST_WEEK),
                PAST_MONTH to TimeFrameOptionState(PAST_MONTH),
                PAST_YEAR to TimeFrameOptionState(PAST_YEAR),
                LAST_SESSION_ONLY to TimeFrameOptionState(LAST_SESSION_ONLY),
                CUSTOM_DATE_RANGE to TimeFrameOptionState(CUSTOM_DATE_RANGE)
            )
        }

        fun getDefaultTimeFrameType(): TimeFrameType {
            for (timeFrameType in TimeFrameType.entries) {
                if (timeFrameType.defaultActiveStatus) {
                    return timeFrameType
                }
            }
            return ALL_TIME
        }
    }
}

data class TimeFrameOptionState(
    val timeFrameType: TimeFrameType,
    val multiplier: Int = timeFrameType.defaultMultiplier,
    val active: Boolean = timeFrameType.defaultActiveStatus
) {
    fun getStartDate(today: String? = null): String? {
        return timeFrameType.getStartDate(today ?: DateTimeCalculator.getCurrentIsoDate(), multiplier)
    }

    fun getNumSessionsToFetch(): Int? {
        return timeFrameType.getNumSessionsToFetch(multiplier)
    }

    fun getDisplayLabel(): String {
        if (multiplier == timeFrameType.defaultMultiplier) {
            return when (timeFrameType) {
                TimeFrameType.ALL_TIME -> "All time"
                TimeFrameType.PAST_WEEK -> "Past week"
                TimeFrameType.PAST_MONTH -> "Past month"
                TimeFrameType.PAST_YEAR -> "Past year"
                TimeFrameType.LAST_SESSION_ONLY -> "Last session only"
                TimeFrameType.CUSTOM_DATE_RANGE -> "Custom date range"
            }
        } else {
            return when (timeFrameType) {
                TimeFrameType.ALL_TIME -> "All time"
                TimeFrameType.PAST_WEEK -> "Past $multiplier weeks"
                TimeFrameType.PAST_MONTH -> "Past $multiplier months"
                TimeFrameType.PAST_YEAR -> "Past $multiplier years"
                TimeFrameType.LAST_SESSION_ONLY -> "Last $multiplier sessions only"
                TimeFrameType.CUSTOM_DATE_RANGE -> "Custom date range"
            }
        }
    }
}