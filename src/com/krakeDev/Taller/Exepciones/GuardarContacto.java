package com.krakeDev.Taller.Exepciones;

import java.io.FileWriter;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuardarContacto {
	private static final Logger log = LogManager.getLogger(GuardarContacto.class);

	public static void guardar(String numTelef) {
		FileWriter escritor = null; // se declara fuera
		try {
			// abrir archivo y escribir
			escritor = new FileWriter("contactos.txt", true);
			escritor.write("Nombre: Maria\n");
			escritor.write("Apellido: Gomez\n");
			escritor.write("Telefono: " + numTelef + "\n");
			log.info("Ejecutado correctamente");
		} catch (IOException e) {
			// manejar error
			log.error("Error al escribir en el archivo: ", e);
		} catch (Exception e) {
			// manejar error
			log.error("Error general: ", e);
		} finally {
			try {
				if (escritor != null) {
					escritor.close();
				}
			} catch (IOException e) {
				log.error("Error al cerrar el archivo: ", e);
			}
		}
	}

}