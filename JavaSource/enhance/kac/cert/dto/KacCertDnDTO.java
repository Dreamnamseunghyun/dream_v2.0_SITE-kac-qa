package enhance.kac.cert.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 자격인증훈련고시 DTO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacCertDnDTO extends BaseDTO
{
    /* KEY */
    private String certDnId 	       = "";
    
	/** filter 고지번호 */
	private String filterCertDnNo 	   = "";
	/** filter 고지명 */
	private String filterCertDnDesc    = "";
	
	/** 고지번호 */
	private String certDnNo 	       = "";
	/** 고지명 */
	private String certDnDesc          = "";
	/** 개정일자 */
	private String revisionDate        = "";
	/** 만료일자 */
	private String expireDate          = "";
	/** 조항 */
	private String clauses             = "";
	/** 비고 */
	private String remark              = "";
	
    public String getCertDnId()
    {
        return certDnId;
    }
    public void setCertDnId(String certDnId)
    {
        this.certDnId = certDnId;
    }
    public String getFilterCertDnNo()
    {
        return filterCertDnNo;
    }
    public void setFilterCertDnNo(String filterCertDnNo)
    {
        this.filterCertDnNo = filterCertDnNo;
    }
    public String getFilterCertDnDesc()
    {
        return filterCertDnDesc;
    }
    public void setFilterCertDnDesc(String filterCertDnDesc)
    {
        this.filterCertDnDesc = filterCertDnDesc;
    }
    public String getCertDnNo()
    {
        return certDnNo;
    }
    public void setCertDnNo(String certDnNo)
    {
        this.certDnNo = certDnNo;
    }
    public String getCertDnDesc()
    {
        return certDnDesc;
    }
    public void setCertDnDesc(String certDnDesc)
    {
        this.certDnDesc = certDnDesc;
    }
    public String getRevisionDate()
    {
        return revisionDate;
    }
    public void setRevisionDate(String revisionDate)
    {
        this.revisionDate = CommonUtil.convertDate(revisionDate);
    }
    public String getExpireDate()
    {
        return expireDate;
    }
    public void setExpireDate(String expireDate)
    {
        this.expireDate = CommonUtil.convertDate(expireDate);
    }
    public String getClauses()
    {
        return clauses;
    }
    public void setClauses(String clauses)
    {
        this.clauses = clauses;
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
