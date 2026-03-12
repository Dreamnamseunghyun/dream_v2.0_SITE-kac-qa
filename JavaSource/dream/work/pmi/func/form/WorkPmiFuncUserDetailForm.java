package dream.work.pmi.func.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;
import dream.work.pmi.func.dto.WorkPmiFuncUserDetailDTO;

/**
 * WorkPmiFuncUser Page - Detail Form
 * @author hyosung
 * @version $Id: WorkPmiFuncUserDetailForm.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * @struts.form name="workPmiFuncUserDetailForm"
 */
public class WorkPmiFuncUserDetailForm extends BaseForm
{
    /** 공통DTO*/
	private WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO = new WorkPmiFuncUserCommonDTO();
	/** 상세DTO*/
	private WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO = new WorkPmiFuncUserDetailDTO();
    
	/** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

	public WorkPmiFuncUserCommonDTO getWorkPmiFuncUserCommonDTO() {
		return workPmiFuncUserCommonDTO;
	}
	public void setWorkPmiFuncUserCommonDTO(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO) {
		this.workPmiFuncUserCommonDTO = workPmiFuncUserCommonDTO;
	}
	public WorkPmiFuncUserDetailDTO getWorkPmiFuncUserDetailDTO() {
		return workPmiFuncUserDetailDTO;
	}
	public void setWorkPmiFuncUserDetailDTO(WorkPmiFuncUserDetailDTO workPmiFuncUserDetailDTO) {
		this.workPmiFuncUserDetailDTO = workPmiFuncUserDetailDTO;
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
