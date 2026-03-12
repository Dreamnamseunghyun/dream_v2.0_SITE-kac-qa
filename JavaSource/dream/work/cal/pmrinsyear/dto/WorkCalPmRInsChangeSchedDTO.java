package dream.work.cal.pmrinsyear.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 점검일정 변경 DTO
 * @author  kim21017
 * @version $Id: WorkCalPmRInsChangeSchedDTO.java,v 1.0 2015/12/02 09:13:08 kim21017 Exp $
 * @since   1.0
 *
 */
public class WorkCalPmRInsChangeSchedDTO extends BaseDTO
{
	/** 스케쥴 ID */
	private String pmInsSchedId 	= "";
	/** 변경날짜 */
	private String changeDate		= "";
	
	public String getChangeDate() {
		return changeDate;
	}
	public void setChangeDate(String changeDate) {
		this.changeDate = CommonUtil.convertDate(changeDate);
	}
	public String getPmInsSchedId() {
		return pmInsSchedId;
	}
	public void setPmInsSchedId(String pmInsSchedId) {
		this.pmInsSchedId = pmInsSchedId;
	}
}
