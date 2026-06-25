# Geometry Dash (JavaFX)

A small auto-runner inspired by Geometry Dash, built with Java + JavaFX for
CST 210 (Object-Oriented Programming Java).

## How to play

- **Space**, **Up arrow**, or a **mouse click** — jump
- **R** — restart after dying
- Survive as long as possible: jump over spikes, jump onto blocks (landing on
  top is safe, hitting their side or underside kills you), the ground itself
  is always safe to stand on.

## Project structure

```
src/geometrydash/
  Main.java                Application entry point, window + input wiring
  core/
    GameLoop.java           Template-method game loop (delta time, calls update/render)
    GameEngine.java          Wires camera + level + player + collisions together
  entity/
    Entity.java              Abstract base: position, size, hitbox, render()
    Player.java               Gravity, jumping, rotation, render
    Obstacle.java             Abstract base for anything the player can collide with
    Spike.java, Block.java, Ground.java   Concrete obstacles, each with its own onCollision()
  level/
    Camera.java              Auto-scroll offset + scroll speed
    Level.java               Ground + obstacle layout for one run
  physics/
    CollisionDetector.java   AABB intersection / overlap / landing-vs-side math
  state/
    GameState.java           PLAYING / DEAD
```

### How the 5 core mechanics map to the code

- **Game loop / delta time** — [`GameLoop`](src/geometrydash/core/GameLoop.java)
  extends JavaFX's `AnimationTimer`, converts the raw frame timestamp into a
  delta time in seconds (clamped to avoid a big jump after a lag spike), then
  calls `update(dt)` followed by `render()` every frame.
- **Player physics** — [`Player`](src/geometrydash/entity/Player.java)
  applies gravity to a vertical velocity each frame, integrates position,
  sets an upward velocity on `jump()`, and spins continuously while airborne,
  snapping to the nearest 90° on landing.
- **Collision detection** — [`CollisionDetector`](src/geometrydash/physics/CollisionDetector.java)
  does the AABB math; each [`Obstacle`](src/geometrydash/entity/Obstacle.java)
  subclass (`Spike`, `Block`, `Ground`) decides polymorphically what a hit
  means via `onCollision(...)`.
- **Camera / scrolling** — [`Camera`](src/geometrydash/level/Camera.java)
  accumulates an x offset over time at a configurable speed; every entity's
  `render()` subtracts that offset to get its screen position.
- **Death & restart** — `GameEngine.update()` switches to `GameState.DEAD`
  when the player dies (spike/side hit, or falling off-screen); `restart()`
  resets the camera, regenerates the level, and respawns the player.

The obstacle layout in `Level.build()` is a placeholder pattern just to
exercise spikes/blocks/ground fairly — replace it with your own designed
level for the game-design part of the assignment.

## Running it

This machine has JDK 26 and a JavaFX 26 SDK already downloaded, but no
Maven/Gradle, so the easiest path is the included script.

### Option A: PowerShell script

```powershell
.\run.ps1
```

It compiles everything in `src/` into `out/` and launches `Main`, pointing at
the JavaFX SDK in `Downloads\openjfx-26.0.1_windows-x64_bin-sdk`. If you move
the SDK elsewhere, set `$env:JAVAFX_HOME` to its folder first.

### Option B: Eclipse

1. `File -> New -> Java Project`, uncheck "use default location" if you want
   it pointed at this folder, and set the source folder to `src`.
2. Add the JavaFX SDK as a library: right-click the project -> `Build Path ->
   Configure Build Path -> Libraries -> Add External JARs`, and add every
   `.jar` from the JavaFX SDK's `lib` folder.
3. Add VM arguments so the JavaFX runtime modules are available: in `Run ->
   Run Configurations -> Arguments -> VM arguments`:
   ```
   --module-path "<path to javafx-sdk>\lib" --add-modules javafx.controls
   ```
4. Run `Main.java`.

### Option C: IntelliJ IDEA

1. `File -> New -> Project from Existing Sources`, point at this folder,
   import as a plain Java project with `src` as the source root.
2. `File -> Project Structure -> Libraries -> +`, add the JavaFX SDK's `lib`
   folder as a library.
3. In the run configuration for `Main`, add the same VM options as above
   (`--module-path ... --add-modules javafx.controls`).
4. Run `Main`.
