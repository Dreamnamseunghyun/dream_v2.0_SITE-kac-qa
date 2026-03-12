package dream.work.pm.past.form;

import common.struts.BaseForm;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;


/**
 * WorkPmiPastDInsPoint Page - List Form
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsPointListForm.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts.form name="workPmiPastDInsPointListForm"
 * */
public class WorkPmiPastDInsPointListForm extends BaseForm {
    
    private WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO = new WorkPmiPastDInsCommonDTO();
    
    public WorkPmiPastDInsCommonDTO getWorkPmiPastDInsCommonDTO()
    {
        return workPmiPastDInsCommonDTO;
    }

    public void setWorkPmiPastDInsCommonDTO(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO)
    {
        this.workPmiPastDInsCommonDTO = workPmiPastDInsCommonDTO;
    }
}