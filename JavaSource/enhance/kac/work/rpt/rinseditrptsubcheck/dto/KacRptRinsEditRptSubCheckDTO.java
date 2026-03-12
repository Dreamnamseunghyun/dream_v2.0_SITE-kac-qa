package enhance.kac.work.rpt.rinseditrptsubcheck.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since   1.0
 * 
 */
public class KacRptRinsEditRptSubCheckDTO extends BaseDTO
{
	/* Key Id */
	private String zinsupdrptId            = "";
    private String zpmlinslistId		   = "";
    
    private String checkPoint              = "";
    private String checkTypeDesc           = "";
    private String pmPointRsltStatusDesc   = "";
    private String resultValue             = "";
    private String checkMin                = "";
    private String checkBasisVal           = "";
    private String checkMax                = "";
    private String uom                     = "";
    private String remark                  = "";
    private String pmPointId                  = "";
    
    
	public String getZinsupdrptId() {
		return zinsupdrptId;
	}
	public void setZinsupdrptId(String zinsupdrptId) {
		this.zinsupdrptId = zinsupdrptId;
	}
	public String getZpmlinslistId() {
		return zpmlinslistId;
	}
	public void setZpmlinslistId(String zpmlinslistId) {
		this.zpmlinslistId = zpmlinslistId;
	}
	public String getCheckPoint() {
		return checkPoint;
	}
	public void setCheckPoint(String checkPoint) {
		this.checkPoint = checkPoint;
	}
	public String getCheckTypeDesc() {
		return checkTypeDesc;
	}
	public void setCheckTypeDesc(String checkTypeDesc) {
		this.checkTypeDesc = checkTypeDesc;
	}
	public String getPmPointRsltStatusDesc() {
		return pmPointRsltStatusDesc;
	}
	public void setPmPointRsltStatusDesc(String pmPointRsltStatusDesc) {
		this.pmPointRsltStatusDesc = pmPointRsltStatusDesc;
	}
	public String getResultValue() {
		return resultValue;
	}
	public void setResultValue(String resultValue) {
		this.resultValue = resultValue;
	}
	public String getCheckMin() {
		return checkMin;
	}
	public void setCheckMin(String checkMin) {
		this.checkMin = checkMin;
	}
	public String getCheckBasisVal() {
		return checkBasisVal;
	}
	public void setCheckBasisVal(String checkBasisVal) {
		this.checkBasisVal = checkBasisVal;
	}
	public String getCheckMax() {
		return checkMax;
	}
	public void setCheckMax(String checkMax) {
		this.checkMax = checkMax;
	}
	public String getUom() {
		return uom;
	}
	public void setUom(String uom) {
		this.uom = uom;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getPmPointId() {
		return pmPointId;
	}
	public void setPmPointId(String pmPointId) {
		this.pmPointId = pmPointId;
	}
    
}
