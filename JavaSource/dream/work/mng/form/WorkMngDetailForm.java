package dream.work.mng.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngDetailDTO;

/**
 * WorkMng Page - Detail Form
 * @author hyosung
 * @version $Id: WorkMngDetailForm.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts.form name="workMngDetailForm"
 */
public class WorkMngDetailForm extends BaseForm
{
    /** 공통DTO*/
	private WorkMngCommonDTO workMngCommonDTO = new WorkMngCommonDTO();
	/** 상세DTO*/
	private WorkMngDetailDTO workMngDetailDTO = new WorkMngDetailDTO();
    
	/** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

	public WorkMngCommonDTO getWorkMngCommonDTO() {
		return workMngCommonDTO;
	}
	public void setWorkMngCommonDTO(WorkMngCommonDTO workMngCommonDTO) {
		this.workMngCommonDTO = workMngCommonDTO;
	}
	public WorkMngDetailDTO getWorkMngDetailDTO() {
		return workMngDetailDTO;
	}
	public void setWorkMngDetailDTO(WorkMngDetailDTO workMngDetailDTO) {
		this.workMngDetailDTO = workMngDetailDTO;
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
