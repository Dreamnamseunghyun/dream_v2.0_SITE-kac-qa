package dream.doc.data.form;

import common.struts.BaseForm;
import dream.doc.data.dto.MaDocCntrCdCommonDTO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 메일발송현장 List DTO
 * @author  nhkim8548
 * @version $Id: MaDocDataSendMailLocListForm.java, v1.0 2018/09/30 16:45:27 nhkim8548 Exp $
 * @since   1.0
 *
 * @struts.form name="maDocDataSendMailLocListForm"
 */
public class MaDocDataSendMailLocListForm extends BaseForm
{   
    //========================================================================
    /** 자재마스터 공통 */ 
    private MaDocCntrCdCommonDTO maDocCntrCdCommonDTO = new MaDocCntrCdCommonDTO();
    //========================================================================
    /** 메일발송현장 */
    private MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO = new MaDocDataSendMailLocListDTO();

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
    
   
}
