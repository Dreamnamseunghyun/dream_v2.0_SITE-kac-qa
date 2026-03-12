package dream.org.emp.service.spring;

import common.bean.User;
import dream.org.emp.dao.MaEmpDetailDAO;
import dream.org.emp.dto.MaEmpDetailDTO;
import dream.org.emp.service.MaEmpDetailService;

/**
 * 사원 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maEmpDetailServiceTarget"
 * @spring.txbn id="maEmpDetailService"
 * @spring.property name="maEmpDetailDAO" ref="maEmpDetailDAO"
 */
public class MaEmpDetailServiceImpl implements MaEmpDetailService
{
    private MaEmpDetailDAO maEmpDetailDAO = null;
    
    public MaEmpDetailDAO getMaEmpDetailDAO() 
    {
		return maEmpDetailDAO;
	}

	public void setMaEmpDetailDAO(MaEmpDetailDAO maEmpDetailDAO) 
	{
		this.maEmpDetailDAO = maEmpDetailDAO;
	}

	public MaEmpDetailDTO findDetail(User user, String empId)throws Exception
    {
        return maEmpDetailDAO.findDetail(user, empId);
    }
    
	public int insertDetail(MaEmpDetailDTO maEmpDetailDTO) throws Exception
    {        
	    int result=0;
	    result+=maEmpDetailDAO.insertDetail(maEmpDetailDTO);
	    result+=maEmpDetailDAO.insertWrkspcDetail(maEmpDetailDTO);
        return result;
    }
	
	public int updateDetail(MaEmpDetailDTO maEmpDetailDTO) throws Exception
    {        
        return maEmpDetailDAO.updateDetail(maEmpDetailDTO);
    }
	
	public String validEmpNo(MaEmpDetailDTO maEmpDetailDTO) throws Exception
    {
        return maEmpDetailDAO.validEmpNo(maEmpDetailDTO);
    }
}
