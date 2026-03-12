package enhance.kac.mngins.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsDetailDTO;

/**
 * 관리검사- 상세 Form
 * @author  kim21017
 * @version $Id: WorkMnginsDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workMnginsDetailForm"
 */
public class WorkMnginsDetailForm extends BaseForm
{
    //========================================================================
    /** 관리검사 공통 */ 
    private WorkMnginsCommonDTO workMnginsCommonDTO = new WorkMnginsCommonDTO();
    //========================================================================
    /** 관리검사 상세 */
    private WorkMnginsDetailDTO workMnginsDetailDTO = new WorkMnginsDetailDTO();
    
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

    
	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public WorkMnginsCommonDTO getWorkMnginsCommonDTO() {
		return workMnginsCommonDTO;
	}

	public void setWorkMnginsCommonDTO(WorkMnginsCommonDTO workMnginsCommonDTO) {
		this.workMnginsCommonDTO = workMnginsCommonDTO;
	}

	public WorkMnginsDetailDTO getWorkMnginsDetailDTO() {
		return workMnginsDetailDTO;
	}

	public void setWorkMnginsDetailDTO(WorkMnginsDetailDTO workMnginsDetailDTO) {
		this.workMnginsDetailDTO = workMnginsDetailDTO;
	}
}