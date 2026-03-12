package enhance.kac.cert.form;

import common.struts.BaseForm;
import enhance.kac.cert.dto.KacCertDnDTO;

/**
 * 자격인증훈련고시
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 *
 * @struts.form name="kacCertDnForm"
 */
public class KacCertDnForm extends BaseForm
{    
    //===============================================================
	/** 자격인증훈련고시 */
    private KacCertDnDTO kacCertDnDTO = new KacCertDnDTO();

    public KacCertDnDTO getKacCertDnDTO()
    {
        return kacCertDnDTO;
    }

    public void setKacCertDnDTO(
            KacCertDnDTO kacCertDnDTO)
    {
        this.kacCertDnDTO = kacCertDnDTO;
    }
}
