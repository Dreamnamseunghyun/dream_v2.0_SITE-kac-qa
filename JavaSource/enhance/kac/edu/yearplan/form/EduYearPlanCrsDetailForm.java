package enhance.kac.edu.yearplan.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsDetailDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCrsListDTO;

/**
 * 교육훈련계획 리스트- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="eduYearPlanCrsDetailForm"
 */
public class EduYearPlanCrsDetailForm extends BaseForm
{
    //========================================================================
    /** 교육훈련계획 공통 */ 
    private EduYearPlanCommonDTO eduYearPlanCommonDTO = new EduYearPlanCommonDTO();
    //========================================================================
    /** 교육훈련계획리슽 목록 */
    private EduYearPlanCrsListDTO eduYearPlanCrsListDTO = new EduYearPlanCrsListDTO();
    /** 교육훈련계획리슽 상세 */
    private EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO = new EduYearPlanCrsDetailDTO();
    /** 첨부문서 DTO */
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
    

	public MaDocLibCommonDTO getMaDocLibCommonDTO()
    {
        return maDocLibCommonDTO;
    }

    public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO)
    {
        this.maDocLibCommonDTO = maDocLibCommonDTO;
    }
	public EduYearPlanCommonDTO getEduYearPlanCommonDTO() 
	{
		return eduYearPlanCommonDTO;
	}

	public void setEduYearPlanCommonDTO(EduYearPlanCommonDTO eduYearPlanCommonDTO) 
	{
		this.eduYearPlanCommonDTO = eduYearPlanCommonDTO;
	}

	public EduYearPlanCrsDetailDTO getEduYearPlanCrsDetailDTO() 
	{
		return eduYearPlanCrsDetailDTO;
	}

	public void setEduYearPlanCrsDetailDTO(EduYearPlanCrsDetailDTO eduYearPlanCrsDetailDTO) 
	{
		this.eduYearPlanCrsDetailDTO = eduYearPlanCrsDetailDTO;
	}

	public EduYearPlanCrsListDTO getEduYearPlanCrsListDTO() {
		return eduYearPlanCrsListDTO;
	}

	public void setEduYearPlanCrsListDTO(EduYearPlanCrsListDTO eduYearPlanCrsListDTO) {
		this.eduYearPlanCrsListDTO = eduYearPlanCrsListDTO;
	}

}
