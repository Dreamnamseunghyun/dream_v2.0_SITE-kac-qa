package dream.consult.comp.plant.dto;

import common.bean.BaseDTO;

/**
 * 회사설정 - 상세 DTO
 * @author  kim21017
 * @version $Id: MaPlantMngDetailDTO.java,v 1.0 2015/12/02 08:44:16 kim21017 Exp $
 * @since   1.0
 *
 */
public class MaPlantMngDetailDTO extends BaseDTO
{

	/** 회사설정ID */
	private String compNo 			= "";
	/** 회사설정ID */
	private String compDesc			= "";
	/** 고장설정ID */
	private String plantNo 			= "";
	/** 명명 */
	private String plantDesc 		= "";
	/** 사용여부 */
	private String isUse 		= "";
	
	
	
	
	public String getIsUse() {
		return isUse;
	}
	public void setIsUse(String isUse) {
		this.isUse = isUse;
	}
	public String getCompDesc() {
		return compDesc;
	}
	public void setCompDesc(String compDesc) {
		this.compDesc = compDesc;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getPlantNo() {
		return plantNo;
	}
	public void setPlantNo(String plantNo) {
		this.plantNo = plantNo;
	}
	public String getPlantDesc() {
		return plantDesc;
	}
	public void setPlantDesc(String plantDesc) {
		this.plantDesc = plantDesc;
	}
	

}
