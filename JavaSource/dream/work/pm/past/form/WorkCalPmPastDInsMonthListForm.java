package dream.work.pm.past.form;

import common.struts.BaseForm;
import dream.work.pm.past.dto.WorkCalPmPastDInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 form
 * @author  kim21017
 * @version $Id: WorkCalPmPastDInsMonthListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workCalPmPastDInsMonthListForm"
 */
public class WorkCalPmPastDInsMonthListForm extends BaseForm
{
    //===============================================================
    /** 월간예방일정 공통 */
    private WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO = new WorkCalPmPastDInsMonthCommonDTO();

	public WorkCalPmPastDInsMonthCommonDTO getWorkCalPmPastDInsMonthCommonDTO() {
		return workCalPmPastDInsMonthCommonDTO;
	}

	public void setWorkCalPmPastDInsMonthCommonDTO(
			WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO) {
		this.workCalPmPastDInsMonthCommonDTO = workCalPmPastDInsMonthCommonDTO;
	}
}
