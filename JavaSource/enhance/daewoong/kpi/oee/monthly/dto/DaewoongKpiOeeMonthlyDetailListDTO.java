package enhance.daewoong.kpi.oee.monthly.dto;

import common.bean.BaseDTO;

/**
 * 설비효율(월별) 상세 dto
 * @author  ghlee
 * @version $Id:$
 * @since   1.0
 */
public class DaewoongKpiOeeMonthlyDetailListDTO extends BaseDTO
{
    /** 공장코드 */
    private String plantcd  = "";
	/** 공장명 */
	private String plantnm 	= "";
	/** 부서코드 */
    private String deptcd   = "";
	/** 부서명 */
	private String deptnm   = "";
	/** 파트코드 */
    private String partcd   = "";
	/** 파트명 */
	private String partnm   = "";
	/** 설비코드 */
    private String eqpcd   = "";
	/** 설비명 */
	private String eqpnm   = "";
	/** 부하가동율 */
	private String rateOfLoadOp   = "";
	/** 시간가동율 */
	private String availability   = "";
	/** 성능가동율 */
	private String productivity   = "";
	
    public String getPlantcd()
    {
        return plantcd;
    }
    public void setPlantcd(String plantcd)
    {
        this.plantcd = plantcd;
    }
    public String getPlantnm()
    {
        return plantnm;
    }
    public void setPlantnm(String plantnm)
    {
        this.plantnm = plantnm;
    }
    public String getDeptcd()
    {
        return deptcd;
    }
    public void setDeptcd(String deptcd)
    {
        this.deptcd = deptcd;
    }
    public String getDeptnm()
    {
        return deptnm;
    }
    public void setDeptnm(String deptnm)
    {
        this.deptnm = deptnm;
    }
    public String getPartcd()
    {
        return partcd;
    }
    public void setPartcd(String partcd)
    {
        this.partcd = partcd;
    }
    public String getPartnm()
    {
        return partnm;
    }
    public void setPartnm(String partnm)
    {
        this.partnm = partnm;
    }
    public String getEqpcd()
    {
        return eqpcd;
    }
    public void setEqpcd(String eqpcd)
    {
        this.eqpcd = eqpcd;
    }
    public String getEqpnm()
    {
        return eqpnm;
    }
    public void setEqpnm(String eqpnm)
    {
        this.eqpnm = eqpnm;
    }
    public String getRateOfLoadOp()
    {
        return rateOfLoadOp;
    }
    public void setRateOfLoadOp(String rateOfLoadOp)
    {
        this.rateOfLoadOp = rateOfLoadOp;
    }
    public String getAvailability()
    {
        return availability;
    }
    public void setAvailability(String availability)
    {
        this.availability = availability;
    }
    public String getProductivity()
    {
        return productivity;
    }
    public void setProductivity(String productivity)
    {
        this.productivity = productivity;
    }
}