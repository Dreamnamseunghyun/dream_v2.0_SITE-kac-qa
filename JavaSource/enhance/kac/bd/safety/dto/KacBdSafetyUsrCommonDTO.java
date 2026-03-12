package enhance.kac.bd.safety.dto;

import common.bean.BaseDTO;

/**
 * 안전컨설팅 수행자 목록 dto
 * @author  hyosung
 * @version $Id: KacBdSafetyCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class KacBdSafetyUsrCommonDTO extends BaseDTO
{
	/** 회사번호 */
    private String compNo                  ="";
    /** 안전컨설팅Id */
    private String safeConsltId            ="";
    /** 안전컨설팅수행자 id*/
    private String safeConsltUsrId         ="";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getSafeConsltId()
    {
        return safeConsltId;
    }
    public void setSafeConsltId(String safeConsltId)
    {
        this.safeConsltId = safeConsltId;
    }
    public String getSafeConsltUsrId()
    {
        return safeConsltUsrId;
    }
    public void setSafeConsltUsrId(String safeConsltUsrId)
    {
        this.safeConsltUsrId = safeConsltUsrId;
    }

}