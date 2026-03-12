package enhance.kac.fins.rslt.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 비행검사결과입력 목록 DTO
 * 
 * @author gnhan
 * @version $Id: KacFInsRsltInputDetailDTO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since 1.0
 */
public class KacFInsRsltInputDetailDTO extends BaseDTO
{
    private String flyinshdrId       = "";
    private String insDate           = "";
    private String flyinsTypeId      = "";
    private String flyinsTypeDesc    = "";
    private String equipId           = "";
    private String itemNoDesc        = "";
    private String remark            = "";
    private String crtBydesc         = "";
    private String crtDate           = "";
    private String updByDesc         = "";
    private String updDate           = "";
    
    public String getFlyinshdrId()
    {
        return flyinshdrId;
    }
    public void setFlyinshdrId(String flyinshdrId)
    {
        this.flyinshdrId = flyinshdrId;
    }
    public String getInsDate()
    {
        return insDate;
    }
    public void setInsDate(String insDate)
    {
        this.insDate = CommonUtil.convertDate(insDate);
    }
    public String getFlyinsTypeId()
    {
        return flyinsTypeId;
    }
    public void setFlyinsTypeId(String flyinsTypeId)
    {
        this.flyinsTypeId = flyinsTypeId;
    }
    public String getFlyinsTypeDesc()
    {
        return flyinsTypeDesc;
    }
    public void setFlyinsTypeDesc(String flyinsTypeDesc)
    {
        this.flyinsTypeDesc = flyinsTypeDesc;
    }
    public String getEquipId()
    {
        return equipId;
    }
    public void setEquipId(String equipId)
    {
        this.equipId = equipId;
    }
    public String getItemNoDesc()
    {
        return itemNoDesc;
    }
    public void setItemNoDesc(String itemNoDesc)
    {
        this.itemNoDesc = itemNoDesc;
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
    public String getCrtBydesc()
    {
        return crtBydesc;
    }
    public void setCrtBydesc(String crtBydesc)
    {
        this.crtBydesc = crtBydesc;
    }
    public String getCrtDate()
    {
        return crtDate;
    }
    public void setCrtDate(String crtDate)
    {
        this.crtDate = CommonUtil.convertDate(crtDate);
        
    }
    public String getUpdByDesc()
    {
        return updByDesc;
    }
    public void setUpdByDesc(String updByDesc)
    {
        this.updByDesc = updByDesc;
    }
    public String getUpdDate()
    {
        return updDate;
    }
    public void setUpdDate(String updDate)
    {
        this.updDate = CommonUtil.convertDate(updDate);
    }
}
