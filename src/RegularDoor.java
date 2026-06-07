/**
 * Regular door (d): each door cell stores the file name of the room it leads
 * to. The file name is read from the CSV at runtime, so no room file names are
 * ever hardcoded.
 */
public class RegularDoor extends Door {

    private final String targetFile;

    public RegularDoor(String targetFile) {
        super('d');
        this.targetFile = targetFile;
    }

    public String getTargetFile() {
        return targetFile;
    }
}
