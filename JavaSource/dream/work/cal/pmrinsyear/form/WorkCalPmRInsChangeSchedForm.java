package dream.work.cal.pmrinsyear.form;

import common.struts.BaseForm;

import dream.work.cal.pmrinsyear.dto.WorkCalPmRInsChangeSchedDTO;

/**
 * 점검일정 변경 form
 * @author  kim21017
 * @version $Id: WorkCalPmRInsChangeSchedForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workCalPmRInsChangeSchedForm"
 */
public class WorkCalPmRInsChangeSchedForm extends BaseForm
{
    //===============================================================
    /** 월간예방일정 공통 */
    private WorkCalPmRInsChangeSchedDTO workCalPmRInsChangeSchedDTO = new WorkCalPmRInsChangeSchedDTO();

	public WorkCalPmRInsChangeSchedDTO getWorkCalPmRInsChangeSchedDTO() {
		return workCalPmRInsChangeSchedDTO;
	}

	public void setWorkCalPmRInsChangeSchedDTO(WorkCalPmRInsChangeSchedDTO workCalPmRInsChangeSchedDTO) {
		this.workCalPmRInsChangeSchedDTO = workCalPmRInsChangeSchedDTO;
	}

	

}
