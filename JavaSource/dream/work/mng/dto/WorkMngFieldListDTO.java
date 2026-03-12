package dream.work.mng.dto;

import common.bean.BaseDTO;

/**
 * 현장 목록 dto
 * @author  kim21017
 * @version $Id: WorkMngFieldListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkMngFieldListDTO extends BaseDTO
{
	/** 공통Id*/
    private String mnginslstId              ="";
    /** 공통no*/
    private String mnginslstNo              ="";
    /** 필드Id*/
    private String mnginsfieldId            ="";
    public String getMnginslstId()
    {
        return mnginslstId;
    }
    public void setMnginslstId(String mnginslstId)
    {
        this.mnginslstId = mnginslstId;
    }
    public String getMnginslstNo()
    {
        return mnginslstNo;
    }
    public void setMnginslstNo(String mnginslstNo)
    {
        this.mnginslstNo = mnginslstNo;
    }
    public String getMnginsfieldId()
    {
        return mnginsfieldId;
    }
    public void setMnginsfieldId(String mnginsfieldId)
    {
        this.mnginsfieldId = mnginsfieldId;
    }
    
}