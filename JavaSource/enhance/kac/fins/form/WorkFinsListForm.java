package enhance.kac.fins.form;

import common.struts.BaseForm;
import enhance.kac.fins.dto.WorkFinsCommonDTO;

/**
 * 비행검사 - 목록 form
 * @author  kim21017
 * @version $Id: WorkFinsListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workFinsListForm"
 */
public class WorkFinsListForm extends BaseForm
{    
    //===============================================================
    /** 비행검사 공통 */
    private WorkFinsCommonDTO workFinsCommonDTO = new WorkFinsCommonDTO();
    
	public WorkFinsCommonDTO getWorkFinsCommonDTO() {
		return workFinsCommonDTO;
	}

	public void setWorkFinsCommonDTO(WorkFinsCommonDTO workFinsCommonDTO) {
		this.workFinsCommonDTO = workFinsCommonDTO;
	}
}
