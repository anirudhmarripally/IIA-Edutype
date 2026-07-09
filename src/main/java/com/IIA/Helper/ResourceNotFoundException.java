package com.IIA.Helper;

public class ResourceNotFoundException extends RuntimeException{
	public ResourceNotFoundException(String message) {
		super(message);
	}

	public class UserNotFoundException extends RuntimeException {
		public UserNotFoundException(String message) {
			super(message);
		}
	}

	public class ItemAlreadyExisted extends RuntimeException {
		public ItemAlreadyExisted(String message) {
			super(message);
		}
	}

	public class InvalidCouponException extends RuntimeException {
		public InvalidCouponException(String message) {
			super(message);
		}
	}

	public class InsufficientWalletBalanceException extends RuntimeException {
		public InsufficientWalletBalanceException(String message) {
			super(message);
		}
	}
}
