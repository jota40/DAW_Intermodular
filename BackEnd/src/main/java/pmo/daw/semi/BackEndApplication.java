package pmo.daw.semi;

import java.io.IOException;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.servlet.ServletComponentScan;

import pmo.daw.semi.controller.UsuarioControllerJavaREST;

@EnableConfigurationProperties
@ServletComponentScan
@SpringBootApplication
public class BackEndApplication {
	public static void main(String[] args) throws IOException {
		SpringApplication.run(BackEndApplication.class, args);
		System.setProperty("java.awt.headless", "false");

		UsuarioControllerJavaREST.start();
/*
		javax.swing.SwingUtilities.invokeLater(new Runnable() {
			public void run() {
				UsuarioServiceJava usuarioServiceJava = new UsuarioServiceJava();
				UsuarioViewJavaController usuarioViewJavaController = new UsuarioViewJavaController();
				new UsuarioControllerJavaDesktop(usuarioServiceJava, usuarioViewJavaController);
			}
		});

		  javax.swing.SwingUtilities.invokeLater(new Runnable() {
	            public void run() {
	                UsuarioServiceJava usuarioServiceJava = new UsuarioServiceJava();
	                UsuarioViewJavaPresenter usuarioViewJavaPresenter = new UsuarioViewJavaPresenter();
	                new UsuarioPresenterJava(usuarioViewJavaPresenter, usuarioServiceJava);
	            }
	        });*/
	}
}
