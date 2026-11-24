package at.ac.hcw;

import java.util.List;
import java.util.UUID;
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
        if (messageText != "") {
            this.messageText = messageText;
        } else {
            this.messageText = null;
        }
        // work in progress
    }
}

