package dream.doc.data.dto;

import common.bean.BaseDTO;

/**
 * 메일발송현장 - 상세 DTO
 * 
 * @author  nhkim8548 
 * @version Id: MaDocDataSendMailLocDetailDTO.java, v1.0 2018/09/29 14:40:27 nhkim8548 Exp $
 * @since   1.0
 */
public class MaDocDataSendMailLocDetailDTO extends BaseDTO
{
	/** 자료ID */
	private String docCntrId        = "";
	/** 메일발송ID */
    private String docCntrMailId    = "";
    /** 시설위치 */
    private String eqLocId          = "";
    /** 시설위치 */
    private String eqLocDesc        = "";
    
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
    public String getEqLocId()
    {
        return eqLocId;
    }
    public void setEqLocId(String eqLocId)
    {
        this.eqLocId = eqLocId;
    }
    public String getEqLocDesc()
    {
        return eqLocDesc;
    }
    public void setEqLocDesc(String eqLocDesc)
    {
        this.eqLocDesc = eqLocDesc;
    }
}
