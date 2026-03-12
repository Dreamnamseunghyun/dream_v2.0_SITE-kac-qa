package enhance.kac.edu.mng.tch.dto;

import common.bean.BaseDTO;

/**
 * 교관관리 dto
 * @author  hyosung
 * @version $Id: EduMngTchInfoCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduMngTchInfoCommonDTO extends BaseDTO
{
    /** 교관 ID */
    private String eduTchId     = "";
    /** 교육훈련과정ID */
    private String eduTchHistId = "";
    
    public String getEduTchId()
    {
        return eduTchId;
    }
    public void setEduTchId(String eduTchId)
    {
        this.eduTchId = eduTchId;
    }
    public String getEduTchHistId()
    {
        return eduTchHistId;
    }
    public void setEduTchHistId(String eduTchHistId)
    {
        this.eduTchHistId = eduTchHistId;
    }
}
