package dream.org.wrkgrp.service.spring;

import common.bean.User;
import dream.org.wrkgrp.dao.OrgWrkgrpDetailDAO;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;
import dream.org.wrkgrp.dto.OrgWrkgrpDetailDTO;
import dream.org.wrkgrp.service.OrgWrkgrpDetailService;

/**
 * 작업그룹 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="orgWrkgrpDetailServiceTarget"
 * @spring.txbn id="orgWrkgrpDetailService"
 * @spring.property name="orgWrkgrpDetailDAO" ref="orgWrkgrpDetailDAO"
 */
public class OrgWrkgrpDetailServiceImpl implements OrgWrkgrpDetailService
{
    private OrgWrkgrpDetailDAO orgWrkgrpDetailDAO = null;
    
    public OrgWrkgrpDetailDAO getOrgWrkgrpDetailDAO() {
		return orgWrkgrpDetailDAO;
	}
    public void setOrgWrkgrpDetailDAO(OrgWrkgrpDetailDAO orgWrkgrpDetailDAO) {
		this.orgWrkgrpDetailDAO = orgWrkgrpDetailDAO;
	}

	public OrgWrkgrpDetailDTO findDetail(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user)throws Exception
    {
        return orgWrkgrpDetailDAO.findDetail(orgWrkgrpCommonDTO, user);
    }
    
	public int insertDetail(OrgWrkgrpDetailDTO orgWrkgrpDetailDTO) throws Exception
    {        
        return orgWrkgrpDetailDAO.insertDetail(orgWrkgrpDetailDTO);
    }
	
	public int updateDetail(OrgWrkgrpDetailDTO orgWrkgrpDetailDTO) throws Exception
    {        
        return orgWrkgrpDetailDAO.updateDetail(orgWrkgrpDetailDTO);
    }
}
