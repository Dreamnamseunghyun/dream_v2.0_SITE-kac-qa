package dream.part.iss.wo.dto;

import common.bean.BaseDTO;

/**
 * 시리얼 팝업 DTO
 * @author  hyosung
 * @version $Id: LovSerialListDTO.java,v 1.1 2016/01/18 09:12:12 hyosung Exp $
 * @since   1.0
 */
public class LovSerialListDTO extends BaseDTO
{
    private String serialNo     ="";
   
    private String equipId      ="";
    private String partDesc     ="";
    
    private String wcodeId		= "";
    
    private String wcodeDesc	= "";
    
    private String partGrade	= "";
    
    private String pratGradeDesc	= "";

    
    
    public String getWcodeId() {
		return wcodeId;
	}

	public void setWcodeId(String wcodeId) {
		this.wcodeId = wcodeId;
	}

	public String getWcodeDesc() {
		return wcodeDesc;
	}

	public void setWcodeDesc(String wcodeDesc) {
		this.wcodeDesc = wcodeDesc;
	}

	public String getPartGrade() {
		return partGrade;
	}

	public void setPartGrade(String partGrade) {
		this.partGrade = partGrade;
	}

	public String getPratGradeDesc() {
		return pratGradeDesc;
	}

	public void setPratGradeDesc(String pratGradeDesc) {
		this.pratGradeDesc = pratGradeDesc;
	}

	public String getSerialNo()
    {
        return serialNo;
    }

    public void setSerialNo(String serialNo)
    {
        this.serialNo = serialNo;
    }

    public String getPartDesc()
    {
        return partDesc;
    }

    public void setPartDesc(String partDesc)
    {
        this.partDesc = partDesc;
    }

    public String getEquipId()
    {
        return equipId;
    }

    public void setEquipId(String equipId)
    {
        this.equipId = equipId;
    }

    
    
    
}
