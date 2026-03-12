package dream.work.cal.pmrinsyear.form;

import common.struts.BaseForm;

import dream.work.cal.pmrinsyear.dto.WorkCalPmFInsCreateDTO;

/**
 * 비행점검 일정생성 POP form
 * @author  kim21017
 * @version $Id: WorkCalPmFInsCreateForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workCalPmFInsCreateForm"
 */
public class WorkCalPmFInsCreateForm extends BaseForm
{
    //===============================================================
    /** 월간예방일정 공통 */
    private WorkCalPmFInsCreateDTO workCalPmFInsCreateDTO = new WorkCalPmFInsCreateDTO();

	public WorkCalPmFInsCreateDTO getWorkCalPmFInsCreateDTO() {
		return workCalPmFInsCreateDTO;
	}

	public void setWorkCalPmFInsCreateDTO(WorkCalPmFInsCreateDTO workCalPmFInsCreateDTO) {
		this.workCalPmFInsCreateDTO = workCalPmFInsCreateDTO;
	}

	

}
