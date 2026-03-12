package enhance.kac.mngins.form;

import common.struts.BaseForm;
import enhance.kac.mngins.dto.WorkMnginsEquipDetailDTO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;

/**
 * 관리검사item
 * @author  kim2107
 * @version $Id: WorkMnginsEquipDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="workMnginsEquipDetailForm"
 */
public class WorkMnginsEquipDetailForm extends BaseForm
{    
    //===============================================================
    /** 관리검사 - 공통 DTO */
    private WorkMnginsCommonDTO workMnginsCommonDTO = new WorkMnginsCommonDTO();
	/** 관리검사item  DTO  */
    private WorkMnginsEquipListDTO workMnginsEquipListDTO = new WorkMnginsEquipListDTO();
	/** 관리검사item  Detail DTO  */
    private WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO = new WorkMnginsEquipDetailDTO();
    
	public WorkMnginsEquipListDTO getWorkMnginsEquipListDTO() {
		return workMnginsEquipListDTO;
	}
	public void setWorkMnginsEquipListDTO(WorkMnginsEquipListDTO workMnginsEquipListDTO) {
		this.workMnginsEquipListDTO = workMnginsEquipListDTO;
	}
	public WorkMnginsEquipDetailDTO getWorkMnginsEquipDetailDTO() {
		return workMnginsEquipDetailDTO;
	}
	public void setWorkMnginsEquipDetailDTO(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO) {
		this.workMnginsEquipDetailDTO = workMnginsEquipDetailDTO;
	}
	public WorkMnginsCommonDTO getWorkMnginsCommonDTO() {
		return workMnginsCommonDTO;
	}
	public void setWorkMnginsCommonDTO(WorkMnginsCommonDTO workMnginsCommonDTO) {
		this.workMnginsCommonDTO = workMnginsCommonDTO;
	}
	
}