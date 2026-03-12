package enhance.kac.edu.hist.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련기록 자격 상세 DTO
 * @author  jung7126
 * @version $Id: EduHistUsrcertDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduHistUsrcertDetailDTO extends BaseDTO
{
	/** 교육훈련기록 자격ID */
	private String eduUsrcertId			= "";
	/** 자격증id*/
	private String eduCrscertId			= "";
	/** 자격증*/
	private String description			= "";
	
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getEduUsrcertId() {
		return eduUsrcertId;
	}
	public void setEduUsrcertId(String eduUsrcertId) {
		this.eduUsrcertId = eduUsrcertId;
	}
	public String getEduCrscertId() {
		return eduCrscertId;
	}
	public void setEduCrscertId(String eduCrscertId) {
		this.eduCrscertId = eduCrscertId;
	}
	
}