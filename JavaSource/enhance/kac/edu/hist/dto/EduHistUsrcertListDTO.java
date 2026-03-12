package enhance.kac.edu.hist.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련기록 자격 상세 DTO
 * @author  jung7126
 * @version $Id: WorkPmListEquipDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduHistUsrcertListDTO extends BaseDTO
{
	/** 기능정의Id */
	private String eduUsrcertId		= "";

	public String getEduUsrcertId() {
		return eduUsrcertId;
	}

	public void setEduUsrcertId(String eduUsrcertId) {
		this.eduUsrcertId = eduUsrcertId;
	}

}