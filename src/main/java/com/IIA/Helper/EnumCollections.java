package com.IIA.Helper;

public class EnumCollections {

	public enum PlanType {
		BASIC, STANDARD, PREMIUM

	}

	public enum SubscriptionStatus {
		ACTIVE, EXPIRED, PENDING, PAUSED // <-- Add this
	}

	public enum Approval {
		PENDING, APPROVED
	}

	public enum PaymentStatus {
		PENDING, PAID, FAILED, REFUNDED
	}

	public enum ProgramType {
		COURSE, TECH_TALKS, WEBINAR, WALKIN_DRIVE
	}

	public enum CourseRegistrationStatus {
		PENDING, ENROLLED, CANCELLED
	}

	public enum AddressCategory {
		HOME, WORK, OTHER
	}

	public enum WalletBalanceType {
		SELF_LOADED, COMPANY_LOADED, CASHBACK
	}

	public enum TransactionType {
		CREDIT, DEBIT
	}

	public enum WalletTransactionStatus {
		PENDING, SUCCESS, FAILED
	}
	public enum PaymentMode {
		WALLET, UPI, CASH
	}
	public enum SpeakerAreas {
		AI, WEB_DEVELOPMENT, CYBERSECURITY, ROBOTICS, DATA_SCIENCE
	}
	public enum SpeakerFormat {
		WEBINAR, WORKSHOP, PANEL, RECORDED_TALKS
	}
	public enum OrderStatus {
		PENDING, COMPLETED, FAILED
	}
	public enum IndustryType {
		SPEAKER, TRAINER, INSTITUTE, COLLEGE
	}
	public enum BusinessModule {
		Home, Company, Settings_Controls, Account_History, Add_Course, Registration_Management, Certificate_Management, Reports, Statistics }
	public enum TicketType {
		COURSE_NOT_ACCESSIBLE,
	    CERTIFICATE_NOT_RECEIVED,
	    COURSE_CONTENT_MISSING,
	    WRONG_COURSE_ASSIGNED
	}

	public enum TicketStatus {
		OPEN, IN_PROGRESS, RESOLVED, REJECTED
	}

	public enum VendorTicketType {
		PAYOUT_ISSUE, SUBSCRIPTION_ISSUE, ORDER_COMPLAINT, TECHNICAL_SUPPORT, OTHER
	}
	public enum CourseIndustryType {
		DEVELOPMENT, BUSINESS, FINANCE, IT_SOFTWARE, OFFICE_PRODUCTIVITY, PERSONAL_DEVELOPMENT, DESIGN, MARKETING, HEALTH_FITNESS, MUSIC, OTHERS,MECHANICAL
	}
	public enum CertificateStatus {
	    ISSUED, REVOKED
	}
	public enum CourseLanguage {
		ENGLISH, HINDI, TELUGU
	}
	public enum CouponType {
		FLAT, PERCENTAGE
	}
	public enum Payable {
		CUSTOMER_PAYABLE, BUSINESS_BORNE
	}
}
