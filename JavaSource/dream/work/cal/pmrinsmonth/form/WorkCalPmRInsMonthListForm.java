package dream.work.cal.pmrinsmonth.form;

import common.struts.BaseForm;

import dream.work.cal.pmrinsmonth.dto.WorkCalPmRInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 form
 * @author  kim21017
 * @version $Id: WorkCalPmRInsMonthListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workCalPmRInsMonthListForm"
 */
public class WorkCalPmRInsMonthListForm extends BaseForm
{
    //===============================================================
    /** 월간예방일정 공통 */
    private WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO = new WorkCalPmRInsMonthCommonDTO();

	public WorkCalPmRInsMonthCommonDTO getWorkCalPmRInsMonthCommonDTO() {
		return workCalPmRInsMonthCommonDTO;
	}

	public void setWorkCalPmRInsMonthCommonDTO(
			WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO) {
		this.workCalPmRInsMonthCommonDTO = workCalPmRInsMonthCommonDTO;
	}

	

}
