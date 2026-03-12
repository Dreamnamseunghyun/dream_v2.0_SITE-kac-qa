package enhance.kac.edu.hist.dto;

import common.bean.BaseDTO;

/**
 * 자격 발급이력   DTO
 * @author  kim21017
 * @version $Id: EduHistUsrcertHistListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class EduHistUsrcertHistListDTO extends BaseDTO
{
	/** 교율훈련기록 자격 발급이력ID */
	private String eduUsrcertHistId 	= "";
	/** 교육훈련기록 자격ID */
	private String eduUsrcertId 	= "";
	
	public String getEduUsrcertHistId() {
		return eduUsrcertHistId;
	}
	public void setEduUsrcertHistId(String eduUsrcertHistId) {
		this.eduUsrcertHistId = eduUsrcertHistId;
	}
	public String getEduUsrcertId() {
		return eduUsrcertId;
	}
	public void setEduUsrcertId(String eduUsrcertId) {
		this.eduUsrcertId = eduUsrcertId;
	}
}