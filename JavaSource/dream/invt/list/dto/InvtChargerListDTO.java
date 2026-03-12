package dream.invt.list.dto;

import common.bean.BaseDTO;

/**
 * 감독관 목록 dto
 * @author  kim21017
 * @version $Id: InvtChargerListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class InvtChargerListDTO extends BaseDTO
{
	/** 회사*/
    private String compNo       	="";
    /** 투자감독관 id */
    private String invtchargerId 	= "";
    /** 투자 Id*/
    private String invtlistId     	="";
    
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
	public String getInvtchargerId() {
		return invtchargerId;
	}
	public void setInvtchargerId(String invtchargerId) {
		this.invtchargerId = invtchargerId;
	}
	public String getInvtlistId() {
		return invtlistId;
	}
	public void setInvtlistId(String invtlistId) {
		this.invtlistId = invtlistId;
	}
    
}