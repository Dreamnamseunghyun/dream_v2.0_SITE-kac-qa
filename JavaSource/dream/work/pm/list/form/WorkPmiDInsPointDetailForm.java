package dream.work.pm.list.form;

import common.struts.BaseForm;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsPointDetailDTO;

/**
 * WorkPmiDInsPoint Page - Detail Form
 * @author youngjoo38
 * @version $Id: WorkPmiDInsPointDetailForm.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts.form name="workPmiDInsPointDetailForm"
 */
public class WorkPmiDInsPointDetailForm extends BaseForm
{
    private WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
    
    private WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO = new WorkPmiDInsPointDetailDTO();
    
    public WorkPmiDInsCommonDTO getWorkPmiDInsCommonDTO()
    {
        return workPmiDInsCommonDTO;
    }
    public void setWorkPmiDInsCommonDTO(WorkPmiDInsCommonDTO workPmiDInsCommonDTO)
    {
        this.workPmiDInsCommonDTO = workPmiDInsCommonDTO;
    }
    public WorkPmiDInsPointDetailDTO getWorkPmiDInsPointDetailDTO() {
        return workPmiDInsPointDetailDTO;
    }
    public void setWorkPmiDInsPointDetailDTO(WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO) {
        this.workPmiDInsPointDetailDTO = workPmiDInsPointDetailDTO;
    }
}
