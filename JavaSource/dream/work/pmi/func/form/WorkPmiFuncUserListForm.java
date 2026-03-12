package dream.work.pmi.func.form;

import common.struts.BaseForm;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
/**
 * WorkPmiFuncUser Page - List Form
 * @author hyosung
 * @version $Id: WorkPmiFuncUserListForm.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts.form name="workPmiFuncUserListForm"
 * */

public class WorkPmiFuncUserListForm extends BaseForm{
	
    /** 공통CommonDTO*/
	private WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO = new WorkPmiFuncUserCommonDTO();

	public WorkPmiFuncUserCommonDTO getWorkPmiFuncUserCommonDTO() {
		return workPmiFuncUserCommonDTO;
	}

	public void setWorkPmiFuncUserCommonDTO(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO) {
		this.workPmiFuncUserCommonDTO = workPmiFuncUserCommonDTO;
	}
	
}
