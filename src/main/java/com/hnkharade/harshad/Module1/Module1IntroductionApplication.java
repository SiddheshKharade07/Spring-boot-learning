	package com.hnkharade.harshad.Module1;

	import com.hnkharade.harshad.Module1.impl.EmailNotificationService;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.beans.factory.annotation.Qualifier;
	import org.springframework.boot.CommandLineRunner;
	import org.springframework.boot.SpringApplication;
	import org.springframework.boot.autoconfigure.SpringBootApplication;

	import java.util.HashMap;
	import java.util.Map;

	@SpringBootApplication
	public class Module1IntroductionApplication implements CommandLineRunner {

//		final NotificationService notificationService; //Dependency Injection

//		public Module1IntroductionApplication(NotificationService notificationService) {
//			this.notificationService = notificationService; // Constructor DI;
//		}

		@Autowired
		Map<String, NotificationService> notificationServiceMap = new HashMap<>();

		public static void main(String[] args) {
			SpringApplication.run(Module1IntroductionApplication.class, args);
		}

		@Override
		public void run(String... args) throws Exception {
//			notificationService.send("Your Unlimited data pack expires in 2 days");
			for (Map.Entry<String, NotificationService> NotificationService: notificationServiceMap.entrySet()) {
				System.out.println(NotificationService.getKey());
				NotificationService.getValue().send("Hello");
			}

			for (var NotificationService : notificationServiceMap.entrySet()) {
				System.out.println(NotificationService.getKey());
				NotificationService.getValue().send("Amount Credited");
			}

			for (NotificationService service : notificationServiceMap.values()) {
					service.send("Amount Debited");
			}

		}
	}
