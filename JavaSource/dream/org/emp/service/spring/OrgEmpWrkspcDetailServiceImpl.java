package dream.org.emp.service.spring;

import common.bean.User;
import dream.org.emp.dao.OrgEmpWrkspcDetailDAO;
import dream.org.emp.dto.OrgEmpWrkspcDetailDTO;
import dream.org.emp.dto.OrgEmpWrkspcDetailDTO;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;
import dream.org.emp.service.OrgEmpWrkspcDetailService;

/**
 * 사원별전문분야item - 상세
 * @author kim2107
 * @version $Id: PartAdjStkTakeDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="orgEmpWrkspcDetailServiceTarget"
 * @spring.txbn id="orgEmpWrkspcDetailService"
 * @spring.property name="orgEmpWrkspcDetailDAO" ref="orgEmpWrkspcDetailDAO"
 */
public class OrgEmpWrkspcDetailServiceImpl implements OrgEmpWrkspcDetailService
{
    private OrgEmpWrkspcDetailDAO orgEmpWrkspcDetailDAO = null;
    
    public OrgEmpWrkspcDetailDAO getOrgEmpWrkspcDetailDAO() {
		return orgEmpWrkspcDetailDAO;
	}

	public void setOrgEmpWrkspcDetailDAO(OrgEmpWrkspcDetailDAO orgEmpWrkspcDetailDAO) {
		this.orgEmpWrkspcDetailDAO = orgEmpWrkspcDetailDAO;
	}

	public OrgEmpWrkspcDetailDTO findDetail(OrgEmpWrkspcListDTO orgEmpWrkspcListDTO, MaEmpCommonDTO maEmpCommonDTO, User user)throws Exception
    {
        return orgEmpWrkspcDetailDAO.findDetail(orgEmpWrkspcListDTO, maEmpCommonDTO, user);
    }
    
	public int updateDetail(OrgEmpWrkspcDetailDTO orgEmpWrkspcDetailDTO, MaEmpCommonDTO maEmpCommonDTO) throws Exception
    {        
		
        return orgEmpWrkspcDetailDAO.updateDetail(orgEmpWrkspcDetailDTO, maEmpCommonDTO);
    }
	
}
