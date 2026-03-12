package enhance.kac.edu.course.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.pers.appreq.dto.AppReqCommonDTO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;
import enhance.kac.edu.course.dto.EduCourseManualCommonDTO;
import enhance.kac.edu.course.dto.EduCourseManualDetailDTO;

/**
 * 교육훈련과정-교범- 상세 Form
 * @author  hyosung
 * @version $Id: EduCourseManualDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduCourseManualDetailForm"
 */
public class EduCourseManualDetailForm extends BaseForm
{
    //결재
    private AppReqCommonDTO appReqCommonDTO = new AppReqCommonDTO();
    //========================================================================
    /** 공통 */ 
    private EduCourseCommonDTO eduCourseCommonDTO=new EduCourseCommonDTO(); 
    //========================================================================
    /** 교범 공통 */
    private EduCourseManualCommonDTO eduCourseManualCommonDTO=new EduCourseManualCommonDTO();
    /** 교범 상세*/
    private EduCourseManualDetailDTO eduCourseManualDetailDTO=new EduCourseManualDetailDTO();
    /** 첨부DTO*/
    private MaDocLibCommonDTO maDocLibCommonDTO=new MaDocLibCommonDTO();
    
  //========================================================================
    public EduCourseCommonDTO getEduCourseCommonDTO()
    {
        return eduCourseCommonDTO;
    }
    public void setEduCourseCommonDTO(EduCourseCommonDTO eduCourseCommonDTO)
    {
        this.eduCourseCommonDTO = eduCourseCommonDTO;
    }
    public EduCourseManualCommonDTO getEduCourseManualCommonDTO()
    {
        return eduCourseManualCommonDTO;
    }
    public void setEduCourseManualCommonDTO(
            EduCourseManualCommonDTO eduCourseManualCommonDTO)
    {
        this.eduCourseManualCommonDTO = eduCourseManualCommonDTO;
    }
    public EduCourseManualDetailDTO getEduCourseManualDetailDTO()
    {
        return eduCourseManualDetailDTO;
    }
    public void setEduCourseManualDetailDTO(
            EduCourseManualDetailDTO eduCourseManualDetailDTO)
    {
        this.eduCourseManualDetailDTO = eduCourseManualDetailDTO;
    }
    public MaDocLibCommonDTO getMaDocLibCommonDTO()
    {
        return maDocLibCommonDTO;
    }
    public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO)
    {
        this.maDocLibCommonDTO = maDocLibCommonDTO;
    }
    public AppReqCommonDTO getAppReqCommonDTO()
    {
        return appReqCommonDTO;
    }
    public void setAppReqCommonDTO(AppReqCommonDTO appReqCommonDTO)
    {
        this.appReqCommonDTO = appReqCommonDTO;
    }
    
   
}
