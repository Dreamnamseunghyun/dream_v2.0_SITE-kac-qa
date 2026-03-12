package dream.mgr.user.service.spring;

import common.bean.User;
import dream.mgr.user.dao.MaUserDetailDAO;
import dream.mgr.user.dto.MaUserCommonDTO;
import dream.mgr.user.dto.MaUserDetailDTO;
import dream.mgr.user.service.MaUserDetailService;

/**
 * 사용자 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maUserDetailServiceTarget"
 * @spring.txbn id="maUserDetailService"
 * @spring.property name="maUserDetailDAO" ref="maUserDetailDAO"
 */
public class MaUserDetailServiceImpl implements MaUserDetailService
{
    private MaUserDetailDAO maUserDetailDAO = null;
    
    public MaUserDetailDAO getMaUserDetailDAO() 
    {
		return maUserDetailDAO;
	}

	public void setMaUserDetailDAO(MaUserDetailDAO maUserDetailDAO) 
	{
		this.maUserDetailDAO = maUserDetailDAO;
	}

	public MaUserDetailDTO findDetail(MaUserCommonDTO maUserCommonDTO, User loginUser)throws Exception
    {
        return maUserDetailDAO.findDetail(maUserCommonDTO, loginUser);
    }
    
	public int insertDetail(MaUserDetailDTO maUserDetailDTO, User loginUser) throws Exception
    {        
        return maUserDetailDAO.insertDetail(maUserDetailDTO, loginUser);
    }
	
	public int updateDetail(MaUserDetailDTO maUserDetailDTO, User loginUser) throws Exception
    {        
        return maUserDetailDAO.updateDetail(maUserDetailDTO, loginUser);
    }
	
	public String validUserNo(MaUserDetailDTO maUserDetailDTO, User loginUser) throws Exception
    {
        return maUserDetailDAO.validUserNo(maUserDetailDTO, loginUser);
    }
}
