package dream.work.mng.dto;

import common.bean.BaseDTO;

/**
 * 관리검사 대상자 LOV DTO
 * @author  hyosung
 * @version $Id: LovMnginsListDTO.java,v 1.1 2016/01/18 09:12:12 hyosung Exp $
 * @since   1.0
 */
public class LovMnginsListDTO extends BaseDTO
{
    /** 회사*/
    private String comp_no           = "";
    /** 관리검사Id*/
    private String mnginslstI        ="";
    /** 관리검사명*/
    private String description      ="";
    public String getComp_no()
    {
        return comp_no;
    }
    public void setComp_no(String comp_no)
    {
        this.comp_no = comp_no;
    }
    public String getMnginslstI()
    {
        return mnginslstI;
    }
    public void setMnginslstI(String mnginslstI)
    {
        this.mnginslstI = mnginslstI;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }
}
