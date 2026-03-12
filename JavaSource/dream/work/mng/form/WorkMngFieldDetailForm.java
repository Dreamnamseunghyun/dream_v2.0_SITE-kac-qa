package dream.work.mng.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;

/**
 * 현장
 * @author  kim2107
 * @version $Id: WorkMngFieldDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="workMngFieldDetailForm"
 */
public class WorkMngFieldDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private WorkMngCommonDTO workMngCommonDTO=new WorkMngCommonDTO();
	/** 현장 목록 DTO  */
    private WorkMngFieldListDTO workMngFieldListDTO = new WorkMngFieldListDTO();
	/** 현장 상세 DTO  */
    private WorkMngFieldDetailDTO workMngFieldDetailDTO = new WorkMngFieldDetailDTO();
    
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
    public WorkMngFieldListDTO getWorkMngFieldListDTO()
    {
        return workMngFieldListDTO;
    }
    public void setWorkMngFieldListDTO(
            WorkMngFieldListDTO workMngFieldListDTO)
    {
        this.workMngFieldListDTO = workMngFieldListDTO;
    }
    public WorkMngFieldDetailDTO getWorkMngFieldDetailDTO()
    {
        return workMngFieldDetailDTO;
    }
    public void setWorkMngFieldDetailDTO(
            WorkMngFieldDetailDTO workMngFieldDetailDTO)
    {
        this.workMngFieldDetailDTO = workMngFieldDetailDTO;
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
