package ru.edu.pr12;
public class SmsChannel implements NotificationChannel {
    @Override
    public boolean supports(NotificationRequest r) {
        if(r == null || r.recipient() == null) {
            return false;
        }

        String phone = r.recipient().trim();

        if(!phone.startsWith("+") || phone.length() < 11 || phone.length() > 15) {
            return false;
        }

        for(int i = 1; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    @Override
    public NotificationResult send(NotificationRequest r) {
        if(!supports(r)) {
            return new NotificationResult(false, "недействительный получатель sms");
        }

        if(r.message() == null || r.message().isBlank()) {
            return new NotificationResult(false, "пустое сообщение");
        }

        return new NotificationResult(true, "sms");
    }
}