package enhance.kac.fins.rslt.dto;

import common.bean.BaseDTO;

/**
 * 비행검사결과입력 공통 DTO
 * 
 * @author gnhan
 * @version $Id: KacFInsRsltInputListDTO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since 1.0
 */
public class KacFInsRsltCommonDTO extends BaseDTO
{
    private String flyinsdtlId         = "";
    private String flyinshdrId         = "";
    
    public String getFlyinsdtlId()
    {
        return flyinsdtlId;
    }
    public void setFlyinsdtlId(String flyinsdtlId)
    {
        this.flyinsdtlId = flyinsdtlId;
    }
    public String getFlyinshdrId()
    {
        return flyinshdrId;
    }
    public void setFlyinshdrId(String flyinshdrId)
    {
        this.flyinshdrId = flyinshdrId;
    }
}
