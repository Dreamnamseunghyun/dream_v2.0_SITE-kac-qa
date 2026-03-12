package dream.work.list.dto;

import common.bean.BaseDTO;

/**
 * LOV  dto
 * @author  hyosung
 * @version $Id: LovPtsernrListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovPtsernrListDTO extends BaseDTO
{
    /**회사NO */
    private String compNo                       ="";
    /**  serial 자재재고 id*/
    private String ptsernrId					="";
    /** partId */
    private String partId						="";
    /** 부품명*/
    private String partDesc						="";
    /** wcodeId*/
    private String wcodeId						="";
    /** 창고명*/
    private String wcodeDesc					="";
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getPtsernrId() {
		return ptsernrId;
	}
	public void setPtsernrId(String ptsernrId) {
		this.ptsernrId = ptsernrId;
	}
	public String getPartId() {
		return partId;
	}
	public void setPartId(String partId) {
		this.partId = partId;
	}
	public String getPartDesc() {
		return partDesc;
	}
	public void setPartDesc(String partDesc) {
		this.partDesc = partDesc;
	}
	public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	public String getWcodeDesc() {
		return wcodeDesc;
	}
	public void setWcodeDesc(String wcodeDesc) {
		this.wcodeDesc = wcodeDesc;
	}
    
}
