# SE PR Projekttemplate

Bitte fügen Sie diese Datei, inklusive der beiliegenden `.gitlab-ci.yml` und den beiden Verzeichnissen `frontend` und `backend` zum Wurzelverzeichnis ihres Git-Repositories hinzu.
Im folgenden befindet sich ein Template für die Stundenliste; bitte verwenden Sie es so, dass im GitLab-Projekt ihre Stundenliste als Tabelle sichtbar ist.

Vergessen Sie nicht im Projekt ihren Namen und Matrikelnummer zu ersetzen.

## Stundenliste

**Name**: Moritz Sattlegger\
**Matrikelnummer**: 12223373


| Datum | Startzeit | Dauer | Story-ID | Tätigkeit |
|-------|-----------|-------|----------|-----------|
| 10/04/2024 | 14:39:01 | 02:05:39 | 10 | Add JavaDoc to undocumented classes
| 10/04/2024 | 13:07:03 | 00:31:59 | 19 | Add confirm delete dialog in horse list component
| 10/04/2024 | 00:07:00 | 00:38:20 | 11 | Import time tracking and insert in README.md |
| 09/04/2024 | 23:56:40 | 00:10:26 | 27 | Create more test data |
| 09/04/2024 | 21:42:54 | 02:13:45 | 24 | Remove redundant save of standings in backend |
| 03/04/2024 | 19:00:00 | 00:59:54 | 14 | Add validation when creating tournaments in backend and additional validation for horse and tournament in frontend |
| 03/04/2024 | 18:37:10 | 00:22:50 | 9 | Add trace logging to methods which are not logged yet |
| 03/04/2024 | 18:18:30 | 00:18:11 | 10 | Add missing descriptions to interfaces |
| 02/04/2024 | 16:30:00 | 03:00:09 | 12 | Write tests for all layers |
| 01/04/2024 | 16:09:29 | 01:05:52 | 12 | Write Rest layer test |
| 01/04/2024 | 13:16:01 | 01:08:29 | 8 | Only allow generation of standings iff standings are not empty |
| 01/04/2024 | 11:25:04 | 01:37:52 | 8 | Create Service layer for horse ranking |
| 31/03/2024 | 16:15:55 | 01:15:43 | 8 | Create SQL query for horse ranking |
| 31/03/2024 | 14:26:40 | 00:08:10 | 8 | Create horse ranking in service layer|
| 31/03/2024 | 12:22:28 | 00:37:32 | Refactoring | Extract participant from standing table, to reduce load of sql queries |
| 31/03/2024 | 12:22:28 | 02:02:56 | Refactoring | Remove redundant occurrences of entryNumberand roundReached in frontend, only calculate positions in backend |
| 31/03/2024 | 08:48:48 | 02:04:58 | 8 | Add GET mapping for first round tournament placements |
| 29/03/2024  | 11:50:42 | 07:22:07 | 7 | Refactor TournamentService to improve performanceand integrity |
| 28/03/2024  | 12:59:41 | 03:22:08 | 7 | Add PUT endpoint in backend for tournament |
| 28/03/2024  | 11:54:14 | 00:35:46 | 7 | Add validation checks in frontend |
| 27/03/2024  | 11:06:47 | 04:13:12 | 7 | Add consistence checks for tournament updating |
| 26/03/2024  | 09:44:49 | 00:59:26 | 7 | Add tournament standings page |
| 26/03/2024  | 11:20:23 | 02:20:39 | 7 | Add participants to tournament standings mapping |
| 25/03/2024  | 10:52:02 | 02:13:25 | 7 | Add GET mapping to tournament endpoint |
| 22/03/2024  | 15:38:26 | 00:58:40 | 6 | Save tournament participants separately |
| 22/03/2024  | 09:48:42 | 02:22:58 | 6 | Add POST mapping to tournament endpoint |
| 15/03/2024  | 10:58:56 | 03:17:42 | 5 | Add proper date filtering for tournaments |
| 13/03/2024 | 17:55:27  | 02:22:09 | 5 | Add list and search functionality to tournaments |
| 13/03/2024 | 13:27:17  | 01:16:30 | 5 | Creating component and Bug with npm imports |
| 13/03/2024 | 12:25:17  | 00:24:30 | 6 | Creating SQL tournament table |
| 13/03/2024 | 11:10:29 | 01:03:32 | 3 | Add horse deletion functionality |
| 13/03/2024 | 09:27:02 | 01:18:21 | 14 | Add validation for not existing breed |
| 13/03/2024 | 08:44:33 | 00:42:18 | Research | Understanding Angular, reading Docs |
| 12/03/2024 | 15:03:41 | 00:25:43 | 4 | Add detail horse view |
| 12/03/2024 | 12:59:50 | 01:45:14 | 2 | Add horse edit feature |
| 12/03/2024 | 11:28:06 | 01:01:28 | 1 | Make breed optional |
| 12/03/2024 | 10:03:21 | 00:35:03 | 9 | Add rolling policy |
| 12/03/2024 | 09:14:11 | 00:48:51 | Bug | Fix problem with horses having breed ids of test data |
| 06/03/2024 | 19:26:02 | 00:18:35 | 14 | Add validation in service layer when creating horse |
| 06/03/2024 | 16:59:29 | 01:00:31 | 14 | Add validation in service layer when creating horse |
| 06/03/2024 | 16:59:29 | 02:20:27 | Bug | Debugging error where with -parameters compiler argument is missing |
| 06/03/2024 | 08:52:51 | 02:49:25 | 1 | Add post mapping to horse endpoint, add save method to horse service and horse dao |
| 05/03/2024 | 10:31:44 | 03:46:47 | 1 | Understanding front- and backend Interaction for creating horses |

**Gesamtsumme der Zeit**: 70,5h 
