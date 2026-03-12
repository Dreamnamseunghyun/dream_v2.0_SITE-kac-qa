package enhance.kac.edu.cert.dto;

import common.bean.BaseDTO;

/**
 * 자격증마스터 CommonDTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduCertCommonDTO extends BaseDTO
{
    /** 자격증명 */
    private String filterEduCertDesc    = "";
    /** 발급기관 */
    private String filterIssueAuth      = "";
    /** 시설명칭 */
    private String filterCertEqDesc     = "";
    /** 자격증 ID */
    private String eduCertId            = "";
    
    public String getFilterEduCertDesc()
    {
        return filterEduCertDesc;
    }
    public void setFilterEduCertDesc(String filterEduCertDesc)
    {
        this.filterEduCertDesc = filterEduCertDesc;
    }
    public String getFilterIssueAuth()
    {
        return filterIssueAuth;
    }
    public void setFilterIssueAuth(String filterIssueAuth)
    {
        this.filterIssueAuth = filterIssueAuth;
    }
    public String getFilterCertEqDesc()
    {
        return filterCertEqDesc;
    }
    public void setFilterCertEqDesc(String filterCertEqDesc)
    {
        this.filterCertEqDesc = filterCertEqDesc;
    }
    public String getEduCertId()
    {
        return eduCertId;
    }
    public void setEduCertId(String eduCertId)
    {
        this.eduCertId = eduCertId;
    }
}