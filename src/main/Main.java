package main;

import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.SwingUtilities;

import entities.Car;
import entities.Client;
import entities.Repair;
import frame.Frame;
import serialization.ClientInputSerialization;

/**
 * Main osztály.
 * @author peterbrezovcsik
 *
 */
@SuppressWarnings("unused")
public class Main {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				Frame frame = new Frame();
			}
		});
	}
}
