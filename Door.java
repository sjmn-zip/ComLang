/**
 * Abstract base class for the two door types. Regular doors carry a target file
 * name and move the hero to another room; the master door requires the key and
 * ends the game on success. Their behaviour differs enough to justify two
 * concrete subclasses rather than a single class with a type flag.
 */
public abstract class Door extends GameObject {
    protected Door(char symbol) {
        super(symbol);
    }
}
