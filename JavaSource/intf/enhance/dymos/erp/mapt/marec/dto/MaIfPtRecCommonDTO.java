package intf.enhance.dymos.erp.mapt.marec.dto;

import common.bean.BaseDTO;

/**
 * 구매청구 Interface DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaIfPtRecCommonDTO extends BaseDTO
{
	/** 회사코드 */
	private String compNo = "";
	/** 입고번호 */
	private String belnr = "";
	/** 입고순번 */
	private String buzei = "";
	/** 창고코드 */
	private String lgort = "";
	/** 창고명 */
	private String lgortDesc = "";
	/** 거래처 */
	private String lifnr = "";
	/** 거래처 명 */
	private String name1 = "";
	/** 자재 입고유형 */
	private String bwart = "";
	/** 자재 입고유형 내역[입고,입고취소] */
	private String btext = "";
	/** 입고일자 */
	private String budatFrom = "";
	/** 입고일자 */
	private String budatTo = "";
	/** 품번 */
	private String matnr = "";
	/** 입고수량 */
	private String menge = "";
	/** 발주단가 */
	private String netpr = "";
	/** 구매오더 */
	private String ebeln = "";
	/** 구매오더항목 */
	private String ebelp = "";
	/** 구매증빙일 */
	private String bedat = "";
	/** 구매요청? */
	private String banfn = "";
	/** 구매요청항목 */
	private String bnfpo = "";
	/** 구매요청일자 */
	private String badat = "";
	/** 구매요청자 */
	private String afnam = "";
	/** 구매입고ID */
	private String prreclistId = "";
	
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getBelnr() {
		return belnr;
	}
	public void setBelnr(String belnr) {
		this.belnr = belnr;
	}
	public String getBuzei() {
		return buzei;
	}
	public void setBuzei(String buzei) {
		this.buzei = buzei;
	}
	public String getLgort() {
		return lgort;
	}
	public void setLgort(String lgort) {
		this.lgort = lgort;
	}
	public String getLgortDesc() {
		return lgortDesc;
	}
	public void setLgortDesc(String lgortDesc) {
		this.lgortDesc = lgortDesc;
	}
	public String getLifnr() {
		return lifnr;
	}
	public void setLifnr(String lifnr) {
		this.lifnr = lifnr;
	}
	public String getName1() {
		return name1;
	}
	public void setName1(String name1) {
		this.name1 = name1;
	}
	public String getBwart() {
		return bwart;
	}
	public void setBwart(String bwart) {
		this.bwart = bwart;
	}
	public String getBtext() {
		return btext;
	}
	public void setBtext(String btext) {
		this.btext = btext;
	}
	public String getBudatFrom() {
		return budatFrom;
	}
	public void setBudatFrom(String budatFrom) {
		this.budatFrom = budatFrom;
	}
	public String getBudatTo() {
		return budatTo;
	}
	public void setBudatTo(String budatTo) {
		this.budatTo = budatTo;
	}
	public String getMatnr() {
		return matnr;
	}
	public void setMatnr(String matnr) {
		this.matnr = matnr;
	}
	public String getMenge() {
		return menge;
	}
	public void setMenge(String menge) {
		this.menge = menge;
	}
	public String getNetpr() {
		return netpr;
	}
	public void setNetpr(String netpr) {
		this.netpr = netpr;
	}
	public String getEbeln() {
		return ebeln;
	}
	public void setEbeln(String ebeln) {
		this.ebeln = ebeln;
	}
	public String getEbelp() {
		return ebelp;
	}
	public void setEbelp(String ebelp) {
		this.ebelp = ebelp;
	}
	public String getBedat() {
		return bedat;
	}
	public void setBedat(String bedat) {
		this.bedat = bedat;
	}
	public String getBanfn() {
		return banfn;
	}
	public void setBanfn(String banfn) {
		this.banfn = banfn;
	}
	public String getBnfpo() {
		return bnfpo;
	}
	public void setBnfpo(String bnfpo) {
		this.bnfpo = bnfpo;
	}
	public String getBadat() {
		return badat;
	}
	public void setBadat(String badat) {
		this.badat = badat;
	}
	public String getAfnam() {
		return afnam;
	}
	public void setAfnam(String afnam) {
		this.afnam = afnam;
	}
	public String getPrreclistId() {
		return prreclistId;
	}
	public void setPrreclistId(String prreclistId) {
		this.prreclistId = prreclistId;
	}
}
