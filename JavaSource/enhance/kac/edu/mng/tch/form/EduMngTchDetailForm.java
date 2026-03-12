package enhance.kac.edu.mng.tch.form;

import common.struts.BaseForm;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchDetailDTO;

/**
 * 교관관리- 상세 Form
 * @author  hyosung
 * @version $Id: EduMngTchDetailForm.java,v 1.0  hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduMngTchDetailForm"
 */
public class EduMngTchDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private EduMngTchCommonDTO eduMngTchCommonDTO=new EduMngTchCommonDTO(); 
    //========================================================================
    /** 상세 */
    private EduMngTchDetailDTO eduMngTchDetailDTO=new  EduMngTchDetailDTO();
    //========================================================================
    public EduMngTchCommonDTO getEduMngTchCommonDTO()
    {
        return eduMngTchCommonDTO;
    }
    public void setEduMngTchCommonDTO(EduMngTchCommonDTO eduMngTchCommonDTO)
    {
        this.eduMngTchCommonDTO = eduMngTchCommonDTO;
    }
    public EduMngTchDetailDTO getEduMngTchDetailDTO()
    {
        return eduMngTchDetailDTO;
    }
    public void setEduMngTchDetailDTO(EduMngTchDetailDTO eduMngTchDetailDTO)
    {
        this.eduMngTchDetailDTO = eduMngTchDetailDTO;
    }
   
}
