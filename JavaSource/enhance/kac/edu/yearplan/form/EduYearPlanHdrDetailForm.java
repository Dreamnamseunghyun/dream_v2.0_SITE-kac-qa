package enhance.kac.edu.yearplan.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.pers.appreq.dto.AppReqCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanHdrDetailDTO;

/**
 * 교육훈련계획- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduYearPlanHdrDetailForm"
 */
public class EduYearPlanHdrDetailForm extends BaseForm
{
    //========================================================================
    /** 교육훈련계획 공통 */ 
    private EduYearPlanCommonDTO eduYearPlanCommonDTO = new EduYearPlanCommonDTO();
    //========================================================================
    /** 교육훈련계획 상세 */
    private EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO = new EduYearPlanHdrDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
    /** 결재 진행 이력 DTO  */
    private AppReqCommonDTO appReqCommonDTO = new AppReqCommonDTO();
    
	public AppReqCommonDTO getAppReqCommonDTO()
    {
        return appReqCommonDTO;
    }
    public void setAppReqCommonDTO(AppReqCommonDTO appReqCommonDTO)
    {
        this.appReqCommonDTO = appReqCommonDTO;
    }
    public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}
	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}
	public EduYearPlanCommonDTO getEduYearPlanCommonDTO() {
		return eduYearPlanCommonDTO;
	}
	public void setEduYearPlanCommonDTO(EduYearPlanCommonDTO eduYearPlanCommonDTO) {
		this.eduYearPlanCommonDTO = eduYearPlanCommonDTO;
	}
	public EduYearPlanHdrDetailDTO getEduYearPlanHdrDetailDTO() {
		return eduYearPlanHdrDetailDTO;
	}
	public void setEduYearPlanHdrDetailDTO(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO) {
		this.eduYearPlanHdrDetailDTO = eduYearPlanHdrDetailDTO;
	}
}
