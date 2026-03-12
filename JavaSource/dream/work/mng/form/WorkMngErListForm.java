package dream.work.mng.form;

import common.struts.BaseForm;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErListDTO;

/**
 * 지적사항 목록
 * @author  kim21017
 * @version $Id: WorkMngErListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workMngErListForm"
 */
public class WorkMngErListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private WorkMngCommonDTO workMngCommonDTO=new WorkMngCommonDTO();
    /**  지적사항 목록  */
    private WorkMngErListDTO workMngErListDTO =new WorkMngErListDTO();
    public WorkMngCommonDTO getWorkMngCommonDTO()
    {
        return workMngCommonDTO;
    }
    public void setWorkMngCommonDTO(
            WorkMngCommonDTO workMngCommonDTO)
    {
        this.workMngCommonDTO = workMngCommonDTO;
    }
    public WorkMngErListDTO getWorkMngErListDTO()
    {
        return workMngErListDTO;
    }
    public void setWorkMngErListDTO(
            WorkMngErListDTO workMngErListDTO)
    {
        this.workMngErListDTO = workMngErListDTO;
    }
    
}
