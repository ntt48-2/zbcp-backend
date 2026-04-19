package com.example.zbcp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ZBCPバックエンドアプリケーションの起動クラス
 */
@SpringBootApplication
public class ZbcpBackendApplication {

	/**
	 * アプリケーションを起動する
	 *
	 * @param args 起動引数
	 */
	public static void main(String[] args) {
		SpringApplication.run(ZbcpBackendApplication.class, args);
	}

}