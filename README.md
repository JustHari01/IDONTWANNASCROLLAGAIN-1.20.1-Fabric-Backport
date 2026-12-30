# IDONTWANNASCROLLAGAIN (UNOFFICIAL)

Fabric 1.20.1 client backport of [TheVoidBlock's mod](https://modrinth.com/mod/idontwannascrollagain). See NOTICE for source revision and LICENSE.txt for GPL v3 or later.

Install with Java 17 and Fabric Loader 0.16.14 or newer on the client. Fabric API is not required. Press Refresh on the multiplayer list to preserve your scroll position.

When a saved server moves, the port uses a unique name and address pair to keep that row in view with the same fractional offset. Matching is local to the refresh. Duplicate or missing entries fall back to scroll distance. The top stays at the top, the bottom follows a growing list and short lists clamp the offset. Matching assumes vanilla 36-pixel rows.

Build with Gradle 8.14.3 using gradle clean build. Run gradle -b check.gradle runClient in an isolated checkout for headless widget and anchor tests. Require the PASS marker and clean build again before distributing. Interactive multiplayer screens and custom list mods remain untested.

AI tools assisted with porting, testing, icon preparation and documentation.
