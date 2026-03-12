package enhance.kac.edu.mng.tch.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoDetailDTO;

/**
 * 교관관리- 상세 Form
 * @author  hyosung
 * @version $Id: EduMngTchInfoDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduMngTchInfoDetailForm"
 */
public class EduMngTchInfoDetailForm extends BaseForm
{
    /** 교관공통DTO*/
    private EduMngTchCommonDTO eduMngTchCommonDTO=new EduMngTchCommonDTO();
    /** 교관관리*/
    private EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO=new EduMngTchInfoCommonDTO();
    /** 교관관리 상세DTO*/
    private EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO=new EduMngTchInfoDetailDTO();
    
    
    //=================================================================================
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
    public void setEduMngTchInfoCommonDTO(EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO)
    {
        this.eduMngTchInfoCommonDTO = eduMngTchInfoCommonDTO;
    }
    public EduMngTchInfoDetailDTO getEduMngTchInfoDetailDTO()
    {
        return eduMngTchInfoDetailDTO;
    }
    public void setEduMngTchInfoDetailDTO(EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO)
    {
        this.eduMngTchInfoDetailDTO = eduMngTchInfoDetailDTO;
    }
    
}
