package exceptions;

/**
 * 
 * Custom exception. Autó hozzáadásánál dobódhat.
 *
 */
public class ExistingLicensePlateException extends Exception {

	private static final long serialVersionUID = -2350002005360394239L;

	public ExistingLicensePlateException(String message) {
		super(message);
	}
}
