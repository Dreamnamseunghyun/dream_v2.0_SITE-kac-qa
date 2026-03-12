package enhance.kac.edu.hist.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련기록 업무이력 목록 DTO
 * @author  jung7126
 * @version $Id: WorkPmListEquipDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduHistUsrworkListDTO extends BaseDTO
{
	/** 설비설정Id */
	private String eduUsrworkId		= "";

	public String getEduUsrworkId() {
		return eduUsrworkId;
	}
	public void setEduUsrworkId(String eduUsrworkId) {
		this.eduUsrworkId = eduUsrworkId;
	}
}