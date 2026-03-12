package dream.work.mng.form;

import common.struts.BaseForm;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;

/**
 * 수범사례 목록
 * @author  kim21017
 * @version $Id: WorkMngBestListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workMngBestListForm"
 */
public class WorkMngBestListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private WorkMngCommonDTO workMngCommonDTO=new WorkMngCommonDTO();
    /**  수범사례 목록  */
    private WorkMngBestListDTO workMngBestListDTO =new WorkMngBestListDTO();
    public WorkMngCommonDTO getWorkMngCommonDTO()
    {
        return workMngCommonDTO;
    }
    public void setWorkMngCommonDTO(
            WorkMngCommonDTO workMngCommonDTO)
    {
        this.workMngCommonDTO = workMngCommonDTO;
    }
    public WorkMngBestListDTO getWorkMngBestListDTO()
    {
        return workMngBestListDTO;
    }
    public void setWorkMngBestListDTO(
            WorkMngBestListDTO workMngBestListDTO)
    {
        this.workMngBestListDTO = workMngBestListDTO;
    }
    
}
