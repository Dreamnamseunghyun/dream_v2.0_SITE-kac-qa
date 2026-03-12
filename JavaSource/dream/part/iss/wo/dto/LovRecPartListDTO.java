package dream.part.iss.wo.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 재활용품 팝업 DTO
 * @author  hyosung
 * @version $Id: LovRecPartListDTO.java,v 1.1 2016/01/18 09:12:12 hyosung Exp $
 * @since   1.0
 */
public class LovRecPartListDTO extends BaseDTO
{
	/** 생성시간 */
	private String creTime = "";
	/** 생성일 */
	private String creDate = "";
	/** 결과 Message */
	private String eRtnmsg = "";
	/** 결과 Type */
	private String eRtntyp = "";
	/** 비고  */
	private String zRemk = "";
	/** 가격단위 */
	private String phinh = "";
	/** 단가 */
	private String verpr = "";
	/** 상태 */
	private String zStat = "";
	/** 플랜트 */
	private String zWerks = "";
	/** 저장위치 */
	private String zLgort = "";
	/** 재활용일자 */
	private String zUsdat = "";
	/** 취득일 */
	private String zFrdat = "";
	/** G/L계정번호 */
	private String sakto = "";
	/** 순번 */
	private String zSeqno = "";
	/** 등재일 */
	private String zSpdat = "";
	/** 자재내역 */
	private String maktx = "";
	/** 자재번호 */
	private String matnr = "";
	/** 저장위치 */
	private String lgort = "";
	/** 플랜트 */
	private String werks = "";
	/** 재활용품목록 ID */
	private String recptstockId = "";
	/** 회사번호 */
	private String compNo = "";
	
	private String wcodeId		= "";
	
	private String wname		= "";
	/** 입고순번 */
	private String recStep      = "";
	/** 입고일자From  */
	private String recDateFrom	= "";
	/** 입고일자To  */
	private String recDateTo	= "";
	
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	public String getWname() {
		return wname;
	}
	public void setWname(String wname) {
		this.wname = wname;
	}
	public String getRecStep() {
		return recStep;
	}
	public void setRecStep(String recStep) {
		this.recStep = recStep;
	}
	public String getRecDateFrom() {
		return recDateFrom;
	}
	public void setRecDateFrom(String recDateFrom) {
		this.recDateFrom = recDateFrom;
	}
	public String getRecDateTo() {
		return recDateTo;
	}
	public void setRecDateTo(String recDateTo) {
		this.recDateTo = recDateTo;
	}
	public String getCreTime() {
		return creTime;
	}
	public void setCreTime(String creTime) {
		this.creTime = creTime;
	}
	public String getCreDate() {
		return creDate;
	}
	public void setCreDate(String creDate) {
		this.creDate = creDate;
	}
	public String geteRtnmsg() {
		return eRtnmsg;
	}
	public void seteRtnmsg(String eRtnmsg) {
		this.eRtnmsg = eRtnmsg;
	}
	public String geteRtntyp() {
		return eRtntyp;
	}
	public void seteRtntyp(String eRtntyp) {
		this.eRtntyp = eRtntyp;
	}
	public String getzRemk() {
		return zRemk;
	}
	public void setzRemk(String zRemk) {
		this.zRemk = zRemk;
	}
	public String getPhinh() {
		return phinh;
	}
	public void setPhinh(String phinh) {
		this.phinh = phinh;
	}
	public String getVerpr() {
		return verpr;
	}
	public void setVerpr(String verpr) {
		this.verpr = verpr;
	}
	public String getzStat() {
		return zStat;
	}
	public void setzStat(String zStat) {
		this.zStat = zStat;
	}
	public String getzWerks() {
		return zWerks;
	}
	public void setzWerks(String zWerks) {
		this.zWerks = zWerks;
	}
	public String getzLgort() {
		return zLgort;
	}
	public void setzLgort(String zLgort) {
		this.zLgort = zLgort;
	}
	public String getzUsdat() {
		return zUsdat;
	}
	public void setzUsdat(String zUsdat) {
		this.zUsdat = zUsdat;
	}
	public String getzFrdat() {
		return zFrdat;
	}
	public void setzFrdat(String zFrdat) {
		this.zFrdat = zFrdat;
	}
	public String getSakto() {
		return sakto;
	}
	public void setSakto(String sakto) {
		this.sakto = sakto;
	}
	public String getzSeqno() {
		return zSeqno;
	}
	public void setzSeqno(String zSeqno) {
		this.zSeqno = zSeqno;
	}
	public String getzSpdat() {
		return zSpdat;
	}
	public void setzSpdat(String zSpdat) {
		this.zSpdat = zSpdat;
	}
	public String getMaktx() {
		return maktx;
	}
	public void setMaktx(String maktx) {
		this.maktx = maktx;
	}
	public String getMatnr() {
		return matnr;
	}
	public void setMatnr(String matnr) {
		this.matnr = matnr;
	}
	public String getLgort() {
		return lgort;
	}
	public void setLgort(String lgort) {
		this.lgort = lgort;
	}
	public String getWerks() {
		return werks;
	}
	public void setWerks(String werks) {
		this.werks = werks;
	}
	public String getRecptstockId() {
		return recptstockId;
	}
	public void setRecptstockId(String recptstockId) {
		this.recptstockId = recptstockId;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
}
