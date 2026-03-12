package enhance.kac.edu.cert.dto;

import common.bean.BaseDTO;

/**
 * 자격증마스터 상세 DTO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public class EduCertDetailDTO extends BaseDTO
{
    /** 자격증 ID */
    private String eduCertId        = "";
    /** 자격증명 */
    private String eduCertDesc      = "";
    /** 유효기간 */
    private String validityYear     = "";
    /** 유효근무시간 */
    private String validityTime     = "";
    /** 발급기관 */
    private String issueAuth        = "";
    /** 비고 */
    private String remark           = "";
    /** 자격증번호 */
    private String eduCertNo        = "";
    /** 시설명칭 */
    private String certEqDesc       = "";
    /** 자격증 출력명칭 */
    private String printDesc        = "";
    /** 상위시설명칭 */
    private String certEqParent     = "";
    /** 시설코드 */
    private String certEqNum        = "";
    
    public String getEduCertId()
    {
        return eduCertId;
    }
    public void setEduCertId(String eduCertId)
    {
        this.eduCertId = eduCertId;
    }
    public String getEduCertDesc()
    {
        return eduCertDesc;
    }
    public void setEduCertDesc(String eduCertDesc)
    {
        this.eduCertDesc = eduCertDesc;
    }
    public String getValidityYear()
    {
        return validityYear;
    }
    public void setValidityYear(String validityYear)
    {
        this.validityYear = validityYear;
    }
    public String getValidityTime()
    {
        return validityTime;
    }
    public void setValidityTime(String validityTime)
    {
        this.validityTime = validityTime;
    }
    public String getIssueAuth()
    {
        return issueAuth;
    }
    public void setIssueAuth(String issueAuth)
    {
        this.issueAuth = issueAuth;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getEduCertNo()
    {
        return eduCertNo;
    }
    public void setEduCertNo(String eduCertNo)
    {
        this.eduCertNo = eduCertNo;
    }
    public String getCertEqDesc()
    {
        return certEqDesc;
    }
    public void setCertEqDesc(String certEqDesc)
    {
        this.certEqDesc = certEqDesc;
    }
    public String getPrintDesc()
    {
        return printDesc;
    }
    public void setPrintDesc(String printDesc)
    {
        this.printDesc = printDesc;
    }
    public String getCertEqParent()
    {
        return certEqParent;
    }
    public void setCertEqParent(String certEqParent)
    {
        this.certEqParent = certEqParent;
    }
    public String getCertEqNum()
    {
        return certEqNum;
    }
    public void setCertEqNum(String certEqNum)
    {
        this.certEqNum = certEqNum;
    }
}
