package ru.edu.pr12;
public class InternalChannel implements NotificationChannel {
    @Override
    public boolean supports(NotificationRequest r) {
        return r != null && r.recipient() != null && !r.recipient().isBlank();
    }

    @Override
    public NotificationResult send(NotificationRequest r) {
        if(!supports(r)) {
            return new NotificationResult(false, "недопустимый внутренний получатель");
        }

        if(r.message() == null || r.message().isBlank()) {
            return new NotificationResult(false, "пустое сообщение");
        }

        return new NotificationResult(true, "internal");
    }
}