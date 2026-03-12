package dream.work.pm.past.form;

import common.struts.BaseForm;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsDetailDTO;

/**
 * WorkPmiPastDIns Page - Detail Form
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsDetailForm.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts.form name="workPmiPastDInsDetailForm"
 */
public class WorkPmiPastDInsDetailForm extends BaseForm
{
    private WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO = new WorkPmiPastDInsCommonDTO();
    private WorkPmiPastDInsDetailDTO workPmiPastDInsDetailDTO = new WorkPmiPastDInsDetailDTO();
    
    public WorkPmiPastDInsCommonDTO getWorkPmiPastDInsCommonDTO() {
        return workPmiPastDInsCommonDTO;
    }
    public void setWorkPmiPastDInsCommonDTO(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO) {
        this.workPmiPastDInsCommonDTO = workPmiPastDInsCommonDTO;
    }
    public WorkPmiPastDInsDetailDTO getWorkPmiPastDInsDetailDTO() {
        return workPmiPastDInsDetailDTO;
    }
    public void setWorkPmiPastDInsDetailDTO(WorkPmiPastDInsDetailDTO workPmiPastDInsDetailDTO) {
        this.workPmiPastDInsDetailDTO = workPmiPastDInsDetailDTO;
    }
}
