	package com.hnkharade.harshad.Module1;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.boot.CommandLineRunner;
	import org.springframework.boot.SpringApplication;
	import org.springframework.boot.autoconfigure.SpringBootApplication;

	@SpringBootApplication
	public class Module1IntroductionApplication implements CommandLineRunner {

		@Autowired
		PaymentService PaymentServiceObj;

		@Autowired
		Testing TestingObj1;

		@Autowired
		Testing TestingObj2;

		public static void main(String[] args) {
			SpringApplication.run(Module1IntroductionApplication.class, args);
		}

		@Override
		public void run(String... args) throws Exception {

			PaymentServiceObj.pay();
			TestingObj1.test();
//			TestingObj2.test();
//
//			System.out.println(TestingObj1.hashCode());
//			System.out.println(TestingObj2.hashCode());
		}
	}
