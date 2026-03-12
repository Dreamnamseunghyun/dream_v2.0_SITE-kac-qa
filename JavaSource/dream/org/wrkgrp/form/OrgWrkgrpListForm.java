package dream.org.wrkgrp.form;

import common.struts.BaseForm;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;

/**
 * 작업그룹 - 목록 form
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="orgWrkgrpListForm"
 */
public class OrgWrkgrpListForm extends BaseForm
{    
    //===============================================================
    /** 작업그룹 공통 */
    private OrgWrkgrpCommonDTO orgWrkgrpCommonDTO = new OrgWrkgrpCommonDTO();;
    
	public OrgWrkgrpCommonDTO getOrgWrkgrpCommonDTO() 
	{
		return orgWrkgrpCommonDTO;
	}

	public void setOrgWrkgrpCommonDTO(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO) 
	{
		this.orgWrkgrpCommonDTO = orgWrkgrpCommonDTO;
	}
	
}
