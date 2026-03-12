package enhance.kac.edu.cert.form;

import common.struts.BaseForm;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;

/**
 * 자격증마스터 목록 Form
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * 
 * @struts.form name="eduCertListForm"
 */
public class EduCertListForm extends BaseForm
{    
    /** 자격증마스터 CommonDTO */
    private EduCertCommonDTO eduCertCommonDTO = new EduCertCommonDTO();
   
    public EduCertCommonDTO getEduCertCommonDTO()
    {
        return eduCertCommonDTO;
    }
    public void setEduCertCommonDTO(EduCertCommonDTO eduCertCommonDTO)
    {
        this.eduCertCommonDTO = eduCertCommonDTO;
    }
}
