package dream.work.mng.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.mng.dto.WorkMngBestDetailDTO;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;

/**
 * 수범사례
 * @author  kim2107
 * @version $Id: WorkMngBestDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="workMngBestDetailForm"
 */
public class WorkMngBestDetailForm extends BaseForm
{    
    //===============================================================
    /** 공통 DTO */
    private WorkMngCommonDTO workMngCommonDTO=new WorkMngCommonDTO();
	/** 수범사례 목록 DTO  */
    private WorkMngBestListDTO workMngBestListDTO = new WorkMngBestListDTO();
	/** 수범사례 상세 DTO  */
    private WorkMngBestDetailDTO workMngBestDetailDTO = new WorkMngBestDetailDTO();
    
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
    public WorkMngBestListDTO getWorkMngBestListDTO()
    {
        return workMngBestListDTO;
    }
    public void setWorkMngBestListDTO(
            WorkMngBestListDTO workMngBestListDTO)
    {
        this.workMngBestListDTO = workMngBestListDTO;
    }
    public WorkMngBestDetailDTO getWorkMngBestDetailDTO()
    {
        return workMngBestDetailDTO;
    }
    public void setWorkMngBestDetailDTO(
            WorkMngBestDetailDTO workMngBestDetailDTO)
    {
        this.workMngBestDetailDTO = workMngBestDetailDTO;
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
