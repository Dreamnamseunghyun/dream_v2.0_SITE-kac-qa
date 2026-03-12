package dream.mgr.ptt.dto;

import common.bean.BaseDTO;

/**
 * 파티션관리 파티션테이블 DTO
 * @author  jung7126
 * @version $Id: WorkPmListEquipDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class MgrPttSubListDTO extends BaseDTO
{
	/** 기능정의Id */
	private String tablePttSubId		= "";

	public String getTablePttSubId() {
		return tablePttSubId;
	}

	public void setTablePttSubId(String tablePttSubId) {
		this.tablePttSubId = tablePttSubId;
	}
}