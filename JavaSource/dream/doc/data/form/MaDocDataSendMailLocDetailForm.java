package dream.doc.data.form;

import common.struts.BaseForm;
import dream.doc.data.dto.MaDocCntrCdCommonDTO;
import dream.doc.data.dto.MaDocDataSendMailLocDetailDTO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 메일발송현장 - 상세 Form
 * 
 * @author  nhkim8548 
 * @version Id: MaDocDataSendMailLocDetailForm.java, v1.0 2018/09/29 14:40:27 nhkim8548 Exp $
 * @since   1.0
 *
 * @struts.form name="maDocDataSendMailLocDetailForm"
 */
public class MaDocDataSendMailLocDetailForm extends BaseForm
{
    //========================================================================
    /** 자재마스터 공통 */ 
    private MaDocCntrCdCommonDTO maDocCntrCdCommonDTO = new MaDocCntrCdCommonDTO();
    //========================================================================
    /** 메일발송현장 상세 */
    private MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO = new MaDocDataSendMailLocListDTO();
    
    /** 메일발송현장 상세 */
    private MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO = new MaDocDataSendMailLocDetailDTO();

    public MaDocCntrCdCommonDTO getMaDocCntrCdCommonDTO()
    {
        return maDocCntrCdCommonDTO;
    }

    public void setMaDocCntrCdCommonDTO(MaDocCntrCdCommonDTO maDocCntrCdCommonDTO)
    {
        this.maDocCntrCdCommonDTO = maDocCntrCdCommonDTO;
    }

    public MaDocDataSendMailLocListDTO getMaDocDataSendMailLocListDTO()
    {
        return maDocDataSendMailLocListDTO;
    }

    public void setMaDocDataSendMailLocListDTO(
            MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO)
    {
        this.maDocDataSendMailLocListDTO = maDocDataSendMailLocListDTO;
    }

    public MaDocDataSendMailLocDetailDTO getMaDocDataSendMailLocDetailDTO()
    {
        return maDocDataSendMailLocDetailDTO;
    }

    public void setMaDocDataSendMailLocDetailDTO(
            MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO)
    {
        this.maDocDataSendMailLocDetailDTO = maDocDataSendMailLocDetailDTO;
    }
}
