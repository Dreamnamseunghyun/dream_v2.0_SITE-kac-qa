package dream.work.mng.field.form;

import common.struts.BaseForm;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;
/**
 * WorkMng Page - List Form
 * @author hyosung
 * @version $Id: WorkMngFieldMngForm.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts.form name="workMngFieldMngForm"
 * */

public class WorkMngFieldMngForm extends BaseForm{
	
    /** 공통FieldMngCommonDTO*/
	private WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO = new WorkMngFieldMngCommonDTO();

	public WorkMngFieldMngCommonDTO getWorkMngFieldMngCommonDTO() {
		return workMngFieldMngCommonDTO;
	}

	public void setWorkMngFieldMngCommonDTO(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO) {
		this.workMngFieldMngCommonDTO = workMngFieldMngCommonDTO;
	}
	
}
