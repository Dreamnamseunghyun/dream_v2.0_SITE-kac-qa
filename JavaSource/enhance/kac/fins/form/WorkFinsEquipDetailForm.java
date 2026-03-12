package enhance.kac.fins.form;

import common.struts.BaseForm;
import enhance.kac.fins.dto.WorkFinsEquipDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 비행검사item
 * @author  kim2107
 * @version $Id: WorkFinsEquipDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="workFinsEquipDetailForm"
 */
public class WorkFinsEquipDetailForm extends BaseForm
{    
    //===============================================================
    /** 비행검사 - 공통 DTO */
    private WorkFinsCommonDTO workFinsCommonDTO = new WorkFinsCommonDTO();
	/** 비행검사item  DTO  */
    private WorkFinsEquipListDTO workFinsEquipListDTO = new WorkFinsEquipListDTO();
	/** 비행검사item  Detail DTO  */
    private WorkFinsEquipDetailDTO workFinsEquipDetailDTO = new WorkFinsEquipDetailDTO();
    
	public WorkFinsEquipListDTO getWorkFinsEquipListDTO() {
		return workFinsEquipListDTO;
	}
	public void setWorkFinsEquipListDTO(WorkFinsEquipListDTO workFinsEquipListDTO) {
		this.workFinsEquipListDTO = workFinsEquipListDTO;
	}
	public WorkFinsEquipDetailDTO getWorkFinsEquipDetailDTO() {
		return workFinsEquipDetailDTO;
	}
	public void setWorkFinsEquipDetailDTO(WorkFinsEquipDetailDTO workFinsEquipDetailDTO) {
		this.workFinsEquipDetailDTO = workFinsEquipDetailDTO;
	}
	public WorkFinsCommonDTO getWorkFinsCommonDTO() {
		return workFinsCommonDTO;
	}
	public void setWorkFinsCommonDTO(WorkFinsCommonDTO workFinsCommonDTO) {
		this.workFinsCommonDTO = workFinsCommonDTO;
	}
	
}