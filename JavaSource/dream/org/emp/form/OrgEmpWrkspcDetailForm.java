package dream.org.emp.form;

import common.struts.BaseForm;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcDetailDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;

/**
 * 사원별전문분야item
 * @author  kim2107
 * @version $Id: PartAdjStkTakeDetailForm.java,v 1.0 2015/12/04 09:09:54 kim2107 Exp $
 * @since   1.0
 *
 * @struts.form name="orgEmpWrkspcDetailForm"
 */
public class OrgEmpWrkspcDetailForm extends BaseForm
{    
    //===============================================================
    /** 사원별전문분야 - 공통 DTO */
    private MaEmpCommonDTO maEmpCommonDTO = new MaEmpCommonDTO();
	/** 사원별전문분야item  DTO  */
    private OrgEmpWrkspcListDTO orgEmpWrkspcListDTO = new OrgEmpWrkspcListDTO();
	/** 사원별전문분야item  Detail DTO  */
    private OrgEmpWrkspcDetailDTO orgEmpWrkspcDetailDTO = new OrgEmpWrkspcDetailDTO();

	public OrgEmpWrkspcListDTO getOrgEmpWrkspcListDTO() {
		return orgEmpWrkspcListDTO;
	}
	public void setOrgEmpWrkspcListDTO(OrgEmpWrkspcListDTO orgEmpWrkspcListDTO) {
		this.orgEmpWrkspcListDTO = orgEmpWrkspcListDTO;
	}
	public OrgEmpWrkspcDetailDTO getOrgEmpWrkspcDetailDTO() {
		return orgEmpWrkspcDetailDTO;
	}
	public void setOrgEmpWrkspcDetailDTO(OrgEmpWrkspcDetailDTO orgEmpWrkspcDetailDTO) {
		this.orgEmpWrkspcDetailDTO = orgEmpWrkspcDetailDTO;
	}
	public MaEmpCommonDTO getMaEmpCommonDTO() {
		return maEmpCommonDTO;
	}
	public void setMaEmpCommonDTO(MaEmpCommonDTO maEmpCommonDTO) {
		this.maEmpCommonDTO = maEmpCommonDTO;
	}
	
}