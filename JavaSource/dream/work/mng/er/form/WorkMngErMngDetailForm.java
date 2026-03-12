package dream.work.mng.er.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;

/**
 * 지적사항
 * @author  kim2107
 * @version $Id: WorkMngErMngDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="workMngErMngDetailForm"
 */
public class WorkMngErMngDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private WorkMngErMngCommonDTO workMngErMngCommonDTO=new WorkMngErMngCommonDTO();
   /** 지적사항 상세 DTO  */
    private WorkMngErDetailDTO workMngErDetailDTO = new WorkMngErDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
    public WorkMngErMngCommonDTO getWorkMngErMngCommonDTO()
    {
        return workMngErMngCommonDTO;
    }
    public void setWorkMngErMngCommonDTO(
            WorkMngErMngCommonDTO workMngErMngCommonDTO)
    {
        this.workMngErMngCommonDTO = workMngErMngCommonDTO;
    }
   
    public WorkMngErDetailDTO getWorkMngErDetailDTO()
    {
        return workMngErDetailDTO;
    }
    public void setWorkMngErDetailDTO(WorkMngErDetailDTO workMngErDetailDTO)
    {
        this.workMngErDetailDTO = workMngErDetailDTO;
    }
    public MaDocLibCommonDTO getMaDocLibCommonDTO()
    {
        return maDocLibCommonDTO;
    }
    public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO)
    {
        this.maDocLibCommonDTO = maDocLibCommonDTO;
    }
}
