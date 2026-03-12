package dream.note.dayrpt.form;

import common.struts.BaseForm;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptPmListDTO;
import dream.work.cal.pmrinsperiod.dto.WorkCalPmRInsPeriodCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;

/**
 * 업무일지 - 목록 form
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 *
 * @struts.form name="maWoDayRptPmListForm"
 */
public class MaWoDayRptPmListForm extends BaseForm
{    
    //===============================================================
    /** 업무일지 공통 */
    private MaWoDayRptCommonDTO maWoDayRptCommonDTO = new MaWoDayRptCommonDTO();
    private MaWoDayRptPmListDTO maWoDayRptPmListDTO = new MaWoDayRptPmListDTO();
    
    private WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
    private WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
    
    private WorkCalPmRInsPeriodCommonDTO workCalPmRInsPeriodCommonDTO = new WorkCalPmRInsPeriodCommonDTO();
    
    
	public WorkPmiDInsCommonDTO getWorkPmiDInsCommonDTO() {
		return workPmiDInsCommonDTO;
	}

	public void setWorkPmiDInsCommonDTO(WorkPmiDInsCommonDTO workPmiDInsCommonDTO) {
		this.workPmiDInsCommonDTO = workPmiDInsCommonDTO;
	}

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

	public MaWoDayRptPmListDTO getMaWoDayRptPmListDTO() {
		return maWoDayRptPmListDTO;
	}

	public void setMaWoDayRptPmListDTO(MaWoDayRptPmListDTO maWoDayRptPmListDTO) {
		this.maWoDayRptPmListDTO = maWoDayRptPmListDTO;
	}
}
