package dream.work.mng.dto;

import common.bean.BaseDTO;

/**
 * 성능검사 목록 dto
 * @author  kim21017
 * @version $Id: WorkMngPerListDTO.java,v 1.1 2015/12/04 09:10:45 kim21017 Exp $
 * @since   1.0
 */
public class WorkMngPerListDTO extends BaseDTO
{
    /** 회사*/
    private String compNo           =   "";
    /** 성능검사 id */
    private String mnginsequipId   =   "";
    /** 관리검사Id*/
    private String mnginslstId      =   "";
    public String getCompNo()
    {
        return compNo;
    }
    public void setCompNo(String compNo)
    {
        this.compNo = compNo;
    }
    public String getMnginsequipId()
    {
        return mnginsequipId;
    }
    public void setMnginsequipId(String mnginsequipId)
    {
        this.mnginsequipId = mnginsequipId;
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