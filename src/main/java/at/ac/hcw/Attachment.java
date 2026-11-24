package at.ac.hcw;

import java.util.UUID;

public class Attachment {
    private final UUID id;
    private final String filaname;
    private final long size;

    public Attachment(UUID id, String filename, long size) {
        this.id = id;
        this.filaname = filename;
        this.size = size;
    }

    public UUID getId() { return this.id; }
    public String getFilename() { return this.filaname; }
    public long getSize() { return this.size; }
}
