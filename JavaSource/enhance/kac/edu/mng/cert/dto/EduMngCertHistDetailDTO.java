package enhance.kac.edu.mng.cert.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 자격증관리 이력 상세 DTO
 * @author  jung7126
 * @version $Id: EduMngCertHistDetailDTO.java,v 1.1 2015/12/04 09:10:45 jung7126 Exp $
 * @since   1.0
 */
public class EduMngCertHistDetailDTO extends BaseDTO
{
	/** 자격증관리 이력 ID */
	private String eduUsrCertHistId			= "";
	/** 자격증관리 ID */
	private String eduUsrCertId			    = "";
	/** 자격증 ID */
	private String eduCertId                = "";
	/** 자격증명 */
	private String eduCertDesc		        = "";
	/** 자격증 종류 */
	private String eduUsrCertType           = "";
	/** 자격증 종류명 */
	private String eduUsrCertTypeDesc		= "";
	/** 자격증 상태 */
	private String eduUsrCertStatus		    = "";
	/** 자격증 상태명 */
	private String eduUsrCertStatusDesc	    = "";
	/** 발급기관 */
	private String issueAuth				= "";
	/** 취득일자 */
	private String issueDate				= "";
	/** 유효일자 */
	private String expDate					= "";
	/** 정지일자 */
	private String stopDate					= "";
	/** 비고 */
	private String remark					= "";
	
    public String getEduUsrCertHistId()
    {
        return eduUsrCertHistId;
    }
    public void setEduUsrCertHistId(String eduUsrCertHistId)
    {
        this.eduUsrCertHistId = eduUsrCertHistId;
    }
    public String getEduUsrCertId()
    {
        return eduUsrCertId;
    }
    public void setEduUsrCertId(String eduUsrCertId)
    {
        this.eduUsrCertId = eduUsrCertId;
    }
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
    public String getEduUsrCertType()
    {
        return eduUsrCertType;
    }
    public void setEduUsrCertType(String eduUsrCertType)
    {
        this.eduUsrCertType = eduUsrCertType;
    }
    public String getEduUsrCertTypeDesc()
    {
        return eduUsrCertTypeDesc;
    }
    public void setEduUsrCertTypeDesc(String eduUsrCertTypeDesc)
    {
        this.eduUsrCertTypeDesc = eduUsrCertTypeDesc;
    }
    public String getEduUsrCertStatus()
    {
        return eduUsrCertStatus;
    }
    public void setEduUsrCertStatus(String eduUsrCertStatus)
    {
        this.eduUsrCertStatus = eduUsrCertStatus;
    }
    public String getEduUsrCertStatusDesc()
    {
        return eduUsrCertStatusDesc;
    }
    public void setEduUsrCertStatusDesc(String eduUsrCertStatusDesc)
    {
        this.eduUsrCertStatusDesc = eduUsrCertStatusDesc;
    }
    public String getIssueAuth()
    {
        return issueAuth;
    }
    public void setIssueAuth(String issueAuth)
    {
        this.issueAuth = issueAuth;
    }
    public String getIssueDate()
    {
        return CommonUtil.convertDate(issueDate);
    }
    public void setIssueDate(String issueDate)
    {
        this.issueDate = issueDate;
    }
    public String getExpDate()
    {
        return CommonUtil.convertDate(expDate);
    }
    public void setExpDate(String expDate)
    {
        this.expDate = expDate;
    }
    public String getStopDate()
    {
        return stopDate;
    }
    public void setStopDate(String stopDate)
    {
        this.stopDate = CommonUtil.convertDate(stopDate);
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
}