package dream.part.stk.dto;

import common.bean.BaseDTO;

/**
 * LOV교육과정  dto
 * @author  hyosung
 * @version $Id: LovChargListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovChargListDTO extends BaseDTO
{
    /**회사NO */
    private String compNo                       ="";
    /** partId*/
    private String partId                       ="";
    /** partNo*/
    private String partNo                       ="";
    
    private String partDesc						= "";
    /** wCodeId*/
    private String wcodeId                      ="";
    /** wCodeName*/
    private String description                  ="";
    /** charg*/
    private String charg                        ="";
    
    private String wcodeDesc = "";
    
    
    public String getPartDesc() {
		return partDesc;
	}
	public void setPartDesc(String partDesc) {
		this.partDesc = partDesc;
	}


	public String getWcodeDesc() {
		return wcodeDesc;
	}
	public void setWcodeDesc(String wcodeDesc) {
		this.wcodeDesc = wcodeDesc;
	}
	public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getPartId()
    {
        return partId;
    }
    public void setPartId(String partId)
    {
        this.partId = partId;
    }
    public String getPartNo()
    {
        return partNo;
    }
    public void setPartNo(String partNo)
    {
        this.partNo = partNo;
    }
    
    public String getWcodeId() {
		return wcodeId;
	}
	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}
	public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
    public String getCharg()
    {
        return charg;
    }
    public void setCharg(String charg)
    {
        this.charg = charg;
    }
    
}

