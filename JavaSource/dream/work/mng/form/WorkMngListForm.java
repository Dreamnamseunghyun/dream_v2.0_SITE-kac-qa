package dream.work.mng.form;

import common.struts.BaseForm;
import dream.work.mng.dto.WorkMngCommonDTO;
/**
 * WorkMng Page - List Form
 * @author hyosung
 * @version $Id: WorkMngListForm.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts.form name="workMngListForm"
 * */

public class WorkMngListForm extends BaseForm{
	
    /** 공통CommonDTO*/
	private WorkMngCommonDTO workMngCommonDTO = new WorkMngCommonDTO();

	public WorkMngCommonDTO getWorkMngCommonDTO() {
		return workMngCommonDTO;
	}

	public void setWorkMngCommonDTO(WorkMngCommonDTO workMngCommonDTO) {
		this.workMngCommonDTO = workMngCommonDTO;
	}
	
}
