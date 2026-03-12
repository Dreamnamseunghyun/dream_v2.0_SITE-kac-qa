package enhance.kac.fins.rslt.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 비행검사결과 목록 DTO
 * 
 * @author gnhan
 * @version $Id: KacFInsRsltInputListDTO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since 1.0
 */
public class KacFInsRsltListDTO extends BaseDTO
{
    private String flyinsdtlId    = "";
    private String flyinshdrId    = "";
    private String tx1            = "";
    private String tx2            = "";
    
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
    public String getTx1()
    {
        return tx1;
    }
    public void setTx1(String tx1)
    {
        this.tx1 = CommonUtil.convertMoney(tx1);
    }
    public String getTx2()
    {
        return tx2;
    }
    public void setTx2(String tx2)
    {
        this.tx2 = CommonUtil.convertMoney(tx2);
    }
}
