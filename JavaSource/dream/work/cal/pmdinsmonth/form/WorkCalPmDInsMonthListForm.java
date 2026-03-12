package dream.work.cal.pmdinsmonth.form;

import common.struts.BaseForm;

import dream.work.cal.pmdinsmonth.dto.WorkCalPmDInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 form
 * @author  kim21017
 * @version $Id: WorkCalPmDInsMonthListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workCalPmDInsMonthListForm"
 */
public class WorkCalPmDInsMonthListForm extends BaseForm
{
    //===============================================================
    /** 월간예방일정 공통 */
    private WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO = new WorkCalPmDInsMonthCommonDTO();

	public WorkCalPmDInsMonthCommonDTO getWorkCalPmDInsMonthCommonDTO() {
		return workCalPmDInsMonthCommonDTO;
	}

	public void setWorkCalPmDInsMonthCommonDTO(
			WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO) {
		this.workCalPmDInsMonthCommonDTO = workCalPmDInsMonthCommonDTO;
	}

	



}
