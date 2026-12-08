# Changelog

All notable changes to this personal AppSleep fork are documented here.

## [1.5] - 2026-12-08

### Added

- Catppuccin flavor and accent theme options.
- Accent-tinted drawer selection, home ring, and history chart.

### Changed

- Replaced the search dialog with an inline search field on the Running apps and Add to whitelist screens.
- Search text is persisted and the field has a clear button.

### Fixed

- Home history line chart now follows the selected accent color.

## [1.4] - 2026-11-22

### Changed

- Removed the dashboard package label.
- Renamed the About GitHub link to `github repository`.
- Renamed the About fork creator link to `Forked by : arifnurrohim`.
- Bumped version to `1.4`.

## [1.3] - 2026-11-22

### Added

- About links to the GitHub repository and the fork creator website.
- Fork creator link: https://arifnurrohim.my.id

### Changed

- Backup and restore is now available only under **Settings → Backup & restore**.
- The dashboard backup shortcut was replaced with the app package label `app.arifnurrohim.appsleep`.

## [1.2] - 2026-11-21

### Added

- Whitelist backup to XML from **Settings → Backup & restore**.
- Whitelist restore from a saved XML file, applied on the next app launch.
- Backup entry on the home screen.
- Suggested backup filename format: `AppSleep_yyyy-MM-dd_at_HH-mm-ss.xml`.
- GitHub Actions build workflow.
- GitHub Actions release workflow with signed APK and SHA-256 checksum.
- Build helper scripts and release documentation.

### Changed

- Bumped version to `1.2`.
- Backup/restore restores the whitelist through the app's Preferences DataStore file safely.

### Fixed

- None in this release.

## [1.1-fork] - 2026-11-17

### Added

- Personal fork packaged as `app.arifnurrohim.appsleep`.
- Premium UI enabled for the personal build.

### Changed

- Removed ad and unused dock components.
- Simplified the navigation drawer to Home, Settings, FAQ, and About.
- Neutralized `DockService` registration and startup.

### Fixed

- Fixed the force-stop crash caused by the old hidden-API bypass path.
- Replaced the force-stop implementation with a direct Shizuku binder transaction.
