package enhance.kac.edu.mng.tch.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;

/**
 * 교관관리- 목록 form
 * @author  hyosung
 * @version $Id: EduMngTchInfoListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduMngTchInfoListForm"
 */
public class EduMngTchInfoListForm extends BaseForm
{    
    /** 교관관리공통DTO*/
    private EduMngTchCommonDTO eduMngTchCommonDTO=new EduMngTchCommonDTO();
    /** 교관관리DTO*/
    private EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO =new EduMngTchInfoCommonDTO();
    public EduMngTchCommonDTO getEduMngTchCommonDTO()
    {
        return eduMngTchCommonDTO;
    }
    public void setEduMngTchCommonDTO(EduMngTchCommonDTO eduMngTchCommonDTO)
    {
        this.eduMngTchCommonDTO = eduMngTchCommonDTO;
    }
    public EduMngTchInfoCommonDTO getEduMngTchInfoCommonDTO()
    {
        return eduMngTchInfoCommonDTO;
    }
    public void setEduMngTchInfoCommonDTO(
            EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO)
    {
        this.eduMngTchInfoCommonDTO = eduMngTchInfoCommonDTO;
    }
   
}
