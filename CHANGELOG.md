# CHANGELOG

## [2.7.58] - 16.12.2026

**Fixes**

- Removed the external donation link. In-app support remains available through Google
  Play Billing, along with ratings and developer contact options.

## [2.7.57] - 13.11.2026

**Improvements**

- **Faster with long notes.** Typing in a big note is smooth again, with no lag between a key
  press and the letter on screen.
- **Quicker lists.** The note and task lists respond faster, even with many notes.

**Fixes**

- **Long notes are kept in full.** A very long note no longer loses its end when you edit it.
- **Your last words are saved.** What you just typed is kept even if you leave the note right
  away or turn the phone.
- **Text looks the way you wrote it.** Symbols like & and < no longer turn into odd codes.
- **Backups are more reliable.** Saving and restoring a backup no longer stops when you turn the
  phone.
- **Sync is more careful.** It no longer undoes changes you make while it runs, and turning it
  off really turns it off.
- **No more reminders for deleted or finished tasks.**
- **Smaller fixes.** Photos attach the right way up and no longer crash the app, Google Keep
  checklists import with their items, and long text fits on the page in PDF export.

## [2.7.56] - 05.10.2026

**New**

- **Meet Encly.** A new page in the menu, and a one-time introduction after this update, presents
  Encly, the encrypted, offline successor to My Notes. With Encly installed, one tap moves your
  notes (the trash included), tasks, tags and task lists to it; the page tells you what stays
  behind (attachments, images, reminders and pins). Nothing is deleted from My Notes, and clearing
  it after a successful move is a separate, confirmed step.
- **Undo and Redo.** While you edit, Undo and Redo sit on a slim bar right above the keyboard in
  both editors, next to a button that puts the keyboard away; with the keyboard closed they are in
  More. They step back through typing, deletions, pastes, formatting and blocks, and put the
  cursor back where it was. Ctrl+Z and Ctrl+Shift+Z or Ctrl+Y work on a hardware keyboard. The
  history belongs to the note you are editing and survives turning the screen.
- **Version history.** More → Version history lists earlier versions of a note with when and why
  each was kept: while you edit, and always before a sync, a conflict choice or a restore replaces
  the text. Open one to see it next to the current note with the changed words highlighted, and
  restore it in one tap; the text it replaces is kept too, so a restore can be undone. Up to 20
  versions per note stay on this device only and are not synced or backed up.
- **Arrange notes yourself.** Choose **Custom order** in View options (the button in the search
  bar), then press and hold a note and drag it where you want it, in the list or in the grid; the
  list scrolls when you hold a note near the top or bottom. Notes you can move show a small drag
  handle, and the first time you long-press a note in another order the app offers to turn the
  custom order on. Pinned notes stay in their own section above the others. The order stays on
  this device and is saved in local backups. With TalkBack, each note offers Move up and Move down.
- **Custom repeat for reminders.** Next to Daily, Weekly and Monthly, Custom… repeats a reminder
  every so many hours, days, weeks, months or years, shown as in "Every 3 hours" on the card, at
  the top of the note and in More. Repeats never drift: a monthly reminder on the 31st rings on
  the last day of shorter months and is back on the 31st afterwards.
- **Notes reopen where you left them.** A long note opens at the line you were reading, with the
  cursor where it was if you were editing, in both editors and after restarting the app. If the
  note changed meanwhile, the same place is found by the text around it.
- **Choose how notes open.** Settings → Interaction lets you open notes in reading mode, editing
  mode or automatically as before, where you left off or always at the beginning, and optionally
  double-tap the text in reading mode to start editing right there. New notes always open ready
  for typing.

**Improvements**

- **Search** puts the best match first: exact titles, then titles that start with or contain what
  you typed, then matching tags, and only then the text of notes. Case, accents and extra spaces
  no longer matter, so "cafe" finds "Café", and the matching part of each result is highlighted.
- **Simpler toolbars.** Sorting and the list or grid layout live together under one View options
  button in the search bar. The note toolbar keeps only Back, the save status and More, and an
  upcoming reminder shows as a chip at the top of the note that you tap to change it.
- **Tidier menu.** The menu puts Tags and Trash first, then Tasks, with a single way to support
  the developer, and closes when you open a screen from it.

**Fixes**

- **The editor keeps your place.** Opening or closing the keyboard, tapping Edit or switching
  reading mode no longer moves the text or sends the cursor to the start or end of the note, the
  keyboard opens reliably in the rich editor, and reading mode locks the title too.
- **Nothing is lost when you leave.** What you typed in the last moments is saved when you switch
  apps, turn the screen or open the file picker, and the note reopens at the same place.
- **Pictures in the rich editor** no longer make the note flicker, jump or flash white, and a
  picture picked while the screen was turned is still added where you inserted it.
- **The note list stays right.** No more empty list after a Google Drive sync, after choosing an
  empty tag or after moving the top note to the trash; cards no longer slide over one another when
  the list changes; and after creating, editing, pinning or restoring a note the list comes back
  at the top with the search bar and tags in view.
- **Syncing is lighter.** A sync writes only what another device actually changed, so a sync with
  nothing new no longer redraws the list, and a tag renamed, merged or deleted elsewhere keeps the
  right tag selected here.
- **Reminders are dependable.** A repeating reminder missed while the phone was off arrives once
  and continues on schedule, snoozing no longer cancels it, a change made on another device takes
  effect after the sync, and tapping a reminder opens the note in the editor it belongs to.
- **Smaller fixes.** Labels in the More and reminder sheets are no longer cut off with large
  text, buttons are named for what they do for screen readers, and a card swiped left to select
  it slides back into place.

## [2.6.55] - 25.09.2026

**Improvements**

- The app no longer interrupts you with a full-screen update prompt on start. Google Play keeps
  My Notes up to date on its own, following your Play Store settings.

**Fixes**

- A new rich note you open and leave without typing is discarded instead of showing up in the
  list and statistics as an empty note.

## [2.6.54] - 05.09.2026

**New**

- **Google Drive sync:** Keep notes, tasks, tags, settings, and attachments in sync across your
  devices, while the app keeps working fully offline. Sync is optional and off until you sign in.
  The first sync explains exactly what will be uploaded and waits for your confirmation.
- **Your data:** The backup screen gained an Account tab — sign in, see sync status and when the
  last sync ran, sync on demand, and turn on background sync. Backup, export, and import stay in
  their own tabs and work without an account.
- **Choosing between two versions:** When the same note was edited on two devices, the app now
  shows both versions side by side with their times, marks the newer one, and highlights exactly
  where they differ, so you pick a version instead of guessing which side is yours.

**Improvements**

- Attachments are uploaded once and verified by content, so the same image shared between notes
  never travels twice and a damaged upload is detected rather than trusted.
- Background sync runs only on unmetered networks and not on a low battery, and it skips
  publishing entirely when nothing has changed.
- The Account tab now says plainly when sync cannot be offered on a device that has no Google
  Play services, instead of showing controls that lead nowhere.
- Translations updated across all supported languages for sync and the account screen.

**Fixes**

- Restoring a backup no longer loses a note when the backup mixes restored and renumbered
  entries, and a note's attachments now follow it into the restored note.
- Leaving the screen during a sync, or a sync interrupted partway, no longer loses the time of
  the last successful sync or the edits that were being uploaded.
- Fixed a blank strip drawn above the toolbar on the Tasks and Help screens, which looked like a
  second, empty app bar.
- Fixed Google sign-in on Android 8.0 and 8.1.

## [2.6.46] - 18.05.2026

**New**

- **Notification sound:** Changed default notification sound; choose a custom melody in
  Settings → Media.
- **Notification volume:** Adjust notification volume directly from the app in Settings → Media.
- **Reminder repeat:** When setting a reminder, toggle "Repeat notification" to receive the
  alert again every 5, 10, 15, 30, or 60 minutes until the reminder is cleared. Works for
  both note and task reminders.

**Improvements**

- **Help:** Updated the in-app guide — added dedicated sections for Tasks and Reminders with
  step-by-step descriptions of all key features.

## [2.5.45] - 10.05.2026

**New**

- **Reminders:** You can now set a date and time reminder on any note. Tap the bell icon in the
  note editor toolbar or open the note options menu to set, edit, or delete a reminder. When the
  time comes, you'll receive a notification — tap it to open the note directly. Reminders support
  repeat intervals (daily, weekly, monthly) and a snooze option (10 minutes, 1 hour, or tomorrow
  morning). Reminders are restored automatically after a device reboot.
- **Tasks:** A new dedicated screen for managing tasks and to-dos. Create tasks with titles and
  optional descriptions, organize them into color-coded categories, reorder by dragging, and mark
  them as complete. Completed tasks are grouped separately and can be cleared in bulk.
- **Task reminders:** Set a date and time reminder on any active task — a notification arrives at
  the chosen time and tapping it opens the task list directly. Only future times are selectable.
  Reminders are restored automatically after a device reboot.

**Fixes**

- Fixed memory leaks that could occur during note editing and when navigating between screens.

**Improvements**

- **Pin notes:** You can now pin any note to keep it at the top of the list. Tap the note options
  menu and select "Pin note" — pinned notes always appear first, regardless of the current sort
  order. A small pin icon is displayed on pinned note cards. Tap "Unpin note" to remove the pin.
- Delete confirmation dialogs for tasks and categories now display a clear visual style
  with an error-tinted icon and the item name.

## [2.4.44] - 28.01.2026

- Fixed several issues reported in the previous version


## [2.4.43] - 22.12.2025

- Fixed several issues reported in the previous version
- Introduced a dedicated dialog for copying notes in the advanced editor
- **Advanced editor:** Added a new Spacer block for better layout control
- You can now apply a tag to multiple notes at once


## [2.4.42] - 09.12.2025

**New**

- Added a new Silver accent theme for improved visual customization.
- Introduced the Tag Overview dialog — long-press on “All Notes” to quickly browse and select tags.
- Implemented seamless switching between the Simple Editor and Extended Editor directly from the
  note editing screen.
- Enhanced user experience when copying notes — improved animations and clearer visual feedback.

**Improvements**

- Conducted extensive code and UI review to improve overall application stability and
  maintainability.
- Refined the interface and visual design across multiple screens: polished spacing, colors,
  animations, and component behavior.
- Improved interaction logic in the notes list, including selection modes, swipe actions, and tag
  operations.

**Fixes**

- Resolved a large number of bugs affecting note rendering, list updates, tag behavior, and
  selection mode.
- Fixed issues related to trash restore actions, animations, and state synchronization.
- Fixed incorrect ordering of tags in MoreNotes Dialog (now uses unified TagsSorter logic).
- Improved overall performance and stability to ensure a smoother and more reliable user experience.

## [2.4.41] - 01.12.2025

- **Advanced editor:** added full support for inserting images into notes.
- **Advanced editor:** added the ability to attach files to notes (up to 20 MB).
- Added adjustable UI text scale (independent from system font).
- Added new screen displaying the list of application dependencies.
- Added automatic optimization of uploaded images.
- Added adaptive app icon, including a monochrome variant for Material You themed icons.
- Incorrect processing of backups has been fixed and compatibility with previous versions has been
  improved.
- Code review and optimization performed, obsolete and unnecessary functionality removed, known bugs
  fixed

## [2.3.40] - 13.10.2025

- Optimized code and improved app stability
- Added translation support for the advanced editor

## [2.3.38] - [2.3.39] - 02.10.2025

- Added an Extended Notes Editor with formatting options: headings, lists, quotes, and other tools
  for creating structured and visually rich notes. The extended editor can be enabled in Settings →
  Interaction
- Improved interface on the settings page and other design elements
- Fixed a bug displaying snackbar on the home screen
- Fixed a bug when restoring backup copies: long wait for the progress dialog
- Update help section

## [2.2.37] - 28.09.2025

- The “Backups” section has been moved to “Your data.” The ability to store backups on Google Drive
  and in device memory has also been added.
- The contrast of the design has been improved and some interface elements have been updated for
  more convenient operation.
- All network access requests have been removed; the app works completely offline. The only Internet
  permission required is for updates and in-app purchases.
- Removed Google sign-in and Google Drive sync.

## [2.2.36] - 23.09.2025

- Added search debounce — search now triggers shortly after user stops typing.
- Optimized code and improved app stability
- Restored display of the new version in the MainDrawer

## [2.2.35] - 21.09.2025

- Added import of notes, trashed notes, and tags from other apps (e.g., Google Keep)
- Improved backup and data export — easier to save and restore notes
- Updated tag management: sorting added and drag-and-drop support for custom arrangement
- Fixed MainDrawer display issues
- General UI enhancements and bug fixes
- Updated links to website and privacy policy
- Fixed keyboard overlapping text issue
- Fixed automatic text scrolling on devices

## [2.2.34] - 05.09.2025

- Interface updates on some screens
- Fixed obtaining a backup copy from the cloud
- Fixed vibration feedback when opening dialogs

## [2.2.33] - 04.09.2025

- Added auto-save when editing notes
- Added the ability to save selected text via the context menu
- Added the ability to export notes for viewing or quick sharing with others.
- Now you can easily share your notes or save them locally! TXT, PDF, and HTML formats are
  available, as well as the option to send them via Google Drive or other applications.
- Fixed main thread operations that could cause the app to freeze or crash.
- Fixed data retrieval when sharing content from other apps.
- Fixed saving notes when there are many changes in processing
- Minimum Android support has been increased: the app now works on Android 8.0 (API 26) and above.

## [2.1.32] - 30.08.2025

- Added support for quick actions Create note, Search
- Added Help section with detailed information about the app’s features
- Fixed an issue with BackupAgent
- Optimized app performance and improved stability
- Added a navigation drawer for easier interface interaction

## [2.1.30 - 2.1.31] - 28.08.2025

- Added support for Android 16
- Added screen protection feature
- Added developer support
- Code refactoring and preparation for upcoming large-scale features
- Increased maximum number of tags to 25
- Fixed a bug when adding tags
- Improved user experience when interacting with the interface
- Optimized performance and overall stability
- Removed support for creating home screen shortcuts
