package enhance.kac.fins.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsDetailDTO;

/**
 * 비행검사- 상세 Form
 * @author  kim21017
 * @version $Id: WorkFinsDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workFinsDetailForm"
 */
public class WorkFinsDetailForm extends BaseForm
{
    //========================================================================
    /** 비행검사 공통 */ 
    private WorkFinsCommonDTO workFinsCommonDTO = new WorkFinsCommonDTO();
    //========================================================================
    /** 비행검사 상세 */
    private WorkFinsDetailDTO workFinsDetailDTO = new WorkFinsDetailDTO();
    
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();

    
	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}

	public WorkFinsCommonDTO getWorkFinsCommonDTO() {
		return workFinsCommonDTO;
	}

	public void setWorkFinsCommonDTO(WorkFinsCommonDTO workFinsCommonDTO) {
		this.workFinsCommonDTO = workFinsCommonDTO;
	}

	public WorkFinsDetailDTO getWorkFinsDetailDTO() {
		return workFinsDetailDTO;
	}

	public void setWorkFinsDetailDTO(WorkFinsDetailDTO workFinsDetailDTO) {
		this.workFinsDetailDTO = workFinsDetailDTO;
	}
}