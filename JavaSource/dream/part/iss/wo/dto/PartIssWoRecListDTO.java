package dream.part.iss.wo.dto;

import common.bean.BaseDTO;

/**
 * 재활용자재 - 상세 DTO
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 *
 */
public class PartIssWoRecListDTO extends BaseDTO
{
    /** 회사*/
    private String compNo  ="";
    /** 출고결과 ID */
    private String ptisslistId          = "";
    /** 재활용품출고 ID */
    private String recptisslistId		= "";
    /** 재활용품목록 ID */
    private String recptstockId			= "";
    /** 자재 ID */
    private String partId		= "";
    /** 플랜트 */
    private String werks	= "";
    /** 저장위치 */
    private String lgort	= "";
    /** 자재번호 */
    private String matnr	= "";
    /** 자재내역 */
    private String maktx	= "";
    /** 등재일 */
    private String spdat	= "";
    /** 순번 */
    private String seqno	= "";
    
    private String wcodeId	= "";
    
    
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getPtisslistId() {
		return ptisslistId;
	}
	public void setPtisslistId(String ptisslistId) {
		this.ptisslistId = ptisslistId;
	}
	public String getRecptisslistId() {
		return recptisslistId;
	}
	public void setRecptisslistId(String recptisslistId) {
		this.recptisslistId = recptisslistId;
	}
	public String getRecptstockId() {
		return recptstockId;
	}
	public void setRecptstockId(String recptstockId) {
		this.recptstockId = recptstockId;
	}
	public String getPartId() {
		return partId;
	}
	public void setPartId(String partId) {
		this.partId = partId;
	}
	public String getWerks() {
		return werks;
	}
	public void setWerks(String werks) {
		this.werks = werks;
	}
	public String getLgort() {
		return lgort;
	}
	public void setLgort(String lgort) {
		this.lgort = lgort;
	}
	public String getMatnr() {
		return matnr;
	}
	public void setMatnr(String matnr) {
		this.matnr = matnr;
	}
	public String getMaktx() {
		return maktx;
	}
	public void setMaktx(String maktx) {
		this.maktx = maktx;
	}
	public String getSpdat() {
		return spdat;
	}
	public void setSpdat(String spdat) {
		this.spdat = spdat;
	}
	public String getSeqno() {
		return seqno;
	}
	public void setSeqno(String seqno) {
		this.seqno = seqno;
	}
}
