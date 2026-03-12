package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * LOV자격증  dto
 * @author  hyosung
 * @version $Id: LovEduCourseCertListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduCourseCertListDTO extends BaseDTO
{
    /**회사NO */
    private String compNo                       ="";
    /** 교육과정ID*/
    private String eduCrsLstId                  ="";
    /** 자격증Id*/
    private String eduCertId                    ="";
    /** 자격증명*/
    private String description                  ="";
    /** 발급기관 */
    private String issueAuth                    = "";
    
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getEduCrsLstId()
    {
        return eduCrsLstId;
    }
    public void setEduCrsLstId(String eduCrsLstId)
    {
        this.eduCrsLstId = eduCrsLstId;
    }
    public String getEduCertId()
    {
        return eduCertId;
    }
    public void setEduCertId(String eduCertId)
    {
        this.eduCertId = eduCertId;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getIssueAuth()
    {
        return issueAuth;
    }
    public void setIssueAuth(String issueAuth)
    {
        this.issueAuth = issueAuth;
    }
}
