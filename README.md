# Solo Adventure Maze

A text-based, single-player dungeon crawler written in Java. The hero explores a
maze of CSV-defined rooms, fights monsters, collects weapons and healing potions,
and escapes through a locked master door using a key dropped by the Troll.

![Java](https://img.shields.io/badge/Java-21-007396?logo=openjdk&logoColor=white)
![Build](https://img.shields.io/badge/build-javac%20passing-brightgreen)
![Paradigm](https://img.shields.io/badge/paradigm-OOP-blue)

> Final team project for *Computer Language* (ITM413), Seoul National University of
> Science and Technology (SeoulTech). Built to demonstrate core object-oriented
> programming: encapsulation, inheritance, interfaces, multidimensional arrays,
> file I/O, and exception handling.

## Class Diagram

```mermaid
classDiagram
    class Main {
        +main(String[]) void
    }
    class Game {
        -Hero hero
        -Room currentRoom
        -int heroRow
        -int heroCol
        -SaveManager saveManager
        +start() void
        +start(String) void
        -tryMove(int, int) void
        -handleAttack(Monster) void
        -useRegularDoor(RegularDoor) void
        -useMasterDoor() void
    }
    class RoomLoader {
        +load(String, String) Room
        -parseCell(String, Room, int, int) GameObject
    }
    class SaveManager {
        -Path runFolder
        +SaveManager()
        +workingCopyOf(String) String
        +saveRoom(Room) void
        +getRunFolder() Path
    }
    class Room {
        -GameObject[][] grid
        -int rows
        -int cols
        -String fileName
        +render(Hero, int, int) void
        +getCell(int, int) GameObject
        +setCell(int, int, GameObject) void
        +inBounds(int, int) boolean
    }
    class Hero {
        -int maxHp
        -int hp
        -Weapon weapon
        -boolean hasKey
        +heal(int) void
        +takeDamage(int) void
        +setWeapon(Weapon) void
        +isArmed() boolean
        +hasKey() boolean
        +setHasKey(boolean) void
        +isAlive() boolean
        +statsLine() String
    }
    class Collectible {
        <<interface>>
        +collect(Hero) boolean
    }
    class GameObject {
        <<abstract>>
        -char symbol
        +getSymbol() char
    }
    class Weapon {
        <<abstract>>
        -String name
        -int damage
        +getName() String
        +getDamage() int
        +collect(Hero) boolean
    }
    class Stick
    class WeakSword
    class StrongSword
    class Potion {
        <<abstract>>
        -String name
        -int healAmount
        +getHealAmount() int
        +collect(Hero) boolean
    }
    class MinorFlask
    class BigFlask
    class Monster {
        <<abstract>>
        -String name
        -int hp
        -int attack
        +getHp() int
        +getAttack() int
        +takeDamage(int) void
        +isDead() boolean
        +dropsKey() boolean
    }
    class Goblin
    class Orc
    class Troll {
        +dropsKey() boolean
    }
    class Door {
        <<abstract>>
    }
    class RegularDoor {
        -String targetFile
        +getTargetFile() String
    }
    class MasterDoor
    class Key {
        +collect(Hero) boolean
    }

    Main ..> Game : creates
    Game *-- Hero
    Game *-- Room
    Game ..> RoomLoader
    Game ..> SaveManager
    Room *-- GameObject
    Hero o-- Weapon
    RoomLoader ..> Room
    SaveManager ..> Room

    GameObject <|-- Weapon
    GameObject <|-- Potion
    GameObject <|-- Monster
    GameObject <|-- Door
    GameObject <|-- Key
    Weapon <|-- Stick
    Weapon <|-- WeakSword
    Weapon <|-- StrongSword
    Potion <|-- MinorFlask
    Potion <|-- BigFlask
    Monster <|-- Goblin
    Monster <|-- Orc
    Monster <|-- Troll
    Door <|-- RegularDoor
    Door <|-- MasterDoor
    Collectible <|.. Weapon
    Collectible <|.. Potion
    Collectible <|.. Key
```

## Gameplay

- Explore rooms rendered as ASCII grids, one screen at a time.
- Pick up weapons — auto-equipped when unarmed; you are prompted to swap when already armed.
- Healing potions are consumed automatically, but are left in place if you are already at full HP.
- Fight **static** monsters: an attack deals your weapon's damage and, simultaneously, you take the monster's damage.
- Defeat the single **Troll** to obtain the key.
- Unlock the **master door** with the key to win.
- The hero starts at **25 HP**; reaching 0 HP ends the game.

### Example

```
AdventureGame
HP: 25/25 | Weapon: None | Key: No
+-----------+
|           |
| @ S G   d |
|           |
+—————+
Enter command (w/a/s/d to move, q to quit):
```

After picking up the Stick and stepping next to the Goblin, the prompt shows the
monster's current HP so you can decide whether to attack:

```
AdventureGame
HP: 25/25 | Weapon: Stick (1) | Key: No
+-----------+
|           |
|   @ G   d |
|           |
+-----------+
A Goblin is next to you (HP: 3).
Enter command (w/a/s/d to move, k to attack, q to quit):
```

## Controls

| Key | Action |
| --- | --- |
| `w` / `a` / `s` / `d` | Move up / left / down / right |
| `k` | Attack an adjacent monster |
| `q` | Quit |

Commands are case-insensitive. When you stand next to a monster, the prompt shows
its current HP and offers the attack action.

## Build & Run

Requires a JDK (developed and tested on **JDK 21**). Keep every `.java` file and the
room CSVs in the **same folder** — all paths are relative.

```bash
javac *.java
java Main             # start from start.csv
java Main room3.csv   # start from a specific room (useful for testing)
```

## Level Format (CSV)

Each room is a CSV file. The **first line** is `rows,cols`; every other cell holds
one token, and blank cells are empty floor.

| Token | Meaning | Notes |
| --- | --- | --- |
| *(blank)* | Empty floor | walkable |
| `@` | Hero start | optional — see start rules below |
| `S` | Weapon — Stick | damage 1 |
| `W` | Weapon — Weak Sword | damage 2 |
| `X` | Weapon — Strong Sword | damage 3 |
| `m` | Potion — Minor Flask | +6 HP |
| `B` | Potion — Big Flask | +12 HP |
| `G:HP` | Monster — Goblin | base HP 3, attack 1 |
| `O:HP` | Monster — Orc | base HP 8, attack 3 |
| `T:HP` | Monster — Troll | base HP 15, attack 4; drops the key |
| `d:file.csv` | Regular door | target room file name, read at runtime |
| `D` | Master door | needs the key; exiting through it wins |
| `*` | Key | not present at start; dropped by the Troll |

Rules and conventions:

- The starting file is always `start.csv`. **No other room file name or room count is hardcoded** — door cells carry the target file name, which the program follows at runtime, so the game discovers rooms dynamically and runs unmodified on unfamiliar CSV sets.
- **Hero start position:** the `@` cell if present; otherwise `(1,1)`; if that cell is occupied, a random empty cell.
- Regular doors sit on a room's border and are bidirectional. On entering a room, the hero is placed on the door that leads back to the room just left.
- A monster is removed only when its HP reaches exactly 0.
- **Tokens must not contain spaces** (e.g., `G:3`, `d:room2.csv`).

## Project Structure

A flat layout — all sources and CSVs live in one directory so `javac *.java` and
relative paths work directly.

```
.
├── Main.java            # entry point
├── Game.java            # game loop: movement, combat, doors, pickups
├── Room.java            # one room: GameObject[][] grid + ASCII rendering
├── RoomLoader.java      # parses a CSV file into a Room
├── SaveManager.java     # creates working copies and saves room state
├── Hero.java            # player state (HP, weapon, key)
├── GameObject.java      # abstract root of every object on the grid
├── Collectible.java     # interface: collect(Hero) -> boolean
├── Weapon.java          # abstract base for weapons
│   ├── Stick.java
│   ├── WeakSword.java
│   └── StrongSword.java
├── Potion.java          # abstract base for potions
│   ├── MinorFlask.java
│   └── BigFlask.java
├── Monster.java         # abstract base for monsters
│   ├── Goblin.java
│   ├── Orc.java
│   └── Troll.java       # overrides dropsKey()
├── Door.java            # abstract base for doors
│   ├── RegularDoor.java
│   └── MasterDoor.java
├── Key.java
├── start.csv            # example rooms (start / room2 / room3 / room4)
├── class_diagram.svg    # UML class diagram
├── 디자인_근거.docx       # design rationale (answers the 4 questions below)
└── Personal_Reflection.docx
```

## Architecture & Design

- **Polymorphic grid.** `Room` stores the map as a `GameObject[][]` and draws every
  cell through a single path using only `getSymbol()`, without knowing the concrete
  type. A shared abstract base (`GameObject`) is what makes this possible — the main
  reason inheritance, rather than one class with a `type` field, was the right choice.
- **Inheritance for value-only families.** `Weapon`, `Potion`, and `Monster` are
  abstract bases whose concrete subclasses differ mainly by the values passed to the
  constructor (symbol, name, stats). The one subclass with genuinely different
  behavior is `Troll`, which overrides `dropsKey()`.
- **`Collectible` interface.** Implemented by `Weapon`, `Potion`, and `Key`.
  `Game.tryMove()` calls `collect(hero)` polymorphically without checking the concrete
  type, using the returned `boolean` to decide pickup vs. leave-in-place. It lives in
  an interface rather than in `GameObject` because monsters and doors are not
  collectible — "being collectible" cuts across the inheritance tree.
- **Hero tracked by position, not stored in the grid.** The hero is a player agent,
  not a `GameObject`, and must coexist with the item on its cell (for example, a
  potion left behind when the hero is already at full HP). Keeping the hero out of the
  grid keeps rendering and saving simple: the renderer just overlays `@` at the hero's
  coordinates, and the grid always holds the room's pure contents.
- **Encapsulation.** All fields are private; state changes go through methods. For
  example, `Hero.takeDamage()` enforces the HP floor instead of exposing a public
  setter, because the change rule belongs with the object that owns the data.
- **`SaveManager` preserves originals.** On start it creates a working copy
  (`play_<name>.csv`) of each room and reads/writes only the copy, so original CSVs
  are never modified. When the hero leaves through a regular door, the room's current
  state — items taken, monster HP, removed monsters, weapon swaps — is written back to
  the copy. Delete the `play_*.csv` files to start a fresh game.

### Design Rationale

- **Q1 — Which classes use inheritance, and why?** `GameObject → Weapon / Potion / Monster / Door / Key`. Each family is "shared data with value-only differences," which a polymorphic base expresses cleanly without per-type branching.
- **Q2 — Which interface, and where is it used polymorphically?** `Collectible`, implemented by `Weapon` / `Potion` / `Key`, invoked in `Game.tryMove()` without knowing the concrete type.
- **Q3 — Most important decision not in the spec?** Keeping the hero out of the grid and tracking only its position, so an item is not destroyed when the hero steps onto its cell.
- **Q4 — What we would change next time?** Represent value-only variants as data/configuration (keeping subclasses only where behavior differs, like `Troll`); split `Game` into movement / combat / pickup controllers with `Game` as a thin coordinator; and generalize the hero's single weapon plus boolean key into an inventory.

## OOP Concepts Demonstrated

Encapsulation · inheritance (abstract bases with concrete subclasses) · an interface
used polymorphically by client code · multidimensional arrays (`GameObject[][]`) ·
file I/O (`Scanner` for reading, `PrintWriter` for writing) · exception handling ·
one public class per file.

## Authors

- Son Jaemin
- Lee Minwoo

## Acknowledgments

Final team project, ITM, SeoulTech

## Optional: Unicode Display Mode

The game renders in plain ASCII by default, which already satisfies the UI
requirement. The specification also permits an optional Unicode look (e.g., hero ☺,
strong sword ⚔). You can switch the on-screen glyphs to Unicode **without touching
any game logic or save files**.

The trick is to keep two concerns separate:

- `getSymbol()` returns the **ASCII** character used for CSV saving/loading — leave it
  unchanged so `RoomLoader` and `SaveManager` keep working.
- A new, display-only `getGlyph()` returns what is actually drawn on screen.

**1. Add a display glyph to `GameObject`** (defaults to the ASCII symbol):

```java
public abstract class GameObject {
    private final char symbol;                  // ASCII, used for save/load
    protected GameObject(char symbol) { this.symbol = symbol; }
    public char getSymbol() { return symbol; }  // unchanged

    // Display-only. Defaults to the save symbol; override to use Unicode.
    public char getGlyph() { return symbol; }
}
```

**2. Override `getGlyph()` only on the classes you want to decorate:**

```java
// StrongSword
@Override public char getGlyph() { return '⚔'; }   // U+2694

// MinorFlask / BigFlask
@Override public char getGlyph() { return '♥'; }   // U+2665

// Goblin / Orc / Troll
@Override public char getGlyph() { return '☻'; }   // U+263B
```

**3. Draw with the glyph in `Room.render()`** (and draw the hero as ☺):

```java
if (r == heroRow && c == heroCol) {
    ch = '☺';                       // hero: @ -> U+263A
} else if (grid[r][c] != null) {
    ch = grid[r][c].getGlyph();     // was getSymbol()
} else {
    ch = ' ';
}
```

Mapping used above:

| Element | ASCII | Unicode |
| --- | --- | --- |
| Hero | `@` | ☺ (U+263A) |
| Strong Sword | `X` | ⚔ (U+2694) |
| Potion | `m` / `B` | ♥ (U+2665) |
| Monster | `G` / `O` / `T` | ☻ (U+263B) |

Notes:

- `getSymbol()`, the CSV format, and every game rule are untouched — only what is
  drawn changes, so saving and loading still use ASCII.
- These glyphs fit in a Java `char` (Basic Multilingual Plane). For characters outside
  the BMP (most emoji), change the glyph type from `char` to `String`.
- The terminal must use a UTF-8 locale to display the glyphs correctly.
