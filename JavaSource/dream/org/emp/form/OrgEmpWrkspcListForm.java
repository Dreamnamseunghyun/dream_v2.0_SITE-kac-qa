package dream.org.emp.form;

import common.struts.BaseForm;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;

/**
 * 사원별전문분야item- 목록
 * @author  hyosung
 * @version $Id: PartAdjStkTakeListForm.java,v 1.0 2015/12/01 09:13:09 hyosung Exp $
 * @since   1.0
 *
 * @struts.form name="orgEmpWrkspcListForm"
 */
public class OrgEmpWrkspcListForm extends BaseForm
{    
    //===============================================================
    /** 사원별전문분야 공통 */
    private MaEmpCommonDTO maEmpCommonDTO = new MaEmpCommonDTO();
    /** 사원별전문분야item  */
    private OrgEmpWrkspcListDTO orgEmpWrkspcListDTO = new OrgEmpWrkspcListDTO();
    
	public MaEmpCommonDTO getMaEmpCommonDTO() {
		return maEmpCommonDTO;
	}

	public void setMaEmpCommonDTO(MaEmpCommonDTO maEmpCommonDTO) {
		this.maEmpCommonDTO = maEmpCommonDTO;
	}

	public OrgEmpWrkspcListDTO getOrgEmpWrkspcListDTO() {
		return orgEmpWrkspcListDTO;
	}

	public void setOrgEmpWrkspcListDTO(OrgEmpWrkspcListDTO orgEmpWrkspcListDTO) {
		this.orgEmpWrkspcListDTO = orgEmpWrkspcListDTO;
	}
}
