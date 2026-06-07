# ComLang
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
