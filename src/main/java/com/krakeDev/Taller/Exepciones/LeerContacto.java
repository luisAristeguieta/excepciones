package com.krakeDev.Taller.Exepciones;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LeerContacto {

	private static final Logger log = LogManager.getLogger(LeerContacto.class);

	public static void main(String[] args) {

		BufferedReader lector = null;

		try {

			FileReader archivo = new FileReader("contactos.txt");
			lector = new BufferedReader(archivo);

			for (int i = 0; i < 3; i++) {
				log.info(lector.readLine());
			}

		} catch (FileNotFoundException e) {
			e.printStackTrace();
			log.error("Archivo no encontrado " + e.getMessage());

		} catch (IOException e) {
			e.printStackTrace();
			log.error("Error al leer el archivo " + e.getMessage());

		} finally {

			try {
				if (lector != null) {
					lector.close();
				}

			} catch (IOException e) {
				log.error("Error al cerrar el archivo " + e.getMessage());
			}
		}
	}
}