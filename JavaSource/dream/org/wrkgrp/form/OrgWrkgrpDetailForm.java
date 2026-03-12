package dream.org.wrkgrp.form;

import common.struts.BaseForm;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;
import dream.org.wrkgrp.dto.OrgWrkgrpDetailDTO;

/**
 * 작업그룹- 상세 Form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="orgWrkgrpDetailForm"
 */
public class OrgWrkgrpDetailForm extends BaseForm
{
    //========================================================================
    /** 작업그룹 공통 */ 
    private OrgWrkgrpCommonDTO orgWrkgrpCommonDTO = new OrgWrkgrpCommonDTO();
    //========================================================================
    /** 작업그룹 상세 */
    private OrgWrkgrpDetailDTO orgWrkgrpDetailDTO = new OrgWrkgrpDetailDTO();

	public OrgWrkgrpCommonDTO getOrgWrkgrpCommonDTO() {
		return orgWrkgrpCommonDTO;
	}

	public void setOrgWrkgrpCommonDTO(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO) {
		this.orgWrkgrpCommonDTO = orgWrkgrpCommonDTO;
	}

	public OrgWrkgrpDetailDTO getOrgWrkgrpDetailDTO() {
		return orgWrkgrpDetailDTO;
	}

	public void setOrgWrkgrpDetailDTO(OrgWrkgrpDetailDTO orgWrkgrpDetailDTO) {
		this.orgWrkgrpDetailDTO = orgWrkgrpDetailDTO;
	}
}
