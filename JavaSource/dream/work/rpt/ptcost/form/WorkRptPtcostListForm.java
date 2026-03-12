package dream.work.rpt.ptcost.form;

import common.struts.BaseForm;
import dream.work.rpt.ptcost.dto.WorkRptPtcostListDTO;

/**
 * 설비작업현황 FORM
 * @author  kim21017
 * @version $Id: WorkRptPtcostListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workRptPtcostListForm"
 */
public class WorkRptPtcostListForm extends BaseForm
{    
    private WorkRptPtcostListDTO workRptPtcostListDTO = new WorkRptPtcostListDTO();

	public WorkRptPtcostListDTO getWorkRptPtcostListDTO() {
		return workRptPtcostListDTO;
	}

	public void setWorkRptPtcostListDTO(WorkRptPtcostListDTO workRptPtcostListDTO) {
		this.workRptPtcostListDTO = workRptPtcostListDTO;
	}

}
