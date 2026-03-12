package dream.work.mng.dto;

import common.bean.BaseDTO;

/**
 * 수범사례 목록 dto
 * @author  kim21017
 * @version $Id: WorkMngBestListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkMngBestListDTO extends BaseDTO
{
    /** 회사*/
    private String compNo       =   "";
    /** 지적사항 id */
    private String mnginsbestId   =   "";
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
    public String getMnginsbestId()
    {
        return mnginsbestId;
    }
    public void setMnginsbestId(String mnginsbestId)
    {
        this.mnginsbestId = mnginsbestId;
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