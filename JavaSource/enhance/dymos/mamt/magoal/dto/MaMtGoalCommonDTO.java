package enhance.dymos.mamt.magoal.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaMtGoalCommonDTO extends BaseDTO
{
    /** 일별라인가동ID */
    private String mtpointId = "";
    /** 년월 시작 */
    private String startYyyymm  = "";
    /** 년월 끝 */
    private String endYyyymm    = "";
    /** 공장구분 */
    private String plant = "";
    /** 공장구분명 */
    private String plantDesc    = "";
    
    
    /** 회사코드 */
    private String compNo                   = "";
    /** 월별예산계획코드 */
    private String bgtPlanId				= "";
    /** 계정코드 */
    private String accountNo				= "";
    /** 계정명 */
    private String accountDesc				= "";
    /** 년월 */
    private String yyyymm   				= "";
    /** 월별부서별예산계획 ID */
    private String bgtDeptPlanId			= "";
    /** 부서코드 */
    private String deptId					= "";
    
    
	public String getMtpointId()
    {
        return mtpointId;
    }
    public void setMtpointId(String mtpointId)
    {
        this.mtpointId = mtpointId;
    }
    public String getStartYyyymm()
    {
        return startYyyymm;
    }
    public void setStartYyyymm(String startYyyymm)
    {
        this.startYyyymm = CommonUtil.convertDate(startYyyymm);
    }
    public String getEndYyyymm()
    {
        return endYyyymm;
    }
    public void setEndYyyymm(String endYyyymm)
    {
        this.endYyyymm = CommonUtil.convertDate(endYyyymm);
    }
    public String getPlant()
    {
        return plant;
    }
    public void setPlant(String plant)
    {
        this.plant = plant;
    }
    public String getPlantDesc()
    {
        return plantDesc;
    }
    public void setPlantDesc(String plantDesc)
    {
        this.plantDesc = plantDesc;
    }
    public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getBgtDeptPlanId() {
		return bgtDeptPlanId;
	}
	public void setBgtDeptPlanId(String bgtDeptPlanId) {
		this.bgtDeptPlanId = bgtDeptPlanId;
	}
	public String getCompNo() {
		return compNo;
	}
	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}
	public String getBgtPlanId() {
		return bgtPlanId;
	}
	public void setBgtPlanId(String bgtPlanId) {
		this.bgtPlanId = bgtPlanId;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getAccountDesc() {
		return accountDesc;
	}
	public void setAccountDesc(String accountDesc) {
		this.accountDesc = accountDesc;
	}
	public String getYyyymm() {
		return yyyymm;
	}
	public void setYyyymm(String yyyymm) {
		this.yyyymm = CommonUtil.convertDate(yyyymm);
	}


}
