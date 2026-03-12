package dream.work.mng.form;

import common.struts.BaseForm;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngPerListDTO;

/**
 * 성능검사 목록
 * @author  kim21017
 * @version $Id: WorkMngPerListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workMngPerListForm"
 */
public class WorkMngPerListForm extends BaseForm
{    
    //===============================================================
    /**현장 DTO*/
    private WorkMngFieldDetailDTO workMngFieldDetailDTO=new WorkMngFieldDetailDTO();
    /**  성능검사 목록  */
    private WorkMngPerListDTO workMngPerListDTO =new WorkMngPerListDTO();
    public WorkMngFieldDetailDTO getWorkMngFieldDetailDTO()
    {
        return workMngFieldDetailDTO;
    }
    public void setWorkMngFieldDetailDTO(
            WorkMngFieldDetailDTO workMngFieldDetailDTO)
    {
        this.workMngFieldDetailDTO = workMngFieldDetailDTO;
    }
    public WorkMngPerListDTO getWorkMngPerListDTO()
    {
        return workMngPerListDTO;
    }
    public void setWorkMngPerListDTO(WorkMngPerListDTO workMngPerListDTO)
    {
        this.workMngPerListDTO = workMngPerListDTO;
    }
    
}
