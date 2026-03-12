package dream.work.mng.er.form;

import common.struts.BaseForm;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;
/**
 * WorkMngErMng Page - List Form
 * @author hyosung
 * @version $Id: WorkMngErMngForm.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts.form name="workMngErMngForm"
 * */

public class WorkMngErMngForm extends BaseForm{
	
    /** 공통CommonDTO*/
	private WorkMngErMngCommonDTO workMngErMngCommonDTO = new WorkMngErMngCommonDTO();

	public WorkMngErMngCommonDTO getWorkMngErMngCommonDTO() {
		return workMngErMngCommonDTO;
	}

	public void setWorkMngErMngCommonDTO(WorkMngErMngCommonDTO workMngErMngCommonDTO) {
		this.workMngErMngCommonDTO = workMngErMngCommonDTO;
	}
	
}
