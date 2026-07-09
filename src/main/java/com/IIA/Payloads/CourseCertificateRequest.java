package com.IIA.Payloads;

import java.time.LocalDate;

public class CourseCertificateRequest {
	
	private Long courseRegisterItemId;
    private String certificateTitle;
    private LocalDate issuedDate;
    private byte[] certificatePdf;
	public Long getCourseRegisterItemId() {
		return courseRegisterItemId;
	}
	public void setCourseRegisterItemId(Long courseRegisterItemId) {
		this.courseRegisterItemId = courseRegisterItemId;
	}
	public String getCertificateTitle() {
		return certificateTitle;
	}
	public void setCertificateTitle(String certificateTitle) {
		this.certificateTitle = certificateTitle;
	}
	public LocalDate getIssuedDate() {
		return issuedDate;
	}
	public void setIssuedDate(LocalDate issuedDate) {
		this.issuedDate = issuedDate;
	}
	public byte[] getCertificatePdf() {
		return certificatePdf;
	}
	public void setCertificatePdf(byte[] certificatePdf) {
		this.certificatePdf = certificatePdf;
	}
    
    

}
