package dream.work.mng.field.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;

/**
 * WorkMng Page - Detail Form
 * @author hyosung
 * @version $Id: WorkMngFieldMngDetailForm.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts.form name="workMngFieldMngDetailForm"
 */
public class WorkMngFieldMngDetailForm extends BaseForm
{
    /** 공통DTO*/
	private WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO = new WorkMngFieldMngCommonDTO();
	/** 상세DTO*/
	private WorkMngFieldDetailDTO workMngFieldDetailDTO=new WorkMngFieldDetailDTO();
	/** 첨부파일 */
	private MaDocLibCommonDTO maDocLibCommonDTO=new MaDocLibCommonDTO();
    public WorkMngFieldMngCommonDTO getWorkMngFieldMngCommonDTO()
    {
        return workMngFieldMngCommonDTO;
    }
    public void setWorkMngFieldMngCommonDTO(
            WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO)
    {
        this.workMngFieldMngCommonDTO = workMngFieldMngCommonDTO;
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
