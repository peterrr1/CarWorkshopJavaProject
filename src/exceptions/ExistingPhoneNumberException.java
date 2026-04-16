package exceptions;

/**
 * Custom exception. Ügyfél hozzáadásánál dobódhat.
 * @author peterbrezovcsik
 *
 */
public class ExistingPhoneNumberException extends Exception {

	private static final long serialVersionUID = -8974878133522670160L;
	
	public ExistingPhoneNumberException(String message) {
		super(message);
	}
	
}
