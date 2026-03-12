package enhance.kac.edu.treval.job.dto;

import common.bean.BaseDTO;

/**
 * 직무교육훈련실기 dto
 * @author  hyosung
 * @version $Id: EduTrevalJobPracCommonDTO.java, hyosung Exp $
 * @since   1.0
 */
public class EduTrevalJobPracCommonDTO extends BaseDTO
{
	/** 실기 iD */
    private String eduPracticalId       ="";
    /** 실기계획상세ID*/
    private String eduPracticalListId   ="";
    
    public String getEduPracticalId()
    {
        return eduPracticalId;
    }
    public void setEduPracticalId(String eduPracticalId)
    {
        this.eduPracticalId = eduPracticalId;
    }
    public String getEduPracticalListId()
    {
        return eduPracticalListId;
    }
    public void setEduPracticalListId(String eduPracticalListId)
    {
        this.eduPracticalListId = eduPracticalListId;
    }
}
