# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Calendar Versioning](https://calver.org/) of
the following form: YYYY.0M.0D.

## 2026.11.08

### Added

- Designed a MusicPlaylist component
- Designed a NowPlayingPlaylist component
- Designed a RotationPlaylist component

## 2026.12.09

### Added

- Designed a proof of concept for MusicPlaylist component

## 2026.12.09

### Added

- Designed kernel and enhanced interfaces for MusicPlaylist component

### Updated

- Changed design to include MusicPlaylistDemo and MusicPlaylistKernel

## 2026.12.09

### Added

- Designed abstract class `MusicPlaylistSecondary` for `MusicPlaylist` component
- Implemented all secondary methods using only kernel methods to work with any kernel implementation
- Added `equals`, `hashCode`, and `toString` so playlists can be compared and printed

### Updated

- Added assertions to check method preconditions, following design by contract

## 2026.12.09

### Added

- Designed kernel implementation `MusicPlaylist1L` for `MusicPlaylist` component
- Added a convention and correspondence for an `ArrayList` representation

### Updated

- Implemented the nested `Song` interface as a private record, so songs are immutable

## 2026.12.09

### Added

- Designed tests for `MusicPlaylist` component
- Designed two use cases: `PartyQueue` and `SongChart`

### Updated

- Rewrote the README

## 2026.12.09 - Part 6

### Added

- Designed test suite for `MusicPlaylist` component
- Designed two use cases: `PartyQueue` and `SongChart`

[unreleased]: https://github.com/jrg94/portfolio-project/compare/v2026.07.06...HEAD
[2026.07.06]: https://github.com/jrg94/portfolio-project/compare/v2026.01.07...v2026.07.06
[2026.01.07]: https://github.com/jrg94/portfolio-project/compare/v2025.08.21...v2026.01.07
[2025.08.21]: https://github.com/jrg94/portfolio-project/compare/v2024.12.30...v2025.08.21
[2024.12.30]: https://github.com/jrg94/portfolio-project/compare/v2024.08.07...v2024.12.30
[2024.08.07]: https://github.com/jrg94/portfolio-project/compare/v2024.01.07...v2024.08.07
[2024.01.07]: https://github.com/jrg94/portfolio-project/releases/tag/v2024.01.07
