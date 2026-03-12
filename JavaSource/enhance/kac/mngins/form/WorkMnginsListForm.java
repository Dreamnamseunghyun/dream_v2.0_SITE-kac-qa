package enhance.kac.mngins.form;

import common.struts.BaseForm;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;

/**
 * 관리검사 - 목록 form
 * @author  kim21017
 * @version $Id: WorkMnginsListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workMnginsListForm"
 */
public class WorkMnginsListForm extends BaseForm
{    
    //===============================================================
    /** 관리검사 공통 */
    private WorkMnginsCommonDTO workMnginsCommonDTO = new WorkMnginsCommonDTO();
    
	public WorkMnginsCommonDTO getWorkMnginsCommonDTO() {
		return workMnginsCommonDTO;
	}

	public void setWorkMnginsCommonDTO(WorkMnginsCommonDTO workMnginsCommonDTO) {
		this.workMnginsCommonDTO = workMnginsCommonDTO;
	}
}
