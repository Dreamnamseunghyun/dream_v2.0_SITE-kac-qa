package dream.work.pm.list.form;

import common.struts.BaseForm;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;


/**
 * WorkPmListHInsResultMstr Page - List Form
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrListForm.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts.form name="workPmListHInsResultMstrListForm"
 * */
public class WorkPmListHInsResultMstrListForm extends BaseForm {
    
    private WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO = new WorkPmListHInsResultMstrCommonDTO();

    public WorkPmListHInsResultMstrCommonDTO getWorkPmListHInsResultMstrCommonDTO() {
        return workPmListHInsResultMstrCommonDTO;
    }

    public void setWorkPmListHInsResultMstrCommonDTO(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO) {
        this.workPmListHInsResultMstrCommonDTO = workPmListHInsResultMstrCommonDTO;
    }
}