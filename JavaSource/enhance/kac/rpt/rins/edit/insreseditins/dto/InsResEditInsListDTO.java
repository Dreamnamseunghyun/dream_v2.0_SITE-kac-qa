package enhance.kac.rpt.rins.edit.insreseditins.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

public class InsResEditInsListDTO extends BaseDTO
{
    private String zpminslistId         = "";
    
    private String zpminspointId        = "";
    
    private String pmId                 = "";
    
    private String pmpointId            = "";
    
    private String pminslistId          = "";
    
    private String checkPoint           = "";
    
    private String checkType            = "";
    
    private String insResultId          = "";
    private String insResult            = "";
    
    private String insValue             = "";

    private String insReason            = "";
    
    private String checkMin             = "";
    
    private String checkBasisVal        = "";
    
    private String checkMax             = "";
    
    private String uom                  = "";
    
    private String param                = "";
    
    private String pminsPointId         = "";

    public String getZpminslistId()
    {
        return zpminslistId;
    }

    public void setZpminslistId(String zpminslistId)
    {
        this.zpminslistId = zpminslistId;
    }

    public String getZpminspointId()
    {
        return zpminspointId;
    }

    public void setZpminspointId(String zpminspointId)
    {
        this.zpminspointId = zpminspointId;
    }

    public String getPmId()
    {
        return pmId;
    }

    public void setPmId(String pmId)
    {
        this.pmId = pmId;
    }

    public String getPmpointId()
    {
        return pmpointId;
    }

    public void setPmpointId(String pmpointId)
    {
        this.pmpointId = pmpointId;
    }

    public String getPminslistId()
    {
        return pminslistId;
    }

    public void setPminslistId(String pminslistId)
    {
        this.pminslistId = pminslistId;
    }

    public String getCheckPoint()
    {
        return checkPoint;
    }

    public void setCheckPoint(String checkPoint)
    {
        this.checkPoint = checkPoint;
    }

    public String getCheckType()
    {
        return checkType;
    }

    public void setCheckType(String checkType)
    {
        this.checkType = checkType;
    }

    public String getInsResultId()
    {
        return insResultId;
    }

    public void setInsResultId(String insResultId)
    {
        this.insResultId = insResultId;
    }

    public String getInsResult()
    {
        return insResult;
    }

    public void setInsResult(String insResult)
    {
        this.insResult = insResult;
    }

    public String getInsValue()
    {
        return insValue;
    }

    public void setInsValue(String insValue)
    {
        this.insValue = CommonUtil.convertMoney(insValue);
    }

    public String getInsReason()
    {
        return insReason;
    }

    public void setInsReason(String insReason)
    {
        this.insReason = insReason;
    }

    public String getCheckMin()
    {
        return checkMin;
    }

    public void setCheckMin(String checkMin)
    {
        this.checkMin = checkMin;
    }

    public String getCheckBasisVal()
    {
        return checkBasisVal;
    }

    public void setCheckBasisVal(String checkBasisVal)
    {
        this.checkBasisVal = checkBasisVal;
    }

    public String getCheckMax()
    {
        return checkMax;
    }

    public void setCheckMax(String checkMax)
    {
        this.checkMax = checkMax;
    }

    public String getUom()
    {
        return uom;
    }

    public void setUom(String uom)
    {
        this.uom = uom;
    }

    public String getParam()
    {
        return param;
    }

    public void setParam(String param)
    {
        this.param = param;
    }

	public String getPminsPointId() {
		return pminsPointId;
	}

	public void setPminsPointId(String pminsPointId) {
		this.pminsPointId = pminsPointId;
	}

}
