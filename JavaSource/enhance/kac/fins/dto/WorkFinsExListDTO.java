package enhance.kac.fins.dto;

import common.bean.BaseDTO;

/**
 * 비행검사 부품   DTO
 * @author  kim21017
 * @version $Id: WorkFinsExListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkFinsExListDTO extends BaseDTO
{
	/** 자재요청Item ID */
	private String finsExId 	= "";

	public String getFinsExId() {
		return finsExId;
	}

	public void setFinsExId(String finsExId) {
		this.finsExId = finsExId;
	}

		
}