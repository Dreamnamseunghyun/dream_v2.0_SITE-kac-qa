package enhance.kac.edu.mng.cert.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 자격증관리 - 상세 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 */
public class EduMngCertDetailDTO extends BaseDTO
{
	/** 사원ID */
	private String empId 		           = "";
	/** 사원명 */
	private String empName 		           = "";
	/** 부서 ID */
	private String deptId                  = "";
	/** 부서명 */
	private String deptDesc	               = "";
	/** 자격증 ID */
	private String eduCertId               = "";
	/** 자격증명 */
	private String eduCertDesc             = "";
	/** 자격증 종류 */
	private String eduUsrCertType          = "";
	/** 자격증 종류명 */
	private String eduUsrCertTypeDesc      = "";
	/** 자격증 상태 */
	private String eduUsrCertStatus	       = "";
	/** 자격증 상태명 */
	private String eduUsrCertStatusDesc	   = "";
	/** 발급기관 */
	private String issueAuth               = "";
	/** 취득일자 */
	private String issueDate 	           = "";
	/** 유효일자 */
	private String expDate                 = "";
	/** 비고 */
	private String remark                  = "";
	/** 교육과정 */
	private String eduCrslstId             = "";
    /** 자격증관리 ID */
    private String eduUsrCertId            = "";
    /** 개인별자격증식별번호 */
    private String eduCertSerialId         = "";
    /** 자격증번호 */
    private String eduCertNo               = "";
    /** 시설명칭 */
    private String certEqDesc              = "";
    /** 시설코드 */
    private String certEqNum               = "";
    /** 교육수료일 */
    private String eduEndDate			   = "";
    /** 자격취득시 소속 */
    private String eduDeptDesc			   = "";
    /** 자격취득시 직급 */
    private String rankDesc			       = "";
    /** UPS포함 */
    private String upsDesc			       = "";
    /** 적용고시 */
    private String notiLaw			       = "";
    /** 유효일자(취소시점의 데이터) */
    private String expDateBackup		   = "";
    
    public String getEduEndDate() {
		return eduEndDate;
	}
	public void setEduEndDate(String eduEndDate) {
		this.eduEndDate = CommonUtil.convertDate(eduEndDate);
	}
	public String getEduDeptDesc() {
		return eduDeptDesc;
	}
	public void setEduDeptDesc(String eduDeptDesc) {
		this.eduDeptDesc = eduDeptDesc;
	}
	public String getCertEqNum() {
		return certEqNum;
	}
	public void setCertEqNum(String certEqNum) {
		this.certEqNum = certEqNum;
	}
	public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getEmpName()
    {
        return empName;
    }
    public void setEmpName(String empName)
    {
        this.empName = empName;
    }
    public String getDeptId()
    {
        return deptId;
    }
    public void setDeptId(String deptId)
    {
        this.deptId = deptId;
    }
    public String getDeptDesc()
    {
        return deptDesc;
    }
    public void setDeptDesc(String deptDesc)
    {
        this.deptDesc = deptDesc;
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
        return issueDate;
    }
    public void setIssueDate(String issueDate)
    {
        this.issueDate = CommonUtil.convertDate(issueDate);
    }
    public String getExpDate()
    {
        return expDate;
    }
    public void setExpDate(String expDate)
    {
        this.expDate = CommonUtil.convertDate(expDate);
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getEduCrslstId()
    {
        return eduCrslstId;
    }
    public void setEduCrslstId(String eduCrslstId)
    {
        this.eduCrslstId = eduCrslstId;
    }
    public String getEduUsrCertId()
    {
        return eduUsrCertId;
    }
    public void setEduUsrCertId(String eduUsrCertId)
    {
        this.eduUsrCertId = eduUsrCertId;
    }
    public String getEduCertSerialId()
    {
        return eduCertSerialId;
    }
    public void setEduCertSerialId(String eduCertSerialId)
    {
        this.eduCertSerialId = eduCertSerialId;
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
	public String getRankDesc() {
		return rankDesc;
	}
	public void setRankDesc(String rankDesc) {
		this.rankDesc = rankDesc;
	}
	public String getUpsDesc() {
		return upsDesc;
	}
	public void setUpsDesc(String upsDesc) {
		this.upsDesc = upsDesc;
	}
	public String getNotiLaw() {
		return notiLaw;
	}
	public void setNotiLaw(String notiLaw) {
		this.notiLaw = notiLaw;
	}
    public String getExpDateBackup() {
        return expDateBackup;
    }
    public void setExpDateBackup(String expDateBackup) {
        this.expDateBackup = CommonUtil.convertDate(expDateBackup);
    }
	
}
