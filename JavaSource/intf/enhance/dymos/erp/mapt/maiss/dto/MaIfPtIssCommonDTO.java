package intf.enhance.dymos.erp.mapt.maiss.dto;

import common.bean.BaseDTO;

/**
 * 공통 DTO
 * @author  
 * @version $Id: $
 * @since   1.0
 * 
 */
public class MaIfPtIssCommonDTO extends BaseDTO
{
    /** 출고내역ID */
	private String erpisssndId     = "";
	/** 전기일 From */
	private String budatFrom   = "";
	/** 전기일 To */
	private String budatTo     = "";
	
    public String getBudatFrom()
    {
        return budatFrom;
    }

    public void setBudatFrom(String budatFrom)
    {
        this.budatFrom = budatFrom;
    }

    public String getBudatTo()
    {
        return budatTo;
    }

    public void setBudatTo(String budatTo)
    {
        this.budatTo = budatTo;
    }

    public String getErpisssndId()
    {
        return erpisssndId;
    }

    public void setErpisssndId(String erpisssndId)
    {
        this.erpisssndId = erpisssndId;
    }
}
