package dream.work.pm.std.dto;

import common.bean.BaseDTO;

/**
 * 표준항목  리스트 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaStWrkInsPrcListDTO extends BaseDTO
{
	/**key */
	private String stwrkinsprcId		=	"";
	/** point key*/
	private String stWrkPointId			=	"";
	/** 공통 */
	private String stwrkId				=	"";
	public String getStwrkinsprcId() {
		return stwrkinsprcId;
	}
	public void setStwrkinsprcId(String stwrkinsprcId) {
		this.stwrkinsprcId = stwrkinsprcId;
	}
	public String getStWrkPointId() {
		return stWrkPointId;
	}
	public void setStWrkPointId(String stWrkPointId) {
		this.stWrkPointId = stWrkPointId;
	}
	public String getStwrkId() {
		return stwrkId;
	}
	public void setStwrkId(String stwrkId) {
		this.stwrkId = stwrkId;
	}
	
}
