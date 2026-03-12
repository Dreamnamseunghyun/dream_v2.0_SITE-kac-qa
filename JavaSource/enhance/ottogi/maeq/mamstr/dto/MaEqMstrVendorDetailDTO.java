package enhance.ottogi.maeq.mamstr.dto;

import common.bean.BaseDTO;

/**
 * 설비거래처 상세 dto
 * @author  kim21017
 * @version $Id: MaEqMstrVendorDetailDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class MaEqMstrVendorDetailDTO extends BaseDTO
{
	/** 설비거래처 id */
	private String eqVendorId		= "";
	/** 거래처ID */
	private String vendorId			= "";
	/** 거래처NO */
	private String vendorNo			= "";
	/** 거래처명 */
	private String vendorDesc		= "";
	/** 주소, 대표자명 */
	private String addressRep		= "";
	/** 담당자 */
	private String person			= "";
	/** 전화 */
	private String office			= "";
	/** 핸드폰 */
	private String mobile			= "";
	/** email */
	private String email			= "";
	
	
	public String getVendorNo() {
		return vendorNo;
	}
	public void setVendorNo(String vendorNo) {
		this.vendorNo = vendorNo;
	}
	public String getEqVendorId() {
		return eqVendorId;
	}
	public void setEqVendorId(String eqVendorId) {
		this.eqVendorId = eqVendorId;
	}
	public String getVendorId() {
		return vendorId;
	}
	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}
	
	public String getVendorDesc() {
		return vendorDesc;
	}
	public void setVendorDesc(String vendorDesc) {
		this.vendorDesc = vendorDesc;
	}
	public String getAddressRep() {
		return addressRep;
	}
	public void setAddressRep(String addressRep) {
		this.addressRep = addressRep;
	}
	public String getPerson() {
		return person;
	}
	public void setPerson(String person) {
		this.person = person;
	}
	public String getOffice() {
		return office;
	}
	public void setOffice(String office) {
		this.office = office;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
}