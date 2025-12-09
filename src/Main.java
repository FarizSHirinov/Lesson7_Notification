import notification.EmailService;
import notification.NotificationService;
import notification.SmsService;
import notification.User;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        User user = new User();
        Scanner sc = new Scanner(System.in);

        System.out.println("Notification System");
        System.out.println("Çıxmaq üçün 'exit'.");
        while (true) {
            System.out.println("\nMesajinizi daxil edin:");
            String message = sc.nextLine();
            if (message.equals("exit")) {
                System.out.println("Emeliyatiniz dayandirildi");
                break;
            }
            System.out.println("Servislere kecid (1-Email, 2-SMS, 3-Hər ikisi):");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    user.sendNotification(new EmailService(), message);
                    break;
                case 2:
                    user.sendNotification(new SmsService(), message);
                    break;
                case 3:
                    user.sendNotification(new EmailService(), message);
                    user.sendNotification(new SmsService(), message);
                    break;
                default:
                    System.out.println("Yanlış seçim! Yenidən cəhd edin.");
            }
        }

        NotificationService email = new EmailService();
        NotificationService sms = new SmsService();

        user.sendNotification(email);
        user.sendNotification(sms);
    }
}


