package dream.org.emp.dto;

import common.bean.BaseDTO;

/**
 * 구매신청 부품   DTO
 * @author  kim21017
 * @version $Id: OrgEmpTrainListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class OrgEmpTrainListDTO extends BaseDTO
{
	/** 자재요청Item ID */
	private String empTrainListId 	= "";
	
	private String ptStkTakeStatus 	= "";

	
	public String getPtStkTakeStatus() {
		return ptStkTakeStatus;
	}

	public void setPtStkTakeStatus(String ptStkTakeStatus) {
		this.ptStkTakeStatus = ptStkTakeStatus;
	}

	public String getEmpTrainListId() {
		return empTrainListId;
	}

	public void setEmpTrainListId(String empTrainListId) {
		this.empTrainListId = empTrainListId;
	}

	
	
	
}