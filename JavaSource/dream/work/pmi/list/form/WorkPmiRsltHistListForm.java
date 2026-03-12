package dream.work.pmi.list.form;

import common.struts.BaseForm;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiRsltHistListDTO;

/**
 * 점검결과이력 목록
 * @author  kim21017
 * @version $Id: WorkPmiRsltHistListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workPmiRsltHistListForm"
 */
public class WorkPmiRsltHistListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
    /**  작업결과 검사항목 목록  */
    private WorkPmiRsltHistListDTO workPmiRsltHistListDTO = new WorkPmiRsltHistListDTO();
	

	public WorkPmiCommonDTO getWorkPmiCommonDTO() {
		return workPmiCommonDTO;
	}

	public void setWorkPmiCommonDTO(WorkPmiCommonDTO workPmiCommonDTO) {
		this.workPmiCommonDTO = workPmiCommonDTO;
	}

	public WorkPmiRsltHistListDTO getWorkPmiRsltHistListDTO() {
		return workPmiRsltHistListDTO;
	}

	public void setWorkPmiRsltHistListDTO(WorkPmiRsltHistListDTO workPmiRsltHistListDTO) {
		this.workPmiRsltHistListDTO = workPmiRsltHistListDTO;
	}
}
