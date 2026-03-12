package enhance.kac.edu.user.dto;

import common.bean.BaseDTO;

/**
 * LOV EHRD Edu User dto
 * @author  hyosung
 * @version $Id: LovEduUserPlanListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEhrdEduUserListDTO extends BaseDTO
{
    /** EHRD 교육훈련 ID */
    private String ehrdCrsCode      = "";
    /** EHRD 교육훈련명칭 */
    private String ehrdSqCurmNm     = "";
    /** EHRD 교육훈련 연도 */
    private String ehrdSqYear       = "";
    /** EHRD 교육훈련 Seq No */
    private String ehrdSqNo         = "";
    /** EHRD user No */
    private String userNo           = "";
    
    public String getEhrdCrsCode()
    {
        return ehrdCrsCode;
    }
    public void setEhrdCrsCode(String ehrdCrsCode)
    {
        this.ehrdCrsCode = ehrdCrsCode;
    }
    public String getEhrdSqCurmNm()
    {
        return ehrdSqCurmNm;
    }
    public void setEhrdSqCurmNm(String ehrdSqCurmNm)
    {
        this.ehrdSqCurmNm = ehrdSqCurmNm;
    }
    public String getEhrdSqYear()
    {
        return ehrdSqYear;
    }
    public void setEhrdSqYear(String ehrdSqYear)
    {
        this.ehrdSqYear = ehrdSqYear;
    }
    public String getEhrdSqNo()
    {
        return ehrdSqNo;
    }
    public void setEhrdSqNo(String ehrdSqNo)
    {
        this.ehrdSqNo = ehrdSqNo;
    }
    public String getUserNo()
    {
        return userNo;
    }
    public void setUserNo(String userNo)
    {
        this.userNo = userNo;
    }
}
