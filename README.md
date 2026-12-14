# LiftTracker (Lift Tracker Note)

Lift Tracker (Lift Tracker Note) is an open-sourced Android workout tracking and data visualization project developed using Kotlin and Jetpack Compose. It allows users to record workout sessions, organize lifts by muscle group, and track weight, reps, or time for each set. It supports multiple profiles and stores workout data locally using Room, with statistics and charts to help users review their training and track progress over time.

The goal of Lift Tracker Note is to provide users with the ease-of-use and customizability of a notes app while offering the option to view advanced analyses providing a clear and concise visualization of progressive overload for any component, including sessions, muscle groups, lifts, lift sets, and custom groups of the aforementioned components.

The "Note" part of Lift Tracker Note implies that users shall define everything from muscle group names, lift names, lift metric types (time vs. reps), set names, session names, unit names, and "notes" for every single one of these elements with the exception of units. Notes shall not have a length limit; users can write pages in one single note if they desire, and the UI should accommodate this via overflow ellipses when an element is deselected and weighted layouts to display the entire text when selected.

Analyses should **always** provide the option to adjust the timeframe and filter out elements that are undesired. Users can create custom keywords to include in notes which allow this filtering to become more customizable.

## Contents

- [Screenshots](#screenshots)
- [Running the project](#running-the-project)
- [Architecture](#architecture)
- [Development](#development)
- [Data Structure](#data-structure)
- [Development Notes](#development-notes)
- [Acknowledgments](#acknowledgments)

## Screenshots

### Sessions Screen

| Dark theme | Light theme |
| :---: | :---: |
| <img width="280" alt="sessions-screen-dark" src="https://github.com/user-attachments/assets/24c59664-f031-4ecd-a6de-3ac0e175787e" /> | <img width="280" alt="sessions-screen-light" src="https://github.com/user-attachments/assets/08e95fcc-9143-4015-92a4-34405bd32c3b" /> |

### Session Card

| Dark theme | Light theme |
| :---: | :---: |
| <img width="280" alt="session-card-dark" src="https://github.com/user-attachments/assets/57b37a4f-329b-40b5-ab2f-b6fe237efd34" /> | <img width="280" alt="session-card-light" src="https://github.com/user-attachments/assets/00627172-cbcd-493f-8623-db133567b9ed" /> |

### Session Summary

| Dark theme | Light theme |
| :---: | :---: |
| <img width="280" alt="session-summary-dark" src="https://github.com/user-attachments/assets/9dd5194d-b19a-4363-a183-ce5eb50bdeeb" /> | <img width="280" alt="session-summary-light" src="https://github.com/user-attachments/assets/08bf01a1-68fb-48b7-93d8-80708a2b0f01" /> |

### Lift Summary

| Dark theme | Light theme |
| :---: | :---: |
| <img width="280" alt="lift-summary-dark" src="https://github.com/user-attachments/assets/f2d9c17b-3587-41ba-a5fe-bfc3c4a5b9ad" /> | <img width="280" alt="lift-summary-light" src="https://github.com/user-attachments/assets/22d23952-7213-448c-98ed-ddd28cbfe287" /> |

### Muscle Groups Screen

| Dark theme | Light theme |
| :---: | :---: |
| <img width="280" alt="muscle-groups-screen-dark" src="https://github.com/user-attachments/assets/aafd473a-0217-4af0-9da1-f2f64f64a3e3" /> | <img width="280" alt="muscle-groups-screen-light" src="https://github.com/user-attachments/assets/faf71acf-cc42-4509-b8a3-9fe5c5733188" /> |

## Running the project

1. Clone this repository.
2. Open the `Workspace` folder in Android Studio.
3. Let Gradle sync and install any required SDK components when prompted.
4. Run the `app` configuration on an emulator or Android device running API 24 or higher.

---

## Architecture

- Jetpack Compose and Material 3 provide the UI.
- ViewModels manage screen state using StateFlow.
- Repositories connect the ViewModels to Room database queries.
- Kotlin coroutines and Flow handle asynchronous work and observable data.
- Room migrations preserve existing workout data when the database structure changes.

## Development

LiftTracker is under active development. The feature outline below includes completed, in-progress, and planned features. Some features are being developed on separate branches and are not yet available on `main`.

### Features:

- [x] F1: Backend database design
    - Add a set metric for time, in addition to weight and reps
    - Ensure that the viewModels have access to the database
    - Check if a user profile exists. If none do, then prompt the user to create one.
- [x] F2: Menu drawer with basic elements:
    - Begin Session
    - Muscle Groups
    - Sessions
    - Calendar
    - Switch Profile
    - Divider ---
    - Analytics
    - Tools
    - Settings
- [x] F2-1: Map menu drawer items with screens where applicable
- [ ] (maybe) F3: Colorscheme:
    - Default to preset colorscheme
    - Toggle dynamic color
    - Toggle Dark theme
- [x] F4: Implement Switch Profile functionality
- [x] F5: Allow user to add, edit, and delete muscle groups in the muscle groups screen.
    - each muscle group will be displayed as a card.
    - each card will display the muscle group name and note, as well as the following:
        - number of lifts created
        - number of sessions trained (total)
        - average number of sessions/week
        - average number of sets/session
        - average number of sets/week
        - average number of reps per set
        - last date trained (today, yesterday, two days ago, three, ... six, one week, over a week, one month, over a month, two months...)
        - button to edit
        - button to delete
        - eventually:
            - a minimal line graph showing average progress over time (user can change timeframe in preferences)
            - color representing status of improving, maintaining, or declining
- [x] F6: When a muscle group card is clicked, it animates a dropdown container with cards representing all lifts for that muscle group
    - lifts should be shown in a flow row so that the user can easily reach the bottom add button.
    - Move the edit/delete buttons for the muscle group card to a 3-dot menu at the top right of the card itself, and replace the edit/delete button section with one big add lift button. Make this add lift button thinner too.
    - Clicking on a lift card will transition itself into a LiftScreen with all lift statistics. The three dot menu from the lift card will transform into a three dot menu on the lift screen which will allow the user to edit the lift and move it to a different muscle group.
    - Lift Screen will include:
        - Lift name and note
        - Lift's muscle group, metric type (reps/time), unit name (user-defined)
        - last date trained (today, yesterday, 2 days ago, etc.)
        - Filter chips for preset time frames of Past Month, Past Year, and Lifetime including the following data:
            - total # of sets performed
            - avg. # of sets per session
            - % of overall set volume
            - % of set volume for the muscle group
            - Avg. weight
            - Avg. # of reps per set \~or\~ Avg. time per set
- [x] F8: Implement the Record Session screen
    - Clicking the Begin session nav drawer element will bring the user to the Record Session screen, which contains one large central button containing the Play Arrow icon.
    - Clicking this play arrow icon will create a new lift_day in the database, with the in_progress column set to true
        - if a session (lift_day) is in progress, the Begin Session nav drawer element will change its text to "Resume Session" and will change color to tertiary container.
    - Clicking the play arrow will also transition the button into the Session In Progress Screen, which contains a header row at the top with a fixed position.
        - this header row contains a pencil icon on the left with the lift session's name and note directly beside it to the right, as well as today's date.
        - All the way on the right is the Finish button, which will delete the lift_day if the user has not recorded any lifts for it, or it will change the in_progress column of the current lift_day to false (current functionality).
    - Clicking the header row section with the pencil icon and lift_day name and note will popup an element entry dialog allowing the user to edit the name and note of the current session.
- [ ] F9: (In progress) Implement the Sessions Screen
    - interactable list of sessions that the user has logged
    - should stay relatively simple while maximizing functionality
    - user can customize time frame from which sessions are fetched, only displaying 10 at a time with an option to load more at the bottom. By default, the sessions screen uses the "All time" timeframe while only displaying the 10 most recent sessions. Other timeframe options include:
        - Past week
        - Past 2 weeks
        - Past month
        - Custom date range (prompts the user with a datepicker)
        - <ins>**(not implemented yet)**</ins> View by week (allows the user to cycle thru the weeks they've trained via forward and backward icon buttons)
    - Donut chart is present at the top of the screen showing the set distribution across muscle groups within the user-specified timeframe (not affected by the fetch limit)
    - Donut charts are also present on the session cards showing the muscle group set distribution of that particular session. User can hide these donut charts via the icon buttons at the top right of the list of session cards.
    - When a session card is selected, it will display its muscle group frequency donut chart. It will also display the following elements:
        - number of sets per muscle group as shown in the session in progress screen
        - list of lift sets and their set metric values in the order of which they were trained. If two sets of the same lift were trained at different parts of the session, they will appear as such.
        - If a set of a new lift is present, a new lift header will pop up to group those sets together. lift groups should be able to be expanded and collapsed.
        - user shall be able to long-tap a particular set, where an edit button will pop up. If the user clicks it, a dialog will prompt the user to edit all of the fields associated with a set, including the set name and note, the weight metric note, and the second metric note. User can also reorder this set via up/down buttons, or delete it via the delete button, all of which are in this expandable section.
    - User can filter the sessions displayed by session name, muscle group trained, lift trained, and by a string contained in a note.
    - <ins>**Everything beyond this point has not been implemented yet**</ins>
    - user shall view all set sections in all historical lift cards by pressing the "expand all" button at the top of the DisplayAllSetDataForSession.
    - An expandable/collapsible analytics section to display analytics data in each expanded session section (determine what to put here). some ideas:
        - line graph showing deviation from the average (+, -) for each lift or for each set, take into account the session set number if possible.
            - This should contain three options for metric: weight, reps or time, and weight per rep or weight per minute.
            - Should contain more options for time frame: past month, past two months, past year, all time
            - The x axis should represent the session set number. For session set numbers where the user has not trained the particular lift, the line should be broken or dotted.
        - line graph showing the progression of all sessions that have the name of the given session, if and only if there are at least three other sessions with the same name.
            - should also contain three options for metric: weight, reps or time, and weight per rep or weight per minute.
- [ ] F10: Revamp the muscle groups screen
    - add a "sort by" functionality
    - lift cards should be displayed differently to allow for easier visibility in a smaller area; currently they take up too much room. (fill max width, thinner with potentially alternating colors)
    - raw data on the muscle group cards should not load in until after the user has clicked it, with the exception of name, note, and last date trained
        - raw data to load in should include:
            - a pie chart showing the lift distribution of the muscle group (how much of each lift is trained) with customizable timeframe.
    - Implement Minimal Line Graphs for Muscle Group Cards and Lift screens.
        - user must be able to change timeframe in preferences
        - show color representing status of improving, maintaining, or declining.
    - revamp the lift screen
        - add a custom date range picker to customize which timeframe the lift statistics apply to
        - remove the % of overall set volume, it doesn't make sense
        - simplify the lift statistics so that they are easier to read.
        - implement most recent lift sets (historical lift set cards)
        - implement average line graph distribution for weight, reps/time, and weight per rep or weight per minute. Account for times when the lift usually only has one set.
- [ ] F11: revamp the record session screen
    - experiment with colors; maybe change the solid colored cards to cards with borders only.
    - the search functionality for the existing lift entry card should also search muscle groups in addition to lift names.
    - Implement the viewing of historical data for each lift in progress. Button to animate the visibility of this data should be above the top lift set in progress card, and it should bring down an outlined section showing the sets of the most recent session of which this lift was trained.
        - The name of the session, the date, and the note for the session should be viewable, along with the muscle groups trained during.
        - Optional ability to view the second most recent session as well as the third, fourth, etc.
    - potentially expandible/collapsable analytics section to display the average distribution of weight, reps/time, weight per rep, or weight per minute in relation to the current session's distribution. Include time frame tags as well. Try to also include labels for data points.
- [ ] F12: Implement the settings screen
    - add a setting for managing units
- [ ] F13: Code cleanup and refinement
    - documentation everywhere
    - experiment with lazy columns vs. keyed columns.


### Misc. things to do:

- [x] edit the profile note color on the switch profile nav drawer dropdown element to improve readability issues due to contrast.
- [x] change the name of the ```units``` table to ```lift_units``` to avoid confusion with Kotlin's ```Unit``` type.
- [x] move the scrollable columns on the dialogs so the user can see the buttons the entire time

## Data Structure

All workout data is stored locally in the Room database named `lift_tracker_database`. Below is the structure of this data on `main`.

### Tables

#### ```sessions```

The purpose of the ```sessions``` table is to keep track of all the sessions that the user has logged. A single row represents one session, and the user may record multiple sessions on one calendar day.

The ```sessions``` table has 7 columns:

- ```id``` (INTEGER): primary key. This is the main identifier that the ```lift_sets``` table uses to associate set data with a specific session.
- ```in_progress``` (INTEGER): indicates whether the session is in progress (1) or completed (0).
- ```profile_id``` (INTEGER): foreign key referring to ```profiles```. This is what links the session to the appropriate profile.
- ```session_number``` (INTEGER): the number of the session; e.g. ```1```, ```2```, ```3```, etc.
- ```session_label``` (TEXT): the name of the session; e.g. ```"Session 1"```, ```"Session 2"```, ```"Session 3"```, etc. as default. The user can change this name.
- ```date``` (TEXT): The date that the session was recorded in ISO-8601 format: YYYY-MM-DD
- ```note``` (TEXT): a user-written note for the session, may be blank

#### ```lift_sets```

The purpose of the ```lift_sets``` table is to keep track of all sets that the user has completed. It also links each set with the specific lift that was trained, its muscle group, and the session that the user completed the set in.

The ```lift_sets``` table has 9 columns:

- ```id``` (INTEGER): primary key. This is the main identifier that the ```set_metrics``` table uses to associate specific set data (weight, reps, or time) with a specific set that was completed for a specific lift in a specific session.
- ```session_id``` (INTEGER): foreign key referring to ```sessions```. This is what links this set to a particular session.
- ```lift_id``` (INTEGER): foreign key referring to ```lifts```. This is what links this set to a particular lift (e.g., bicep curls).
- ```muscle_group_id``` (INTEGER): foreign key referring to ```muscle_groups```. This is what links this set to a particular muscle group (e.g., biceps).
- ```lift_set_number``` (INTEGER): this set number identifies when this set took place, only in relation to the other sets completed for this specific lift in this specific session.
- ```session_set_number``` (INTEGER): this set number identifies when this set took place, in relation to all other sets completed in this specific session.
- ```muscle_group_session_set_number``` (INTEGER): this set number identifies when this set took place, in relation to all other sets completed for this specific muscle group in this specific session.
- ```set_label``` (TEXT): just a string containing the name of the set (e.g., ```"Set 1"```, ```"Set 2"```, ```"Set 3"```, etc. as default). The user can change this label.
- ```set_note``` (TEXT): a user-written note for the set, may be blank

#### ```lifts```

The purpose of the ```lifts``` table is to store the names of all the different user-created lifts and link them to their corresponding muscle groups.

The ```lifts``` table has 6 columns:

- ```id``` (INTEGER): primary key. This is the main identifier that the ```lift_sets``` table uses to associate lift names with set data.
- ```muscle_group_id``` (INTEGER): foreign key referring to the ```muscle_groups``` table. This is what links each lift to its corresponding muscle group.
- ```unit_id``` (INTEGER): foreign key referring to the ```lift_units``` table. This is what links each lift to its corresponding user-written unit.
- ```name``` (TEXT): the user-specified name for the lift.
- ```metric_type``` (INTEGER): Int indicating if the lift's second metric will be measured in reps (1) or time (2). Time values are stored in minutes.
- ```note``` (TEXT): a user-written note for the lift, may be blank

#### ```muscle_groups```

The purpose of the ```muscle_groups``` table is to store the user-generated names for all the muscle groups and link them to their corresponding profile.

The ```muscle_groups``` table has 4 columns:

- ```id``` (INTEGER): primary key. This is the main identifier that the ```lifts``` table uses to associate lift names with muscle groups.
- ```profile_id``` (INTEGER): foreign key referring to the ```profiles``` table. This is what links each muscle group to its corresponding user (profile).
- ```name``` (TEXT): the user-specified name for the muscle group.
- ```note``` (TEXT): a user-written note for the muscle group, may be blank.

#### ```set_metrics```

The purpose of the ```set_metrics``` table is to store all of the user's set metrics (weight and rep or time data) and link them to their corresponding set (which is linked to the corresponding lift and the corresponding session via foreign keys).

The ```set_metrics``` table has 5 columns:

- ```id``` (INTEGER): primary key. This is the main identifier for each set metric.
- ```set_id``` (INTEGER): foreign key referring to the ```lift_sets``` table. This is what links each lift metric to its corresponding set.
- ```metric_position``` (INTEGER): this indicates whether the metric is a weight value or a rep/time value. ```1``` indicates weight, and ```2``` indicates reps or time, depending on the lift's ```metric_type```.
- ```value``` (REAL): this indicates the number of reps performed, the weight value, or the time value for the specific set. Time values will be stored as doubles representing minutes, e.g. 1 minute and 30 seconds = 1.5 minutes
- ```note``` (TEXT): a user-written note for the metric, may be blank.

#### ```profiles```

The purpose of the ```profiles``` table is to store the names of all the profiles that the user has created. The profile is linked to its data via the ```muscle_groups``` and ```sessions``` tables.

The ```profiles``` table has 4 columns:

- ```id``` (INTEGER): primary key. This is the main identifier used to distinguish between each profile.
- ```name``` (TEXT): the user-written name for the profile.
- ```active``` (INTEGER): indicates whether the current profile is active (1) or not active (0)
- ```note``` (TEXT): a user-written note for the profile, may be blank.

#### ```lift_units```

The purpose of the ```lift_units``` table is to store the names of all the user-written units, which are added to different lifts. The units table is designed to be independent of profiles, so multiple profiles can use the same unit.

The ```lift_units``` table has two columns:

- ```id``` (INTEGER): primary key. This is the main identifier that the ```lifts``` table uses to associate lifts with their appropriate units.
- ```name``` (TEXT): the user-written name of the unit

> [!NOTE]
>
> The foreign key from ```lifts.unit_id``` prevents a lift unit from being deleted while a lift still uses it.

---

## Development Notes

<details>
<summary>Pre-Dev Notes</summary>

### Things I'd like to see

- add an option in settings to turn the entire app into a task tracker (why not)
- In the workout logger:
    - Completed sets should show up as collapsable/expandable cards when completed.
    - All weight/rep/note data for the given session should always be able to be viewed at any point throughout the lift.
    - Sets from earlier days should be displayed as a different color.
    - **maybe** Stopwatch, potentially the ability to lap for sets/rests
- In general:
    - have the graphs on the lift screens, maybe not the analytics page.
    - Ability to switch between different color schemes or turn on/off dynamic color
    - Ability to switch between light/dark theme or use system default
    - Potentially providing insights on certain lift days based on probability distributions
    - Ability to add a lift to multiple muscle groups?
    - Sets should be able to be viewed at any point for the duration of the workout
        - earlier sets could be displayed as a different color
    - ability to save workout summary text and upload automatically to Garmin/Strava
        - I think strava provides the ability to do this. Garmin does not. Maybe give the user some text to copy.
    - Should be able to enter a previous workout day and continue it in play mode.
    - Ability to give an unknown value for reps if you don't remember - should just average the before and after for graph points.
- Backend:
    - Add start time and end time to each Day
    - Export lift data to excel

---

</details>

<details>
<summary>Prompts sent to Codex for development</summary>

### F5_3.1:

#### Calculate stats for each muscle group

**The purpose of the prompt below was to calculate the muscle group statistics and store them in a list of objects that could be shown on the MuscleGroupsScreen:**

Now I want you to implement the necessary code (now you will modify the project) in order to calculate and populate the muscleGroupList, which you will have to change to a list of MuscleGroupDetail objects. You may need to fully study the way that the data is formatted and stored in the database to ensure that your code works and is accurate. Each of the MuscleGroupDetail objects must contain the following fields:

name (String) - the name of the muscle group.

note (String) - the note of the muscle group (keep as is, even if it is blank).

numLifts (Int) - the number of lifts that are stored in the lifts table with the given muscle_group_id; if the user has not added any lifts to the muscle group, this should just end up being zero.

numSessions (Int) - the number of days that the user has trained this muscle group; this must be calculated by looking at the lift_sets table where you can find the specific days that lifts were trained on, then looking at the lift that the lift_set is categorized under, then looking at the muscle group that that lift belongs to, and counting the number of days that have lift_sets that are categorized under lifts that belong to the given muscle group.

avgNumSessionsPerWeek (Double) - this averages the number of sessions that the user has recorded for each week; today, no matter the current day of the real calendar week, should be considered the seventh and last day of the current week; the current week should be included in this average, along with every week before it, with the last day of the second most recent week being 7 days ago (today - 7) and the first day of the second most recent week being 13 days ago (today - 13), and so on and so forth for the 3rd most recent week, 4th, 5th, 6th, etc. Keep in mind that the dates are stored in the database in ISO-8601 format.

avgNumSetsPerSession (Double) - You should average the number of sets in lift_sets that belong to any lift that is categorized under the given muscle group performed on each day_id. Keep in mind that a day_id represents one and only one session. This average will be the average number of sets performed for this muscle group for each day.

avgNumSetsPerWeek (Double) - You should average the number of sets that the user has performed for this muscle group for each week. Similar to the other attributes that involve weekly averages, today will always be considered the last day of the most recent week.

avgNumRepsPerSet (Double) - You should average the number of reps that the user has performed for each set that has been performed for each lift that belongs to this muscle group. Note that some lifts may have a metric_type of 2, which indicates that the lift is measured in time, not reps. Ignore these lifts that use time for this calculation. If the muscle group contains only lifts that are measured in time, assign the Double value of -1.0 to this attribute.

lastDateTrained (String) - This string should contain the value "Today" if the muscle group has any lift that was last performed today, "Yesterday" if it has a lift that was last performed yesterday (today - 1), "2 days ago" if it has a lift that was last performed the day before yesterday (today - 2), and so on and so forth until you reach "7 days ago", where instead of assigning "7 days ago", you shall assign "1 week ago" for this day, then "Over 1 week ago" for each day included in the range today - 8 to today - 13 inclusive, then "2 weeks ago" for today - 14, then "Over 2 weeks ago" for each day included in the range today - 15 to today - 20 inclusive, then "3 weeks ago" for today - 21, and so on and so forth until you reach what would normally be "4 weeks ago" from following this pattern, which will instead be "1 month ago". After this point, follow a similar pattern but for "Over 1 month ago", "2 months ago", "Over 2 months ago", "3 months ago", "Over 3 months ago" and so on and so forth until you reach "1 year ago", after which it will be "Over 1 year ago" which is the farthest back that shall be categorized. Everything before that point will just be considered "Over 1 year ago". If the user has not yet trained any lift belonging to this muscle group, the value should just be "N/A".

You must populate this List of MuscleGroupDetail objects in the init block of MuscleGroupsViewModel such that its values may change if the database changes during runtime. Be sure to comment your new code thoroughly so it is obvious what each line does, and add " - Codex" at the end of each of your comments to show that your code was written by you. You may need to add more query functions to the DAO, and you may need to adjust some things in the MuscleGroupsViewModel, but don't forget to ensure that your code works and makes logical sense. Do NOT edit the UI. This means DO NOT TOUCH any files in com.example.lifttracker.ui.screens. Try to keep your coding style similar to what is already present, and try not to do anything outlandish, but again, make sure that your code not only WORKS, but also would make logical sense to a developer.

**Output:**

Implemented the reactive muscle-group detail calculations without touching ui/screens.

Key changes:

- Added aggregate Room projection: [MuscleGroupDetailData.kt](Workspace/app/src/main/java/github/tom2433/lifttracker/data/structures/MuscleGroupDetailData.kt)

- Added the multi-table aggregate query in [MuscleGroupDao.kt](Workspace/app/src/main/java/github/tom2433/lifttracker/data/musclegroup/MuscleGroupDao.kt)

- Exposed it through the repository.

- Changed muscleGroupList to List<MuscleGroupDetail>.

- Added rolling-week averages, rep handling, and relative-date formatting in [MuscleGroupsViewModel.kt](Workspace/app/src/main/java/github/tom2433/lifttracker/ui/viewModels/MuscleGroupsViewModel.kt).

- Room observes all six referenced tables, so the list recalculates when database data changes.

- Weekly averages begin with the muscle group’s earliest recorded session.

- Months follow the requested four-week/28-day definition.

Verification passed:
:app:compileDebugKotlin
:app:testDebugUnitTest
git diff --check

All newly added comments have the requested - Codex suffix.

Edited 4 files+241-36

- data/MuscleGroupDao.ktdata/MuscleGroupDao.kt+42-2
- data/MuscleGroupRepository.ktdata/MuscleGroupRepository.kt+5-2
- data/OfflineMuscleGroupRepository.ktdata/OfflineMuscleGroupRepository.kt+6-2
- ui/viewModels/MuscleGroupsViewModel.ktui/viewModels/MuscleGroupsViewModel.kt+188-30

#### Follow-up prompt

**The purpose of this prompt was to include the muscle group id in each MuscleGroupDetail object in the muscleGroupList:**

looks good - now just modify it slightly so that each MuscleGroupDetailObject also contains an id attribute of type Int which stores the muscle_groups.id for the muscle group that the object represents.

**Output:**

Added id: Int to MuscleGroupDetail and its Room projection, populated from muscle_groups.id.

No UI screen files were changed. :app:compileDebugKotlin passes successfully.

Edited 3 files+4-0

data/MuscleGroupDao.ktdata/MuscleGroupDao.kt+1-0
data/MuscleGroupDetailData.ktdata/MuscleGroupDetailData.kt+1-0
ui/viewModels/MuscleGroupsViewModel.ktui/viewModels/MuscleGroupsViewModel.kt+2-0

### F6_4.2:

#### Calculate stats for each lift

Version: 5.5 High Reasoning

**The purpose of the prompt below was to calculate the lift statistics and store them in maps (label points to the value) to display to the user.**

For this operation, you are to populate the following values of the LiftScreenUiState inside the init {} block of the LiftScreenViewModel:

- lastDateTrained
- pastMonthStatMap
- pastYearStatMap
- lifetimeStatMap

You must populate these values inside of the init {} block of the LiftScreenViewModel, although you may create helper functions inside LiftScreenViewModel if needed for organization, and you may need to write functions in LiftRepository and queries in LiftDao. You must also consider the functions located in github.tom2433.lifttracker.data.utils to help you.

Below, I will specify the exact format you must use in populating this data.

lastDateTrained will hold a string informing the user of the last day that this lift was trained. To figure this out, you will need to be familiar with the structure of the database and look at the lift_sets with the appropriate lift_id, and find the one with the lift_day that has the most recent date. You must use this date to determine if lastDateTrained should be Today, Yesterday, 2 days ago, 3 days ago, etc. You must use the function formatLastDateTrained() from DateCalculator to determine the value of this string.

pastMonthStatMap, pastYearStatMap, and lifetimeStatMap will all contain the same format of data, but they will be for different periods of time. pastMonthStatMap will contain data applying to the last 4 weeks, with today being the last day (7th day) of the 4th week. pastYearStatMap will contain data applying to the last 365 days, with today being the last day (365th day) of the year. Each of these statMaps will have the following keys exactly:

- "Total # of sets performed"
- "Avg. # of sets per session"
- "% of overall set volume"
- "% of set volume for {muscleGroup}" ({muscleGroup} should be replaced with the muscle group that this lift belongs to)
- "Avg. weight"
- "Avg. # of reps per set" \~or\~ "Avg. time per set" if the lift has a metric_type of 2

The "Total # of sets performed" key will have a value in the format of "{total number of sets} sets" with {total number of sets} replaced with the total number of lift_sets that the user recorded for this lift during the appropriate time period. If the user has not recorded any sets for this lift within the appropriate time period, the value will just be "0 sets".

The "Avg. # of sets per session" key will have a value in the format of "{number of sets} sets/session" with {number of sets} replaced with the average number of sets that the user has recorded per session completed during the appropriate time period rounded to exactly two decimal places. This average will only take into account the sessions in which the user has actually trained this lift. If the user has not recorded any sets for this lift within the appropriate time period, the value will just be "0.00 sets/session".

The "% of overall set volume" key will have a value in the format of "{percentage} %" with {percentage} replaced with the result of the following equation rounded to exactly two decimal places: ((number of lift_sets completed for this lift during the appropriate time period) / (number of lift_sets completed for all lifts only belonging to muscle groups owned by the currently active profile during the appropriate time period)) * 100. If the user has not recorded any sets for this lift during the appropriate time period, the value will just be "0.00 %".

The "% of set volume for {muscleGroup}" key where {muscleGroup} is replaced with the name of the muscle group that this lift belongs to will have a value in the format of "{percentage} %" with {percentage} replaced with the result of the following equation rounded to exactly two decimal places: ((number of lift_sets completed for this lift during the appropriate time period) / (number of lift_sets completed for all lifts belonging to the same muscle group as the lift being represented by LiftScreen)) * 100. If the user has not recorded any sets for this lift during the appropriate time period, the value will just be "0.00 %".

The "Avg. weight" key will have a value in the format of "{weight value} {units}" where {weight value} is replaced with the average set_metric value of all set_metrics with metric_position equal to 1 belonging to lift_sets that were both completed during the appropriate time period and also belong to the lift represented by LiftScreen, rounded to exactly two decimal places. {units} will be replaced with the name of the unit pointed to by the unit_id of the lift being represented by LiftScreen. If the user has not recorded any sets for this lift during the appropriate time period, the value will just be "0.00 {units}", again where {units} is replaced with the name of the unit pointed to by the unit_id of the lift being represented by LiftScreen.

The last key that will be added to each stat map will be one of two keys: "Avg. # of reps per set" if the lift being represented by LiftScreen has a metric_type of 1, or "Avg. time per set" otherwise. Similarly, the value will also be one of two values: If the key is "Avg. # of reps per set", the value will be "{number of reps} reps" where {number of reps} is replaced with the average value of every set_metric with metric_position equal to 2 belonging to lift_sets that were both completed during the appropriate time period and also belong to the lift represented by LiftScreen, rounded to exactly two decimal places. If the user has not recorded any sets for this lift during the appropriate time period, the value will just be "0.00 reps" for this scenario. If the key is "Avg. time per set", the value will be "{time}" where {time} is replaced with the average value of every set_metric with metric_position equal to 2 belonging to lift_sets that were both completed during the appropriate time period and also belong to the lift being represented by LiftScreen. {time} should be of the format "HH:MM:SS". Keep in mind that the set_metric values being stored in the database where the set_metric's metric_position is 2 and the set_metric's set_id points to a lift_set which has a lift_id that points to a lift with a metric_type of 2 are Doubles, and the format in which they are saved in the database is as follows: A set_metric value of 1.0 in this scenario represents one minute or "00:01:00", 1.5 represents one minute and 30 seconds or "00:01:30", 1.01 would be "00:01:01" (round where applicable), 1.15 would be "00:01:09", and so on and so forth. You will need to make the appropriate conversions in order to achieve this when converting the value to a string.

For all of the code that you write, you must write comments in the code so that it is clear what each line is doing (the more detail, the better), and be sure to follow your comments with " - Codex" to indicate that the comment (and the code it applies to) was written by you. Try to use existing functions, but write your own where applicable. Try to preserve the existing coding style, but try to make everything efficient and logical so that it would make sense to a developer reading it. Make your code modular so that if a later feature were to be added to create another stat map with a custom timeframe, it would be easy to implement. When you are finished writing the necessary code to achieve this, make sure that it works as intended. Ask questions if you need further clarification.

**Output:**

Implemented the LiftScreen statistics population in init.
Key changes:
- Added reactive Room aggregation in [LiftDao.kt](Workspace/app/src/main/java/github/tom2433/lifttracker/data/lift/LiftDao.kt).
- Added reusable projection model [LiftStatisticsData.kt](Workspace/app/src/main/java/github/tom2433/lifttracker/data/structures/LiftStatisticsData.kt).
- Wired repository access.
- Populated all four UI-state values in [LiftScreenViewModel.kt](Workspace/app/src/main/java/github/tom2433/lifttracker/ui/viewModels/LiftScreenViewModel.kt).
- Added exact decimal, percentage, session-average, and HH:MM:SS formatting.
- Used inclusive 28-day and 365-day windows.
- Added detailed - Codex comments.
- Verification: gradlew.bat testDebugUnitTest passed, including Room query compilation. Existing unrelated LiftSet.kt and SetMetric.kt changes were untouched.

Edited LiftScreenViewModel.kt+153-10

### Table name change

Version: 5.5 High Reasoning

**The purpose of this prompt was to change the name of the units table to lift_units to avoid confusion with Kotlin's ```Unit``` type.**

I've changed the name of the units table to lift_units, and the name of its data class from Unit to LiftUnit. Look through the entire project and use your best judgement to determine where to change unit to liftUnit or Unit to LiftUnit. Also consider the queries that call upon this table, and search through comments. Keep in mind that kotlin has a type called Unit, so wherever an Kotlin Unit is used, ignore it, but wherever you can find the old com.example.lifttracker.Unit, change it to LiftUnit. Refactor everything to accommodate this table and data class name change. Ask if you need clarification on anything.

**Output:**

Done. I refactored the old Unit data-layer naming to LiftUnit naming and updated Room to use lift_units.
Changed:

- UnitDao -> LiftUnitDao
- UnitRepository -> LiftUnitRepository
- OfflineUnitRepository -> OfflineLiftUnitRepository
- DI/view-model references from unitRepository to liftUnitRepository
- Room queries from units to lift_units
- LiftDao statistics join to lift_units
- comments/docs in [README.md](README.md) and data files
- added a Room 1 -> 2 migration in [LiftTrackerDatabase.kt](Workspace/app/src/main/java/github/tom2433/lifttracker/data/LiftTrackerDatabase.kt) to rename existing units tables to lift_units
- I intentionally left Kotlin’s built-in Unit usages alone, including callback return types and LaunchedEffect(Unit).

Verification: .\gradlew.bat test passes. Only existing warning is Room’s profile_id foreign-key-index warning, unrelated to this refactor.

Edited 15 files+268-256

- README.md+15-15
- data/AppContainer.ktdata/AppContainer.kt+8-8
- data/Lift.ktdata/Lift.kt+4-4
- data/LiftDao.ktdata/LiftDao.kt+3-3
- data/LiftTrackerDatabase.ktdata/LiftTrackerDatabase.kt+37-26
- data/LiftUnit.ktdata/LiftUnit.kt+11-11
- data/LiftUnitDao.ktdata/LiftUnitDao.kt+17-17
- data/LiftUnitRepository.ktdata/LiftUnitRepository.kt+8-8
- data/OfflineLiftUnitRepository.ktdata/OfflineLiftUnitRepository.kt+14-13
- ui/AppViewModelProvider.ktui/AppViewModelProvider.kt+3-3
- ui/screens/LiftScreen.ktui/screens/LiftScreen.kt+6-6
- ui/screens/LiftsSection.ktui/screens/LiftsSection.kt+17-17
- ui/utils/Dialogs.ktui/utils/Dialogs.kt+25-25
- ui/viewModels/LiftScreenViewModel.ktui/viewModels/LiftScreenViewModel.kt+44-44
- ui/viewModels/LiftsViewModel.ktui/viewModels/LiftsViewModel.kt+56-56

### F8_6.0

#### Table name change from ```lift_days``` to ```sessions```

Version: 5.5 Extra High Effort

**The purpose of this prompt was to not only change the name of this table and create a migration, but also to refactor all parts of the code that relied on this old table name. This also includes the UI.**

You are to change all ocurrences of "day" when referencing a lift day to change to "session". The automatic day label creation should follow the same behavior, except it should use "Session 1", "Session 2", "Session 3", etc. The LiftDay data class should change name to Session, and its table name should change to sessions. All old references to the "lift_days" table should change to "sessions", including any foreign keys in the database and any variable names/values in the code. Ensure that this change is accommodated throughout all of the project code (including documentation and UI), and ensure that the code works. When migrating the database, change all of the old day_label values (now session_label) to follow the new "Session n" pattern. There should be no evidence that this table used to be named "lift_days" anywhere in the code. This includes the other columns in lift_sessions like day_number which will become session_number, and other columns in all other tables, like lift_day_id in lift_sets which will become session_id, day_set_number will become session_set_number, and muscle_group_day_set_number will become muscle_group_session_set_number. Also ensure that all queries to the backend are compatible as well. Look over all of the code in the entire project when you are finished to ensure that every single line of code that will be affected by this change is modified to accommodate this change.

**Output**:

Implemented the full “lift day” -> “session” rename across source, UI text, queries, repositories, and README.

Key pieces:
- Replaced LiftDay with Session under data/session.
- Changed Room schema/table/columns to sessions, session_number, session_label, session_id, session_set_number, and muscle_group_session_set_number.
- Added database migration 7 -> 8 in LiftTrackerDatabase.kt to rebuild sessions and lift_sets, including rewriting labels to Session n.
- Updated automatic label creation to Session 1, Session 2, etc.
- Swept backend queries and UI/domain wording; remaining “day” hits are calendar/date math only.
- Exact legacy identifier search found no matches outside generated build/.gradle artifacts.

Verification passed:
.\gradlew.bat :app:testDebugUnitTest
BUILD SUCCESSFUL with 26 tasks.

Edited 16 files+567-362

- Workspace/app/src/main/java/github/tom2433/lifttracker/data/LiftTrackerDatabase.kt+336-135
- Workspace/app/src/main/java/github/tom2433/lifttracker/ui/viewModels/RecordSessionViewModel.kt+15-15
- Workspace/app/src/main/java/github/tom2433/lifttracker/ui/screens/RecordSessionScreen.kt+31-30
- Workspace/app/src/main/res/values/strings.xml+2-2
- Workspace/app/src/main/java/github/tom2433/lifttracker/data/session/Session.kt+15-15
- Workspace/app/src/main/java/github/tom2433/lifttracker/data/liftset/LiftSet.kt+7-7
- Workspace/app/src/main/java/github/tom2433/lifttracker/data/session/SessionRepository.kt+26-26
- Workspace/app/src/main/java/github/tom2433/lifttracker/data/session/OfflineSessionRepository.kt+2-2
- Workspace/app/src/main/java/github/tom2433/lifttracker/data/session/SessionDao.kt+10-10
- Workspace/app/src/main/java/github/tom2433/lifttracker/data/setmetric/SetMetricDao.kt+5-5
- Workspace/app/src/main/java/github/tom2433/lifttracker/data/lift/LiftDao.kt+41-41
- Workspace/app/src/main/java/github/tom2433/lifttracker/data/musclegroup/MuscleGroupDao.kt+9-9
- Workspace/app/src/main/java/github/tom2433/lifttracker/ui/viewModels/DrawerViewModel.kt+2-2
- Workspace/app/src/main/java/github/tom2433/lifttracker/data/setmetric/SetMetric.kt+2-2
- README.md+37-34
- .codex_session_rename.py.codex_session_rename.py+27-27

</details>

<details>
<summary>Immediate Notes</summary>

### 07-06

- the descriptions in the lift entry dialog should be hidden behind an info button
    - the descriptions take too long to read, also previous units should be shown in a grid format
    - entry screens should be read quickly since the user will be adding and editing the lifts often.

- read the codex suggestions on how to use a key for lifts view model so it is able to be copied and recomposed.

- look at viewmodelstore and viewmodelstoreowner

### 07-07

- increase size of lift note
- eventually add a preferences table to store user preferences like setting a default unit.
- gradually add these changes to the settings screen
- eventually include a pie graph to show breakup of muscle groups.
    - user can filter for a specific day, the last week, a week interval, a specific time period chosen by a calendar
    - bar graph with each of the past weeks (rolling) and a bar graph of each of the past weeks (starting Mondays), and scroll through all of the previous weeks.
    - user should be able to customize this bar graph along the x axis with specific time frames, and then the y axis with muscle group data, averaged muscle group data, a specific lift, multiple specific lifts in groups.
        - should be able to create a function with all of these options just as parameters.
    - bar graph with editable x and y axis, pie graph with customizable categories, option to save the graph and store a name for it.
        - maybe eventually export to excel or even copy and put into your session message every time you finish a lift.
- will need to work on storing data as quickly as possible and is first priority. the working with data will come mostly after it. more personal testing will be needed with the app in order to more strongly and quickly continue development.

- also get data from Textlifttracker and convert it.

### 07-08

- modify the info dialogs for the add/edit lift to be more descriptive
- ask codex how to make everything less laggy
- try to make lift screen take up the entire screen
- bring back entry animation for muscle group cards

### 07-09

- edit the profile note color on the switch profile nav drawer dropdown element to improve readability issues due to contrast.

### 07-10

- maybe keep the dislog titles fixed in place and have the scrollable column only contain the body of the Dialog. maybe create a function for a dialog and content.

- maybe include some muscle group data on the lift screen as well that the user can expand/collapse. maybe this could also be implemented into the muscle group card.

- viewmodels are what store ui state. To have data persist over multiple screens, those screens need to share the same view model, or they write data to the database. which one is more efficient?

- room database should store result values into a data class object which is then parsed thru on the front end. most if not all of the calculation done on the backend, minimal on the frontend.

- shorten the content visibility animation on the lift screen (or simplify it)
- also change the muscle group cards so the raw data doesn't load in until after the user clicks it.
- a user may not want to see a crap ton of data thrown at their face when they open the app
    - change the muscle group screen and the lift screen. their data will eventually be represented by line graphs and pie charts.
    - raw data is displeasing to look at.
    - user wants to have a good idea of how their lifts are progressing but does not want to go thru the trouble of looking at numbers.

- raw data on the muscle group cards should not load in until after the user has clicked it. ^

### 07-11

days with the same day_label should display the day number in the note. when creating a lift, the user can click the day label and note to edit it, and when the name input pops up, some quick add buttons should also pop up. these should be able to be grouped in the analytics screen.

start also implementing the preferences table

### 07-13

Consider putting the analytics button toggle-able on the lift screen, so the user sees previous sessions OR the analytics

### 07-14

add a show all button to existing lift entry card to show all lifts

### 07-15

lift set notes don't wrap appropriately, they just take up the whole card.

lift set metric inputs go away when the viewmodel is recreated.

add a column to the lift sets table called muscle_group_day_set_number to indicate that muscle group's set number for the day.

add number of sets on each lift in progress card

### 07-16

display the active lift day's date on the session in progress screen.

### 07-17

ran into an issue where when the user deletes more than one lift in progress or lift sets in progress, the numbering gets messed up. need to implement a system where the delete icons are not visible while something is being deleted.

also need a unique index on the new muscle group day set number.

make all lift set numbers more clear, make each of them their own row and put the numbers as their own font size/weight, place in a visual container of some sort.

and put the number before the label

use a label(note) to categorize groups of lifts

just turn the note into a label at this point

% of overall set volume on lift screen literally does not make any sense

really also need a way to manage units

### 07-21

info description for migration makes it seem like the data is going to two places. remove "also"

split second paragraph of second info button of new switches

change day to session everywhere

make lift set in progress card's weight/rep note take up the same width as the value inputs

### 07-22

need on lift set in progress card for session in progress screen: average weight/reps for this lift given it's lift set number, muscle group set number, and session set number.

change the session set number label so it just says "session"

make set number info collapsable

just remove the lift set number from the ui, it's already in the lift name and if the user wants to change it they can

change the pencil icon on the lift set in progress to an edit note icon.

### 07-23

on lift screen, show most recent sets as bar graph. potentially put a pie chart of lift distribution on expanded muscle group card.

add an option to show sessions in list format vs. card format

### 07-26

should have a sort of indicator for each muscle group that can show the last day you've trained it. keep things minimal on the muscle groups screen visually. should still present more significant and impressive data when the card is opened.

allow search suggestions to include muscle groups in addition to lift names on the existing lift entry card on the session in progress screen.

put a "usual pattern" line graph of average distribution between weight values per set in the session in progress screen underneath a lift in progress. put time-frame tags on the line graph for past month and all time.

on the sessions screen, put also the date in relative terms like on the muscle groups screen

### 07-27

keep on muscle group card:

- while closed:
    - name
    - note
    - last date trained
- while opened:
    - all of the above
    - \# of lifts
    -decide on more

### 07-29

make the fill color of the in progress cards on session screen the border color, and make their fill transparent.

add a new option to the drop-down in sessions screen called "view by week" allowing the user to cycle thru the weeks they've trained via forward and backward icon buttons.

### 08/03

user shall view all set sections in all historical lift cards by pressing the "expand all" button at the top of the DisplayAllSetDataForSession.

put the edit note button on the right side of the weight and rep/time entry textfields. try to mirror this UI in the set entry dialogs.

add a "sort by" on the muscle groups screen.

definitely a "sort by" on the sessions screen too

### 08/04

filter options:
- by session name
- by session note
- has muscle group
- has lift
- has set weight w/note
- has set rep/time w/note

<ins>**Critical:**</ins>
when a session note is too long, the three dot menu disappears from the historical session card

### 08/06

volume line graph on the muscle groups and lift screen, intensity line graphs on the sessions screen.

### 08/09

make it so that lift cards display differently depending on how many lift cards need to be displayed (how many lift IDs exist for that muscle group) on the muscle groups screen. (fill max width, thinner with potentially alternating colors)

### 08/12

move number of sets for historical lift card to the right of the name

summaries should not refer to the selected session as "today"

move the lift summary to near the historical lift card it is describing. maybe put the lift summary above the lift card and trigger its open state via a long press or a button on the card? idk

add "last session only" tag to session analysis

add "Compare to:" label before tags, or "compare Today's Shoulders and arms to other Shoulders And Arms workouts:" or something like that

### 12/13

refresh time frame needs to be called when decreasing the multiplier; currently only updates when increasing (only for session summary time frame).

</details>

<details>
<summary>Notes for Improvement</summary>

1. session card should eventually fill up the entire screen covering the navigation bar if the user long taps it.
2. modify the session summary so that it doesn't say "for your last 2 sessions" if the user hasn't actually recorded 2 sessions. same applies to "last session"

session summary:

Show accuracy (lifts matched) on the indicator labels for the session summary line graph. Improve session summary info button content. add progress bars directly underneath the "Session Summary" title indicating the number of lifts accounted for and the number of sessions represented. change color of line on graph. filter chips should turn into a gear icon section which includes filter chips for all time, past # of weeks, past # of months, past # of years, last # of sessions; and include/exclude note keyword. The current text above the filter chips should say "Comparing this session to other Legs workouts." with the gear icon to the right of it. 

Scroll should eventually ensure that the item that is clicked is kept at the same location on the screen.

"contains note with text" filter should update the whole screen after delaying 3 seconds every time the text updates from the user pressing the keyboard.

create the settings table so the user can save their more complex preferences across multiple states.

when the user clicks the session analysis button, if there are no lifts currently selected, select the first one and show it's lift analysis. show the lift analysis whenever the session analysis button is clicked for the selected lift if there is one selected, and close the lift analysis section when the user clicks hide session analysis. show/hide lift analysis button will remain with its existing functionality.

Session screen overall looks good, only things to change are the info buttons' contents and the mechanism for adjusting the timeframe from which to fetch data (this mechanism should be used for the timeframe selector in the top left of the sessions screen).

mechanism should include:
- row with label saying "comparing this session to other [session label] workouts from [applied timeframe label]" and gear icon to the right 
- gear icon will rotate when pressed and expand the area below it
- this area will display filter chips in a flow row or scrollable row.
- then a counter beneath (- 1 +) that the user can press to increase (- 2 +), (- 3 +), and decrease (- 2 +) which will change the multiplier of the time measurement selected (only to be shown when the selected filter chip is not "all time" or "custom date range").
- then a "save" button at the bottom for both the summaries and the session cards.

move the filter chips that change a chart's data to the bottom of the chart. (!!)

the borders of the expanded session card and historical lift card are too bright and it's hard to see what's going on. it makes a little bit of sense but it should at least be less intense for the historical lift card section, and it should also have a background color to it like surface container low/high/highest or something. the contrast is too intense and unlike native android apps.

there are too many buttons too close to the top of the lift summary section. need a gear icon instead of the time filter chips, need to put graph filter chips below graphs.

also need to see how many lifts were matched for each point in session summary graph. Put extra detail in lift summary graph also - this set's value, the deviation from the average value.

replace the lift summary graph with horizontal bars beneath the actual lift sets themselves. should still be controlled by the filter chip, but use the same function as the horizontal bars. the historical bar should be much lighter. user should still have the option to display the graph.

</details>

## Acknowledgments

This project uses charts provided by Vico:

Vico<br>
Copyright 2026 Patryk Goworowski and Patrick Michalik<br>
Licensed under the Apache License, Version 2.0<br>
https://github.com/patrykandpatrick/vico
