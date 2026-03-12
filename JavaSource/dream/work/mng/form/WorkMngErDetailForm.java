package dream.work.mng.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.dto.WorkMngErListDTO;

/**
 * 지적사항
 * @author  kim2107
 * @version $Id: WorkMngErDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="workMngErDetailForm"
 */
public class WorkMngErDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private WorkMngCommonDTO workMngCommonDTO=new WorkMngCommonDTO();
	/** 지적사항 목록 DTO  */
    private WorkMngErListDTO workMngErListDTO = new WorkMngErListDTO();
	/** 지적사항 상세 DTO  */
    private WorkMngErDetailDTO workMngErDetailDTO = new WorkMngErDetailDTO();
    
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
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
    public WorkMngErDetailDTO getWorkMngErDetailDTO()
    {
        return workMngErDetailDTO;
    }
    public void setWorkMngErDetailDTO(
            WorkMngErDetailDTO workMngErDetailDTO)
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
