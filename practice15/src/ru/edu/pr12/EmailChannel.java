package ru.edu.pr12;
public class EmailChannel implements NotificationChannel {
    @Override
    public boolean supports(NotificationRequest r) {
        if(r == null || r.recipient() == null) {
            return false;
        }

        String to = r.recipient().trim();
        int at = to.indexOf('@');
        return at > 0 && to.indexOf('.', at) > at + 1 && !to.endsWith(".");
    }

    @Override
    public NotificationResult send(NotificationRequest r) {
        if(!supports(r)) {
            return new NotificationResult(false, "неверный получатель электронной почты");
        }

        if(r.message() == null || r.message().isBlank()) {
            return new NotificationResult(false, "пустое сообщение");
        }

        return new NotificationResult(true, "почта");
    }
}