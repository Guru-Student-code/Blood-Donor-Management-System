package in.blood.exception;

public class DonorNotFoundException extends RuntimeException {

	public DonorNotFoundException(String msg) {
		super(msg);
	}
}