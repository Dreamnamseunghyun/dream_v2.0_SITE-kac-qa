package enhance.kac.edu.mng.tch.dto;

import common.bean.BaseDTO;

/**
 * 교관관리 dto
 * @author  hyosung
 * @version $Id: EduMngTchCertCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduMngTchCertCommonDTO extends BaseDTO
{
    /** 교관 ID */
    private String eduTchId         = "";
    /** 교육훈련과정ID */
    private String eduUsrCertId     = "";
    
    public String getEduTchId()
    {
        return eduTchId;
    }
    public void setEduTchId(String eduTchId)
    {
        this.eduTchId = eduTchId;
    }
    public String getEduUsrCertId()
    {
        return eduUsrCertId;
    }
    public void setEduUsrCertId(String eduUsrCertId)
    {
        this.eduUsrCertId = eduUsrCertId;
    }
}
