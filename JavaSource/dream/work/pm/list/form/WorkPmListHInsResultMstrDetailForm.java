package dream.work.pm.list.form;

import common.struts.BaseForm;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrDetailDTO;

/**
 * WorkPmListHInsResultMstr Page - Detail Form
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrDetailForm.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @struts.form name="workPmListHInsResultMstrDetailForm"
 */
public class WorkPmListHInsResultMstrDetailForm extends BaseForm
{
    private MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
    private WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO = new WorkPmListHInsResultMstrCommonDTO();
    private WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO = new WorkPmListHInsResultMstrDetailDTO();
    
    public MaPmMstrCommonDTO getMaPmMstrCommonDTO()
    {
        return maPmMstrCommonDTO;
    }
    public void setMaPmMstrCommonDTO(MaPmMstrCommonDTO maPmMstrCommonDTO)
    {
        this.maPmMstrCommonDTO = maPmMstrCommonDTO;
    }
    public WorkPmListHInsResultMstrCommonDTO getWorkPmListHInsResultMstrCommonDTO() {
        return workPmListHInsResultMstrCommonDTO;
    }
    public void setWorkPmListHInsResultMstrCommonDTO(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO) {
        this.workPmListHInsResultMstrCommonDTO = workPmListHInsResultMstrCommonDTO;
    }
    public WorkPmListHInsResultMstrDetailDTO getWorkPmListHInsResultMstrDetailDTO() {
        return workPmListHInsResultMstrDetailDTO;
    }
    public void setWorkPmListHInsResultMstrDetailDTO(WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO) {
        this.workPmListHInsResultMstrDetailDTO = workPmListHInsResultMstrDetailDTO;
    }
}
