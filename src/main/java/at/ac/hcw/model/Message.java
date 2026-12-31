package at.ac.hcw.model;

import java.util.ArrayList;
import java.util.List;
import java.time.Instant;

public class Message {
    private final long timestamp;
    private final String sender;
    private final String messageText;
    private final List<Attachment> attachments;

    public Message(
        String sender,
        String messageText,
        List<Attachment> attachments
    ) {
        this.timestamp = Instant.now().toEpochMilli();
        this.sender = sender;

        if (messageText == "") {
            this.messageText = null;
        } else {
            this.messageText = messageText;
        }
        
        if (attachments == null) {
            this.attachments = new ArrayList<>();
        } else {
            this.attachments = new ArrayList<>(attachments);
        }
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getSender() {
        return this.sender;
    }

    public String getText() {
        return this.messageText;
    }

    public List<Attachment> getAttachments() {
        return this.attachments;
    }
}

