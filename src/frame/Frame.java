package frame;

import java.awt.BorderLayout;
import javax.swing.JFrame;
import menu.MenuBar;

/**
 * A program fő ablaka.
 *
 */
public class Frame extends JFrame {

	private static final long serialVersionUID = -2064945956061161447L;

	/**
	 * Az ablak konstruktora. Beállítja az ablak címét, layoutját, stb..
	 */
	public Frame() {
		super("Car mechanic");
		this.setLocationRelativeTo(null);
		this.setLayout(new BorderLayout());
		this.setJMenuBar(new MenuBar(this));
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setVisible(true);
	}
}
