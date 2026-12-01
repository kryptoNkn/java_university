package ru.edu.pr12;
public class SelfCheck {
    public static void main(String[] args) {
        NotificationService service = new NotificationService(new ChannelFactory());
        int failed = 0;

        failed += check("корректный email", service.notify(new NotificationRequest(ChannelType.EMAIL, "user@example.com", "Meeting moved")).success(), true);
        failed += check("нижняя граница sms +79990000000", service.notify(new NotificationRequest(ChannelType.SMS, "+79990000000", "Code 1234")).success(), true);
        failed += check("пустой получатель", service.notify(new NotificationRequest(ChannelType.EMAIL, "", "Hi")).success(), false);
        failed += check("неверный формат email", service.notify(new NotificationRequest(ChannelType.EMAIL, "not-an-email", "Hi")).success(), false);
        failed += check("сообщение ровно 45 символов", service.notify(new NotificationRequest(ChannelType.INTERNAL, "u-100", "123456789012345678901234567890123456789012345")).success(), true);
        failed += check("сообщение длиннее 45 символов", service.notify(new NotificationRequest(ChannelType.INTERNAL, "u-100", "1234567890123456789012345678901234567890123456")).success(), false);
        System.out.println(failed == 0 ? "PASS" : "FAIL  complete TODO methods");
    }

    private static int check(String name, boolean actual, boolean expected) {
        if(actual == expected) {
            return 0;
        }
        
        System.out.println("FAIL " + name);
        return 1;
    }
}