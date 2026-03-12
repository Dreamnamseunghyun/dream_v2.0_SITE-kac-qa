package dream.invt.list.dto;

import common.bean.BaseDTO;

/**
 * 일정 목록 dto
 * @author  kim21017
 * @version $Id: InvtSchedListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class InvtSchedListDTO extends BaseDTO
{
	/** 회사*/
    private String compNo       	="";
    /** 일정 id */
    private String invtschedId 		= "";
    /** 투자 Id*/
    private String invtListId     	="";
    
    
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
	public String getInvtschedId() {
		return invtschedId;
	}
	public void setInvtschedId(String invtschedId) {
		this.invtschedId = invtschedId;
	}
	public String getInvtListId() {
		return invtListId;
	}
	public void setInvtListId(String invtListId) {
		this.invtListId = invtListId;
	}
    
}