package enhance.kac.edu.trplan.job.dto;

import common.bean.BaseDTO;

/**
 * LOV 직무교육훈련 dto
 * @author  hyosung
 * @version $Id: LovEduTrplanJobListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduTrplanJobListDTO extends BaseDTO
{
    /** 직무교육훈련 ID */
    private String eduSpecialId     = "";
    /** 직무교육훈련명 */
    private String eduSpecialDesc   = "";
    /** 직무교육훈련기간 */
    private String eduStartDate     = "";
    private String eduEndDate       = "";
    
    public String getEduSpecialId()
    {
        return eduSpecialId;
    }
    public void setEduSpecialId(String eduSpecialId)
    {
        this.eduSpecialId = eduSpecialId;
    }
    public String getEduSpecialDesc()
    {
        return eduSpecialDesc;
    }
    public void setEduSpecialDesc(String eduSpecialDesc)
    {
        this.eduSpecialDesc = eduSpecialDesc;
    }
    public String getEduStartDate()
    {
        return eduStartDate;
    }
    public void setEduStartDate(String eduStartDate)
    {
        this.eduStartDate = eduStartDate;
    }
    public String getEduEndDate()
    {
        return eduEndDate;
    }
    public void setEduEndDate(String eduEndDate)
    {
        this.eduEndDate = eduEndDate;
    }
}
