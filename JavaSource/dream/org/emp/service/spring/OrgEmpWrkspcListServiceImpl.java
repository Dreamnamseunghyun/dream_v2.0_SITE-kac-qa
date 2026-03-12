package dream.org.emp.service.spring;

import java.util.List;

import common.bean.User;
import dream.org.emp.dao.OrgEmpWrkspcListDAO;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;
import dream.org.emp.service.OrgEmpWrkspcListService;

/**
 * 사원별전문분야item 목록 serviceimpl
 * @author hyosung
 * @version $Id: PartAdjStkTakeListServiceImpl.java,v 1.0 2015/12/02 09:12:51 hyosung Exp $
 * @since 1.0
 * 
 * @spring.bean id="orgEmpWrkspcListServiceTarget"
 * @spring.txbn id="orgEmpWrkspcListService"
 * @spring.property name="orgEmpWrkspcListDAO" ref="orgEmpWrkspcListDAO"
 */
public class OrgEmpWrkspcListServiceImpl implements OrgEmpWrkspcListService
{
    private OrgEmpWrkspcListDAO orgEmpWrkspcListDAO = null;

    public OrgEmpWrkspcListDAO getOrgEmpWrkspcListDAO() {
		return orgEmpWrkspcListDAO;
	}
	public void setOrgEmpWrkspcListDAO(OrgEmpWrkspcListDAO orgEmpWrkspcListDAO) {
		this.orgEmpWrkspcListDAO = orgEmpWrkspcListDAO;
	}
	
	public List findList(MaEmpCommonDTO maEmpCommonDTO, OrgEmpWrkspcListDTO orgEmpWrkspcListDTO ,User user)
    {      
        return orgEmpWrkspcListDAO.findList(maEmpCommonDTO,orgEmpWrkspcListDTO, user);
    }
	
	public int deleteList(String[] deleteRows , String[] deleteRowsExt) throws Exception{
        int result = 0;
        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + orgEmpWrkspcListDAO.deleteList(deleteRows[i], deleteRowsExt[i] );
        }
        
        return result;
    }
	
	public String findTotalCount(MaEmpCommonDTO maEmpCommonDTO, OrgEmpWrkspcListDTO orgEmpWrkspcListDTO ,User user)
    {
        return orgEmpWrkspcListDAO.findTotalCount(maEmpCommonDTO,orgEmpWrkspcListDTO, user);
    }
}

