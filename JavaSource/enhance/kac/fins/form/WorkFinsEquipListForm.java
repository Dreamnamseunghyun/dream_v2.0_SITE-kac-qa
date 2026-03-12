package enhance.kac.fins.form;

import common.struts.BaseForm;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 비행검사item- 목록
 * @author  kim21017
 * @version $Id: WorkFinsEquipListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workFinsEquipListForm"
 */
public class WorkFinsEquipListForm extends BaseForm
{    
    //===============================================================
    /** 비행검사 공통 */
    private WorkFinsCommonDTO workFinsCommonDTO = new WorkFinsCommonDTO();
    /** 비행검사item  */
    private WorkFinsEquipListDTO workFinsEquipListDTO = new WorkFinsEquipListDTO();
    
	public WorkFinsCommonDTO getWorkFinsCommonDTO() {
		return workFinsCommonDTO;
	}

	public void setWorkFinsCommonDTO(WorkFinsCommonDTO workFinsCommonDTO) {
		this.workFinsCommonDTO = workFinsCommonDTO;
	}

	public WorkFinsEquipListDTO getWorkFinsEquipListDTO() {
		return workFinsEquipListDTO;
	}

	public void setWorkFinsEquipListDTO(WorkFinsEquipListDTO workFinsEquipListDTO) {
		this.workFinsEquipListDTO = workFinsEquipListDTO;
	}
}
