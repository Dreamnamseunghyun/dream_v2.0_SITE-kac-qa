package dream.work.mng.dto;

import common.bean.BaseDTO;

/**
 * 지적사항 목록 dto
 * @author  kim21017
 * @version $Id: WorkMngErListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkMngErListDTO extends BaseDTO
{
	/** 회사*/
    private String compNo       =   "";
    /** 지적사항 id */
    private String mnginserId 	=   "";
    /** 관리검사Id*/
    private String mnginslstId  =   "";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getMnginserId()
    {
        return mnginserId;
    }
    public void setMnginserId(String mnginserId)
    {
        this.mnginserId = mnginserId;
    }
    public String getMnginslstId()
    {
        return mnginslstId;
    }
    public void setMnginslstId(String mnginslstId)
    {
        this.mnginslstId = mnginslstId;
    }
}