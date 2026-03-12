package enhance.kac.edu.mng.tch.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.tch.dto.EduMngTchCertCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;

/**
 * 교관관리- 목록 form
 * @author  hyosung
 * @version $Id: EduMngTchCertListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduMngTchCertListForm"
 */
public class EduMngTchCertListForm extends BaseForm
{    
    /** 교관관리공통DTO*/
    private EduMngTchCommonDTO eduMngTchCommonDTO=new EduMngTchCommonDTO();
    /** 교관관리DTO*/
    private EduMngTchCertCommonDTO eduMngTchCertCommonDTO =new EduMngTchCertCommonDTO();
    public EduMngTchCommonDTO getEduMngTchCommonDTO()
    {
        return eduMngTchCommonDTO;
    }
    public void setEduMngTchCommonDTO(EduMngTchCommonDTO eduMngTchCommonDTO)
    {
        this.eduMngTchCommonDTO = eduMngTchCommonDTO;
    }
    public EduMngTchCertCommonDTO getEduMngTchCertCommonDTO()
    {
        return eduMngTchCertCommonDTO;
    }
    public void setEduMngTchCertCommonDTO(
            EduMngTchCertCommonDTO eduMngTchCertCommonDTO)
    {
        this.eduMngTchCertCommonDTO = eduMngTchCertCommonDTO;
    }
   
}
