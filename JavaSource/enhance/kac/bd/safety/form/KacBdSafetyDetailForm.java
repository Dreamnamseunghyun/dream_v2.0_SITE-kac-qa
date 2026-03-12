package enhance.kac.bd.safety.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyDetailDTO;

/**
 * 안전컨설팅- 상세 Form
 * @author  hyosung
 * @version $Id: KacBdSafetyDetailForm.java,v 1.0 2015/12/02 09:13:09 hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="kacBdSafetyDetailForm"
 */
public class KacBdSafetyDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private KacBdSafetyCommonDTO kacBdSafetyCommonDTO=new KacBdSafetyCommonDTO();
    //========================================================================
    /** 상세 */
    private KacBdSafetyDetailDTO kacBdSafetyDetailDTO=new KacBdSafetyDetailDTO();
    //========================================================================
    /**첨부파일*/
    private MaDocLibCommonDTO maDocLibCommonDTO =new MaDocLibCommonDTO();
    public KacBdSafetyCommonDTO getKacBdSafetyCommonDTO()
    {
        return kacBdSafetyCommonDTO;
    }
    public void setKacBdSafetyCommonDTO(KacBdSafetyCommonDTO kacBdSafetyCommonDTO)
    {
        this.kacBdSafetyCommonDTO = kacBdSafetyCommonDTO;
    }
    public KacBdSafetyDetailDTO getKacBdSafetyDetailDTO()
    {
        return kacBdSafetyDetailDTO;
    }
    public void setKacBdSafetyDetailDTO(KacBdSafetyDetailDTO kacBdSafetyDetailDTO)
    {
        this.kacBdSafetyDetailDTO = kacBdSafetyDetailDTO;
    }
    public MaDocLibCommonDTO getMaDocLibCommonDTO()
    {
        return maDocLibCommonDTO;
    }
    public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO)
    {
        this.maDocLibCommonDTO = maDocLibCommonDTO;
    }
  
}
