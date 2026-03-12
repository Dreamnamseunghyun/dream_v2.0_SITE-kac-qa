package enhance.kac.edu.trplan.job.dto;

import common.bean.BaseDTO;

/**
 * 직무교육훈련 교관 List DTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 */
public class EduTrplanJobTchListDTO extends BaseDTO
{
	/** 직무교육훈련 교관 ID */
    private String eduSpecialTchId      = "";
    /** 직무교육훈련 ID */
    private String eduSpecialId         = "";
    
    public String getEduSpecialTchId()
    {
        return eduSpecialTchId;
    }
    public void setEduSpecialTchId(String eduSpecialTchId)
    {
        this.eduSpecialTchId = eduSpecialTchId;
    }
    public String getEduSpecialId()
    {
        return eduSpecialId;
    }
    public void setEduSpecialId(String eduSpecialId)
    {
        this.eduSpecialId = eduSpecialId;
    }
}
