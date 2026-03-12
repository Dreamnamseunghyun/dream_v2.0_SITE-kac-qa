package dream.consult.program.page.dto;

import common.bean.BaseDTO;

/**
 * 화면 공통 DTO
 * @author  jung7126
 * @version $Id: MaGrdMngCommonDTO.java,v 1.0 2015/12/02 09:13:08 jung7126 Exp $
 * @since   1.0
 * 
 */
public class MaGrdMngCommonDTO extends BaseDTO
{
	/** 화면 Grid ID */
	private String pgGridId   			= "";
	/** 리스트 ID */
	private String gridObjId 			= "";
	/** 화면 명 */
	private String pageDesc 			= "";
	
	private String pgGridColId          = "";
	
	private String fileName             = "";
    
	
    public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getPgGridColId()
    {
        return pgGridColId;
    }
    public void setPgGridColId(String pgGridColId)
    {
        this.pgGridColId = pgGridColId;
    }
    public String getPgGridId()
    {
        return pgGridId;
    }
    public void setPgGridId(String pgGridId)
    {
        this.pgGridId = pgGridId;
    }
    public String getGridObjId()
    {
        return gridObjId;
    }
    public void setGridObjId(String gridObjId)
    {
        this.gridObjId = gridObjId;
    }
    public String getPageDesc()
    {
        return pageDesc;
    }
    public void setPageDesc(String pageDesc)
    {
        this.pageDesc = pageDesc;
    }
}
