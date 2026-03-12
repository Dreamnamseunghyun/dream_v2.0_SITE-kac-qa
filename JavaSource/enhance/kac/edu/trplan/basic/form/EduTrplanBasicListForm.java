package enhance.kac.edu.trplan.basic.form;

import common.struts.BaseForm;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;

/**
 * 초기교육훈련- 목록 form
 * @author  hyosung
 * @version $Id: EduTrplanBasicListForm.java, hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="eduTrplanBasicListForm"
 */
public class EduTrplanBasicListForm extends BaseForm
{    
    /** 초기교육훈련*/
    private EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO=new EduTrplanBasicCommonDTO();
   
    public EduTrplanBasicCommonDTO getEduTrplanBasicCommonDTO()
    {
        return eduTrplanBasicCommonDTO;
    }
    public void setEduTrplanBasicCommonDTO(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO)
    {
        this.eduTrplanBasicCommonDTO = eduTrplanBasicCommonDTO;
    }

}
