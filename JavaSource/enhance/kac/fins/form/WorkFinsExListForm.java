package enhance.kac.fins.form;

import common.struts.BaseForm;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;

/**
 * 비행검사item- 목록
 * @author  kim21017
 * @version $Id: WorkFinsExListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workFinsExListForm"
 */
public class WorkFinsExListForm extends BaseForm
{    
    //===============================================================
    /** 비행검사 공통 */
    private WorkFinsCommonDTO workFinsCommonDTO = new WorkFinsCommonDTO();
    /** 비행검사item  */
    private WorkFinsExListDTO workFinsExListDTO = new WorkFinsExListDTO();
    
	public WorkFinsCommonDTO getWorkFinsCommonDTO() {
		return workFinsCommonDTO;
	}

	public void setWorkFinsCommonDTO(WorkFinsCommonDTO workFinsCommonDTO) {
		this.workFinsCommonDTO = workFinsCommonDTO;
	}

	public WorkFinsExListDTO getWorkFinsExListDTO() {
		return workFinsExListDTO;
	}

	public void setWorkFinsExListDTO(WorkFinsExListDTO workFinsExListDTO) {
		this.workFinsExListDTO = workFinsExListDTO;
	}
}
