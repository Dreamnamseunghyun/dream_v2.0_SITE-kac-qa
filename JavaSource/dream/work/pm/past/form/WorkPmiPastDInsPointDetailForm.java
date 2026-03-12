package dream.work.pm.past.form;

import common.struts.BaseForm;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsPointDetailDTO;

/**
 * WorkPmiPastDInsPoint Page - Detail Form
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsPointDetailForm.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts.form name="workPmiPastDInsPointDetailForm"
 */
public class WorkPmiPastDInsPointDetailForm extends BaseForm
{
    private WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO = new WorkPmiPastDInsCommonDTO();
    
    private WorkPmiPastDInsPointDetailDTO workPmiPastDInsPointDetailDTO = new WorkPmiPastDInsPointDetailDTO();
    
    public WorkPmiPastDInsCommonDTO getWorkPmiPastDInsCommonDTO()
    {
        return workPmiPastDInsCommonDTO;
    }
    public void setWorkPmiPastDInsCommonDTO(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO)
    {
        this.workPmiPastDInsCommonDTO = workPmiPastDInsCommonDTO;
    }
    public WorkPmiPastDInsPointDetailDTO getWorkPmiPastDInsPointDetailDTO() {
        return workPmiPastDInsPointDetailDTO;
    }
    public void setWorkPmiPastDInsPointDetailDTO(WorkPmiPastDInsPointDetailDTO workPmiPastDInsPointDetailDTO) {
        this.workPmiPastDInsPointDetailDTO = workPmiPastDInsPointDetailDTO;
    }
}
