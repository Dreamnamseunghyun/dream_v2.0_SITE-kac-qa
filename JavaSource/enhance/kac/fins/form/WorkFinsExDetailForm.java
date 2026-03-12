package enhance.kac.fins.form;

import common.struts.BaseForm;
import enhance.kac.fins.dto.WorkFinsExDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;

/**
 * 비행검사item
 * @author  kim2107
 * @version $Id: WorkFinsExDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="workFinsExDetailForm"
 */
public class WorkFinsExDetailForm extends BaseForm
{    
    //===============================================================
    /** 비행검사 - 공통 DTO */
    private WorkFinsCommonDTO workFinsCommonDTO = new WorkFinsCommonDTO();
	/** 비행검사item  DTO  */
    private WorkFinsExListDTO workFinsExListDTO = new WorkFinsExListDTO();
	/** 비행검사item  Detail DTO  */
    private WorkFinsExDetailDTO workFinsExDetailDTO = new WorkFinsExDetailDTO();
    
	public WorkFinsExListDTO getWorkFinsExListDTO() {
		return workFinsExListDTO;
	}
	public void setWorkFinsExListDTO(WorkFinsExListDTO workFinsExListDTO) {
		this.workFinsExListDTO = workFinsExListDTO;
	}
	public WorkFinsExDetailDTO getWorkFinsExDetailDTO() {
		return workFinsExDetailDTO;
	}
	public void setWorkFinsExDetailDTO(WorkFinsExDetailDTO workFinsExDetailDTO) {
		this.workFinsExDetailDTO = workFinsExDetailDTO;
	}
	public WorkFinsCommonDTO getWorkFinsCommonDTO() {
		return workFinsCommonDTO;
	}
	public void setWorkFinsCommonDTO(WorkFinsCommonDTO workFinsCommonDTO) {
		this.workFinsCommonDTO = workFinsCommonDTO;
	}
	
}