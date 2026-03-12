package dream.org.wrkgrp.service.spring;

import java.util.List;

import common.bean.User;
import dream.org.wrkgrp.dao.OrgWrkgrpListDAO;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;
import dream.org.wrkgrp.service.OrgWrkgrpListService;

/**
 * 작업그룹 - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="orgWrkgrpListServiceTarget"
 * @spring.txbn id="orgWrkgrpListService"
 * @spring.property name="orgWrkgrpListDAO" ref="orgWrkgrpListDAO"
 */
public class OrgWrkgrpListServiceImpl implements OrgWrkgrpListService
{
    private OrgWrkgrpListDAO orgWrkgrpListDAO = null;
    /** DAO*/
    public OrgWrkgrpListDAO getOrgWrkgrpListDAO() 
    {
		return orgWrkgrpListDAO;
	}
    public void setOrgWrkgrpListDAO(OrgWrkgrpListDAO orgWrkgrpListDAO) 
	{
		this.orgWrkgrpListDAO = orgWrkgrpListDAO;
	}
	//find
	public List findWkCtrList(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user)
	{      
	    return orgWrkgrpListDAO.findWkCtrList(orgWrkgrpCommonDTO, user);
	}
	//total
	public String findTotalCount(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user)
    {
        return orgWrkgrpListDAO.findTotalCount(orgWrkgrpCommonDTO, user);
    }
	

	public int deleteList(String compNo, String[] deleteRows) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + orgWrkgrpListDAO.deleteWkCtr(compNo, id);
            }
        
        return result;
	}
}

