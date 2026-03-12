package enhance.kac.bd.mng.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;

/**
 * 장애보고- 상세 Form
 * @author  ssong
 * @version $Id: kacBdDetailForm.java,v 1.0 2015/12/02 09:13:09 ssong Exp $
 * @since   1.0
 *
 * @struts.form name="kacBdDetailForm"
 */
public class KacBdDetailForm extends BaseForm
{
    //========================================================================
    /** 공통 */ 
    private KacBdCommonDTO kacBdCommonDTO = new KacBdCommonDTO();
    //========================================================================
    /** 상세 */
    private KacBdDetailDTO kacBdDetailDTO = new KacBdDetailDTO();
    //========================================================================
    /**첨부파일*/
    private MaDocLibCommonDTO maDocLibCommonDTO = new MaDocLibCommonDTO();
    
    
    public KacBdCommonDTO getKacBdCommonDTO()
    {
        return kacBdCommonDTO;
    }
    public void setKacBdCommonDTO(KacBdCommonDTO kacBdCommonDTO)
    {
        this.kacBdCommonDTO = kacBdCommonDTO;
    }
    public KacBdDetailDTO getKacBdDetailDTO()
    {
        return kacBdDetailDTO;
    }
    public void setKacBdDetailDTO(KacBdDetailDTO kacBdDetailDTO)
    {
        this.kacBdDetailDTO = kacBdDetailDTO;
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
