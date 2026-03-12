package dream.note.dayrpt.form;

import common.struts.BaseForm;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.note.dayrpt.dto.MaWoDayRptFuncInsPmListDTO;
import dream.work.cal.pmrinsperiod.dto.WorkCalPmRInsPeriodCommonDTO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;

/**
 * 성능확인점검PMLIST - 목록 form
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="maWoDayRptFuncInsPmListForm"
 */
public class MaWoDayRptFuncInsPmListForm extends BaseForm
{    
    //===============================================================
    /** 성능확인점검PMLIST 공통 */
    private MaWoDayRptCommonDTO maWoDayRptCommonDTO = new MaWoDayRptCommonDTO();
    private MaWoDayRptFuncInsPmListDTO maWoDayRptFuncInsPmListDTO = new MaWoDayRptFuncInsPmListDTO();
    
    private WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
    
    private WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO = new WorkCalPmRInsPeriodCommonDTO();
    
    
	public WorkCalPmRInsPeriodCommonDTO getWorkCalPmRInsPeriodCommonDTO() {
		return workCalPmRInsPeriodCommonDTO;
	}

	public void setWorkCalPmRInsPeriodCommonDTO(WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO) {
		this.workCalPmRInsPeriodCommonDTO = workCalPmRInsPeriodCommonDTO;
	}

	public WorkPmiCommonDTO getWorkPmiCommonDTO() {
		return workPmiCommonDTO;
	}

	public void setWorkPmiCommonDTO(WorkPmiCommonDTO workPmiCommonDTO) {
		this.workPmiCommonDTO = workPmiCommonDTO;
	}

	public MaWoDayRptCommonDTO getMaWoDayRptCommonDTO() {
		return maWoDayRptCommonDTO;
	}

	public void setMaWoDayRptCommonDTO(MaWoDayRptCommonDTO maWoDayRptCommonDTO) {
		this.maWoDayRptCommonDTO = maWoDayRptCommonDTO;
	}

	public MaWoDayRptFuncInsPmListDTO getMaWoDayRptFuncInsPmListDTO() {
		return maWoDayRptFuncInsPmListDTO;
	}

	public void setMaWoDayRptFuncInsPmListDTO(MaWoDayRptFuncInsPmListDTO maWoDayRptFuncInsPmListDTO) {
		this.maWoDayRptFuncInsPmListDTO = maWoDayRptFuncInsPmListDTO;
	}
}
