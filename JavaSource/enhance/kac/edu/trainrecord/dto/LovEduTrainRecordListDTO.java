package enhance.kac.edu.trainrecord.dto;

import common.bean.BaseDTO;

/**
 * LOV 개인자격증 및 근무이력 dto
 * @author  hyosung
 * @version $Id: LovEduTrainRecordListDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class LovEduTrainRecordListDTO extends BaseDTO
{
    /** 사원 ID */
    private String empId            = "";
    /** 사원명 */
    private String empName          = "";
    /** 시설종류 ID */
    private String eqCtgId          = "";
    /** 시설종류명 */
    private String eqCtgDesc        = "";
    /** 자격증 ID */
    private String eduCertId        = "";
    /** 자격증명 */
    private String eduCertDesc      = "";
    /** 부서 ID */
    private String deptId           = "";
    /** 부서명 */
    private String deptDesc         = "";
    /** 작업그룹ID */
    private String wrkGroup			= "";
    /** 작업그룹명 */
    private String wrkGroupDesc		= "";	
    /** 선택된 empId */
    private String selectEmpId      = "";
    
    public String getEmpId()
    {
        return empId;
    }
    public void setEmpId(String empId)
    {
        this.empId = empId;
    }
    public String getEmpName()
    {
        return empName;
    }
    public void setEmpName(String empName)
    {
        this.empName = empName;
    }
    public String getEqCtgId()
    {
        return eqCtgId;
    }
    public void setEqCtgId(String eqCtgId)
    {
        this.eqCtgId = eqCtgId;
    }
    public String getEqCtgDesc()
    {
        return eqCtgDesc;
    }
    public void setEqCtgDesc(String eqCtgDesc)
    {
        this.eqCtgDesc = eqCtgDesc;
    }
    public String getEduCertId()
    {
        return eduCertId;
    }
    public void setEduCertId(String eduCertId)
    {
        this.eduCertId = eduCertId;
    }
    public String getEduCertDesc()
    {
        return eduCertDesc;
    }
    public void setEduCertDesc(String eduCertDesc)
    {
        this.eduCertDesc = eduCertDesc;
    }
    public String getDeptId()
    {
        return deptId;
    }
    public void setDeptId(String deptId)
    {
        this.deptId = deptId;
    }
    public String getDeptDesc()
    {
        return deptDesc;
    }
    public void setDeptDesc(String deptDesc)
    {
        this.deptDesc = deptDesc;
    }
    public String getSelectEmpId()
    {
        return selectEmpId;
    }
    public void setSelectEmpId(String selectEmpId)
    {
        this.selectEmpId = selectEmpId;
    }
	public String getWrkGroup() {
		return wrkGroup;
	}
	public void setWrkGroup(String wrkGroup) {
		this.wrkGroup = wrkGroup;
	}
	public String getWrkGroupDesc() {
		return wrkGroupDesc;
	}
	public void setWrkGroupDesc(String wrkGroupDesc) {
		this.wrkGroupDesc = wrkGroupDesc;
	}
}
