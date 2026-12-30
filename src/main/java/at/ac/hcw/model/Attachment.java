package at.ac.hcw.model;

import java.util.UUID;

public class Attachment {
    private final UUID id;
    private final String filename;
    private final long size;

    public Attachment(UUID id, String filename, long size) {
        this.id = id;
        this.filename = filename;
        this.size = size;
    }

    public UUID getId() { return this.id; }
    public String getFilename() { return this.filename; }
    public long getSize() { return this.size; }
}
