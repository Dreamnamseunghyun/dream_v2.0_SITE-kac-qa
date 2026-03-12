package dream.work.pmi.list.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiDetailDTO;
import dream.work.pmi.list.dto.WorkPmiFInsDetailDTO;
import enhance.ottogi.mawo.woresult.dto.MaWoResultFailDetailDTO;

/**
 * 점검작업- 상세 Form
 * @author  kim21017
 * @version $Id: WorkPmiDetailForm.java,v 1.0 2015/12/02 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="workPmiDetailForm"
 */
public class WorkPmiDetailForm extends BaseForm
{
    //========================================================================
    /** 작업결과 공통 */ 
    private WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
    //========================================================================
    /** 작업결과 상세 */
    private WorkPmiDetailDTO workPmiDetailDTO = new WorkPmiDetailDTO();
    /** 작업결과 상세 */
    private WorkPmiFInsDetailDTO workPmiFInsDetailDTO = new WorkPmiFInsDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
    /** 작업결과 고장내역 상세 DTO  */
    private MaWoResultFailDetailDTO maWoResultFailDetailDTO = new MaWoResultFailDetailDTO();


	public WorkPmiFInsDetailDTO getWorkPmiFInsDetailDTO() {
		return workPmiFInsDetailDTO;
	}

	public void setWorkPmiFInsDetailDTO(WorkPmiFInsDetailDTO workPmiFInsDetailDTO) {
		this.workPmiFInsDetailDTO = workPmiFInsDetailDTO;
	}

	public MaWoResultFailDetailDTO getMaWoResultFailDetailDTO() {
		return maWoResultFailDetailDTO;
	}

	public void setMaWoResultFailDetailDTO(MaWoResultFailDetailDTO maWoResultFailDetailDTO) {
		this.maWoResultFailDetailDTO = maWoResultFailDetailDTO;
	}

	public MaDocLibCommonDTO getMaDocLibCommonDTO()
    {
        return maDocLibCommonDTO;
    }

    public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO)
    {
        this.maDocLibCommonDTO = maDocLibCommonDTO;
    }
    
	public WorkPmiCommonDTO getWorkPmiCommonDTO() {
		return workPmiCommonDTO;
	}

    public void setWorkPmiCommonDTO(WorkPmiCommonDTO workPmiCommonDTO) {
		this.workPmiCommonDTO = workPmiCommonDTO;
	}

	public WorkPmiDetailDTO getWorkPmiDetailDTO() {
		return workPmiDetailDTO;
	}

	public void setWorkPmiDetailDTO(WorkPmiDetailDTO workPmiDetailDTO) {
		this.workPmiDetailDTO = workPmiDetailDTO;
	}
}
