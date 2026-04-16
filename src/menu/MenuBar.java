package menu;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JFileChooser;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSplitPane;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;

import entities.Client;
import frame.Frame;
import panels.CarPanel;
import panels.ClientPanel;
import panels.RepairPanel;
import serialization.ClientInputSerialization;
import serialization.ClientOutputSerialization;

/**
 * Menü
 * @author peterbrezovcsik
 *
 */
public class MenuBar extends JMenuBar {

	private static final long serialVersionUID = -2761555496288362275L;
	/**
	 * File menü
	 */
	private JMenu file;
	/**
	 * New table menü item
	 */
	private JMenuItem newTable;
	/**
	 * Open menü item
	 */
	private JMenuItem open;
	/**
	 * Save menü item
	 */
	private JMenuItem save;
	/**
	 * Save as menü item
	 */
	private JMenuItem saveAs;
	/*÷
	 * A Frame-et ezen keresztül lehet elérni.
	 */
	private Frame mainFrame;
	/**
	 * A fő split panel-t ezen kersztül lehet elérni.
	 */
	private JSplitPane mainSplitPane;
	
	/**
	 * Konstruktor.
	 * @param mainFrame
	 */
	public MenuBar(Frame mainFrame) {
		super();
		
		this.mainFrame = mainFrame;	
		
		this.file = new JMenu("File");

		
		this.newTable = new JMenuItem("New");
		newTable.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
		newTable.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (cleanTable()) {
					saveFileAs();
				}
			}
		});
		
		
		this.open = new JMenuItem("Open");
		open.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, ActionEvent.CTRL_MASK));
		open.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				if (cleanTable()) {
					openFileMenu();
					createTable();	
				}
			}
		});
		
		this.save = new JMenuItem("Save");
		save.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.CTRL_MASK));
		save.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					ClientOutputSerialization.saveData();
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			}	
		});
		
		this.saveAs = new JMenuItem("Save as");
		saveAs.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, ActionEvent.SHIFT_MASK | ActionEvent.CTRL_MASK));
		saveAs.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				saveFileAs();
			}
		});
		
		file.add(newTable);
		file.add(open);
		file.addSeparator();
		file.add(save);
		file.add(saveAs);
		
		this.add(file);
	}
	
	/**
	 * Save as menü item kiválasztása esetén létrehoz egy ablakot, amiben meglehet adni a file nevét és mentési helyét.
	 */
	private void saveFileAs() {
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setDialogTitle("Save as");
		if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
			File fileToSave = fileChooser.getSelectedFile();
			ClientInputSerialization.setPath(fileToSave.getAbsolutePath() + ".dat");
			mainFrame.setTitle(fileToSave.getPath() + " - Car workshop");
			try {
				ClientOutputSerialization.saveData();
			} catch (IOException e) {
				e.printStackTrace();
			}
			createTable();
		}
	}
	
	/**
	 * Létrehoz egy elosztott panel három kisebb panellel(client, car, repair).
	 */
	private void createTable() {
		RepairPanel repairPanel = new RepairPanel();
		CarPanel carPanel = new CarPanel(repairPanel);
		ClientPanel clientPanel = new ClientPanel(repairPanel, carPanel);
		JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, clientPanel, carPanel);
		this.mainSplitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, splitPane, repairPanel);
		mainFrame.add(mainSplitPane);
		SwingUtilities.updateComponentTreeUI(mainFrame);
	}
	/**
	 * Törli a panelt..
	 * @return
	 */
	private boolean cleanTable() {
		if (mainSplitPane != null) {
			if (JOptionPane.showConfirmDialog(null, "Are you sure you want to create/open a new table? All unsaved data will be lost.", "Create/open new table", JOptionPane.YES_NO_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
				mainFrame.remove(mainSplitPane);
				Client.getClientList().removeAll(Client.getClientList());
				return true;
			}
			return false;
		}
		return true; 		
	}
	
	/**
	 * Open menüpont kiválasztása esetén létrehot egy ablakot, ahol ki lehet választani, hogy melyik fájl kerüljön megnyitásra.
	 */
	private void openFileMenu() {
		JFileChooser fileChooser = new JFileChooser();
		fileChooser.setDialogTitle("Open");
		fileChooser.setFileFilter(new FileNameExtensionFilter("dat files", "dat"));
		if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
			try {
				ClientInputSerialization.loadData(fileChooser.getSelectedFile().getPath());
				mainFrame.setTitle(fileChooser.getSelectedFile().getPath() + " - Car workshop");
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}



