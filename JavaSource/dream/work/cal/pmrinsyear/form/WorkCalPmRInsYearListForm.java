package dream.work.cal.pmrinsyear.form;

import common.struts.BaseForm;
import dream.work.cal.pmrinsyear.dto.WorkCalPmRInsYearCommonDTO;

/**
 * 연간작업일정 - 목록 form
 * @author  kim21017
 * @version $Id: WorkCalPmRInsYearListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workCalPmRInsYearListForm"
 */
public class WorkCalPmRInsYearListForm extends BaseForm
{
    //===============================================================
    /** 연간작업일정 공통 */
    private WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO = new WorkCalPmRInsYearCommonDTO();

	public WorkCalPmRInsYearCommonDTO getWorkCalPmRInsYearCommonDTO() {
		return workCalPmRInsYearCommonDTO;
	}

	public void setWorkCalPmRInsYearCommonDTO(
			WorkCalPmRInsYearCommonDTO workCalPmRInsYearCommonDTO) {
		this.workCalPmRInsYearCommonDTO = workCalPmRInsYearCommonDTO;
	}

	

}
