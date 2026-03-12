package dream.work.list.dto;

import common.bean.BaseDTO;

/**
 * 재활용자재 - 상세 DTO
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 *
 */
public class WorkListRecListDTO extends BaseDTO
{
    /** 회사*/
    private String compNo  				="";
    /** work recycle part Id*/
    private String recwopartsId			="";
    /** work part Id -parent Id*/
    private String wopartId				="";
    /** part Id*/
    private String partId				="";
    /** wareHouse */
    private String werks				="";
    /** save location*/
    private String lgort				="";
    /** partNo*/
    private String matnr				="";
    /** part content*/
    private String maktx				="";
    /** reg_date*/
    private String zSpdat				="";
    /** seqNo*/
    private String zSeqno				="";
    /** stockId*/
    private String recptstockId			="";
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getRecwopartsId() {
		return recwopartsId;
	}
	public void setRecwopartsId(String recwopartsId) {
		this.recwopartsId = recwopartsId;
	}
	public String getWopartId() {
		return wopartId;
	}
	public void setWopartId(String wopartId) {
		this.wopartId = wopartId;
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
	public String getzSpdat() {
		return zSpdat;
	}
	public void setzSpdat(String zSpdat) {
		this.zSpdat = zSpdat;
	}
	public String getzSeqno() {
		return zSeqno;
	}
	public void setzSeqno(String zSeqno) {
		this.zSeqno = zSeqno;
	}
	public String getRecptstockId() {
		return recptstockId;
	}
	public void setRecptstockId(String recptstockId) {
		this.recptstockId = recptstockId;
	}
	
}
