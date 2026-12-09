package ejercicios.bd;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Ej07 {
	public static void main(String[] args) throws IOException, SQLException {
		Properties config = new Properties();
		
		try(BufferedReader r = Files.newBufferedReader(Path.of("cine.properties"),StandardCharsets.UTF_8)){
			config.load(r);
		}
		
		String url = config.getProperty("bd.url");
		String usuario = config.getProperty("bd.usuario");
		String clave = config.getProperty("bd.clave");
		
		System.out.println("URL: "+url);
		System.out.println("User: "+usuario);
		//nunca se imprime
		System.out.println("Clave: "+ "*".repeat(clave.length()));
		
		try(Connection conn = DriverManager.getConnection(url, usuario, clave)){
			System.out.println("Conectado");
		}
		
	}
}
