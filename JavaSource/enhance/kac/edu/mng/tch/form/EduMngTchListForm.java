package enhance.kac.edu.mng.tch.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;

/**
 * 교관관리- 목록 form
 * 
 * @author hyosung
 * @version $Id: EduMngTchListForm.java, hyosung Exp $
 * @since 1.0
 * @struts.form name="eduMngTchListForm"
 */
public class EduMngTchListForm  extends BaseForm
{
    /** 교관관리 공통 DTO */
    private EduMngTchCommonDTO eduMngTchCommonDTO = new EduMngTchCommonDTO();

    public EduMngTchCommonDTO getEduMngTchCommonDTO()
    {
        return eduMngTchCommonDTO;
    }

    public void setEduMngTchCommonDTO(EduMngTchCommonDTO eduMngTchCommonDTO)
    {
        this.eduMngTchCommonDTO = eduMngTchCommonDTO;
    }
}
