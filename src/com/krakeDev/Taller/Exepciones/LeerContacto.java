package com.krakeDev.Taller.Exepciones;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LeerContacto {

	private static final Logger log = LogManager.getLogger(LeerContacto.class);

	static FileReader lectorArchivo = null;
	static BufferedReader lector = null;

	public static void leer() {
		try {
			lectorArchivo = new FileReader("contactos.txt");
			lector = new BufferedReader(lectorArchivo);

			String linea = "";

			for (linea = lector.readLine(); linea != null; linea = lector.readLine()) {
				log.info("Linea leida: " + linea);
			}

			log.info("Lectura correctamente ejecutada");

		} catch (FileNotFoundException e) {
			log.error("No existe el archivo con el nombre indicado: " + e);

		} catch (IOException e) {
			log.error("Hubo un error al tratar de leer el archivo: " + e);

		} catch (Exception e) {
			log.error("Excepcion general: " + e);

		} finally {
			try {
				if (lector != null) {
					lector.close();
				}

				if (lectorArchivo != null) {
					lectorArchivo.close();
				}

			} catch (IOException e) {
				log.error("Error al cerrar buffer: ", e);
			}
		}
	}
}