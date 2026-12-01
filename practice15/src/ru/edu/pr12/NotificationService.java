package ru.edu.pr12;
public class NotificationService {
    private static final int MAX_MESSAGE_LENGTH = 45;
    private final ChannelFactory factory;

    public NotificationService(ChannelFactory f) {
        factory = f;
    }

    public NotificationResult notify(NotificationRequest r) {
        if(r == null || r.type() == null) {
            return new NotificationResult(false, "недействительный запрос");
        }

        if(r.message() == null || r.message().isBlank()) {
            return new NotificationResult(false, "пустое сообщение");
        }

        if(r.message().length() > MAX_MESSAGE_LENGTH) {
            return new NotificationResult(false, "сообщение длиннее 45 символов");
        }

        NotificationChannel c = factory.get(r.type());

        if(!c.supports(r)) {
            return new NotificationResult(false, "недействительный получатель");
        }

        return c.send(r);
    }
}