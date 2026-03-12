package dream.work.mng.form;

import common.struts.BaseForm;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;

/**
 * 현장 목록
 * @author  kim21017
 * @version $Id: WorkMngFieldListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workMngFieldListForm"
 */
public class WorkMngFieldListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private WorkMngCommonDTO workMngCommonDTO=new WorkMngCommonDTO();
    /**  현장 목록  */
    private WorkMngFieldListDTO workMngFieldListDTO =new WorkMngFieldListDTO();
    public WorkMngCommonDTO getWorkMngCommonDTO()
    {
        return workMngCommonDTO;
    }
    public void setWorkMngCommonDTO(
            WorkMngCommonDTO workMngCommonDTO)
    {
        this.workMngCommonDTO = workMngCommonDTO;
    }
    public WorkMngFieldListDTO getWorkMngFieldListDTO()
    {
        return workMngFieldListDTO;
    }
    public void setWorkMngFieldListDTO(
            WorkMngFieldListDTO workMngFieldListDTO)
    {
        this.workMngFieldListDTO = workMngFieldListDTO;
    }
    
}
