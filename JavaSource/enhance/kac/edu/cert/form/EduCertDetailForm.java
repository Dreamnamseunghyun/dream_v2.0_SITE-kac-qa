package enhance.kac.edu.cert.form;

import common.struts.BaseForm;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;
import enhance.kac.edu.cert.dto.EduCertDetailDTO;

/**
 * 자격증마스터 상세 Form
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 * @struts.form name="eduCertDetailForm"
 */
public class EduCertDetailForm extends BaseForm
{
    private EduCertCommonDTO eduCertCommonDTO = new EduCertCommonDTO();
    private EduCertDetailDTO eduCertDetailDTO = new EduCertDetailDTO();
    
    public EduCertCommonDTO getEduCertCommonDTO()
    {
        return eduCertCommonDTO;
    }
    public void setEduCertCommonDTO(EduCertCommonDTO eduCertCommonDTO)
    {
        this.eduCertCommonDTO = eduCertCommonDTO;
    }
    public EduCertDetailDTO getEduCertDetailDTO()
    {
        return eduCertDetailDTO;
    }
    public void setEduCertDetailDTO(EduCertDetailDTO eduCertDetailDTO)
    {
        this.eduCertDetailDTO = eduCertDetailDTO;
    }
}
