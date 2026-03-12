package enhance.kac.mngins.form;

import common.struts.BaseForm;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;

/**
 * 관리검사item- 목록
 * @author  kim21017
 * @version $Id: WorkMnginsEquipListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workMnginsEquipListForm"
 */
public class WorkMnginsEquipListForm extends BaseForm
{    
    //===============================================================
    /** 관리검사 공통 */
    private WorkMnginsCommonDTO workMnginsCommonDTO = new WorkMnginsCommonDTO();
    /** 관리검사item  */
    private WorkMnginsEquipListDTO workMnginsEquipListDTO = new WorkMnginsEquipListDTO();
    
	public WorkMnginsCommonDTO getWorkMnginsCommonDTO() {
		return workMnginsCommonDTO;
	}

	public void setWorkMnginsCommonDTO(WorkMnginsCommonDTO workMnginsCommonDTO) {
		this.workMnginsCommonDTO = workMnginsCommonDTO;
	}

	public WorkMnginsEquipListDTO getWorkMnginsEquipListDTO() {
		return workMnginsEquipListDTO;
	}

	public void setWorkMnginsEquipListDTO(WorkMnginsEquipListDTO workMnginsEquipListDTO) {
		this.workMnginsEquipListDTO = workMnginsEquipListDTO;
	}
}
