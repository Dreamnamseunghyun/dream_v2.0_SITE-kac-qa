package enhance.kac.edu.trainrecord.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교육훈련기록부 자격 상세 dto
 * @author  hyosung
 * @version $Id: EduTrainRecordCertDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduTrainRecordCertDetailDTO extends BaseDTO
{
    /** 자격 ID */
    private String eduUsrCertId     = "";
    /** 자격명 */
    private String eduUsrCertDesc   = "";
    /** 취득일 */
    private String issueDate        = "";
    /** 발급기관 */
    private String issueAuth        = "";
    /** 비고*/
    private String remark           = "";
    /** 자격증종류 */
    private String eduUsrCertTypeDesc   = "";
    /** 자격증상태 */
    private String eduUsrCertStatusDesc = "";
    /** 만료일자 */
    private String expDate              = "";
    
    public String getEduUsrCertId()
    {
        return eduUsrCertId;
    }
    public void setEduUsrCertId(String eduUsrCertId)
    {
        this.eduUsrCertId = eduUsrCertId;
    }
    public String getEduUsrCertDesc()
    {
        return eduUsrCertDesc;
    }
    public void setEduUsrCertDesc(String eduUsrCertDesc)
    {
        this.eduUsrCertDesc = eduUsrCertDesc;
    }
    public String getIssueDate()
    {
        return issueDate;
    }
    public void setIssueDate(String issueDate)
    {
        this.issueDate = CommonUtil.convertDate(issueDate);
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
    public String getEduUsrCertTypeDesc()
    {
        return eduUsrCertTypeDesc;
    }
    public void setEduUsrCertTypeDesc(String eduUsrCertTypeDesc)
    {
        this.eduUsrCertTypeDesc = eduUsrCertTypeDesc;
    }
    public String getEduUsrCertStatusDesc()
    {
        return eduUsrCertStatusDesc;
    }
    public void setEduUsrCertStatusDesc(String eduUsrCertStatusDesc)
    {
        this.eduUsrCertStatusDesc = eduUsrCertStatusDesc;
    }
    public String getExpDate()
    {
        return expDate;
    }
    public void setExpDate(String expDate)
    {
        this.expDate = CommonUtil.convertDate(expDate);
    }
}
