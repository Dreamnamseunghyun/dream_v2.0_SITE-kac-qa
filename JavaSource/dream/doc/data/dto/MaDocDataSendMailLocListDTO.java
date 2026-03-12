package dream.doc.data.dto;

import common.bean.BaseDTO;

/**
 * 메일발송현장 List DTO
 * @author  nhkim8548
 * @version $Id: MaDocDataSendMailLocListDTO.java, v1.0 2018/09/30 16:45:27 nhkim8548 Exp $
 * @since   1.0
 */
public class MaDocDataSendMailLocListDTO extends BaseDTO
{
    /** 자료 Id */
    private String docCntrId            = "";
    /** 메일발송 ID */
    private String docCntrMailId        = "";
    
    public String getDocCntrId()
    {
        return docCntrId;
    }

    public void setDocCntrId(String docCntrId)
    {
        this.docCntrId = docCntrId;
    }

    public String getDocCntrMailId()
    {
        return docCntrMailId;
    }

    public void setDocCntrMailId(String docCntrMailId)
    {
        this.docCntrMailId = docCntrMailId;
    }
}
