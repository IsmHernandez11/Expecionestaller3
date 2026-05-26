package com.krakeDev.Taller.Exepciones;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Test {

	private static final Logger log = LogManager.getLogger(Test.class);

	public static void main(String[] args) {

		try {
//			ValidarContacto.validarTelefono("0987654321");
//			log.info("Telefono validado correctamente");
//
//			GuardarContacto.guardar("0987654321");
//			log.info("Se ejecuto el guardado correctamente");
//
//			LeerContacto.leer();
//			log.info("Se leyeron todas las lineas correctamente");
			
			ValidarContacto.validarTelefono("123");
			log.info("Telefono validado correctamente");

			GuardarContacto.guardar("123");
			log.info("Se ejecuto el guardado correctamente");

			LeerContacto.leer();
			log.info("Se leyeron todas las lineas correctamente");

		} catch (IllegalArgumentException e) {
			log.error("Error al validar el telefono: ", e);
		}
	}
}