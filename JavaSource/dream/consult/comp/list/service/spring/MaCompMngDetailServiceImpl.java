package dream.consult.comp.list.service.spring;

import common.bean.User;
import dream.consult.comp.list.dao.MaCompMngDetailDAO;
import dream.consult.comp.list.dto.MaCompMngCommonDTO;
import dream.consult.comp.list.dto.MaCompMngDetailDTO;
import dream.consult.comp.list.service.MaCompMngDetailService;

/**
 * 회사설정 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaCompMngDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maCompMngDetailServiceTarget"
 * @spring.txbn id="maCompMngDetailService"
 * @spring.property name="maCompMngDetailDAO" ref="maCompMngDetailDAO"
 */
public class MaCompMngDetailServiceImpl implements MaCompMngDetailService
{
    private MaCompMngDetailDAO maCompMngDetailDAO = null;
    
    public MaCompMngDetailDAO getMaCompMngDetailDAO() {
		return maCompMngDetailDAO;
	}

	public void setMaCompMngDetailDAO(MaCompMngDetailDAO maCompMngDetailDAO) {
		this.maCompMngDetailDAO = maCompMngDetailDAO;
	}

	public MaCompMngDetailDTO findDetail(MaCompMngCommonDTO maCompMngCommonDTO,User user)throws Exception
    {
        return maCompMngDetailDAO.findDetail(maCompMngCommonDTO,user);
    }
    
	public int insertDetail(MaCompMngDetailDTO maCompMngDetailDTO, User user) throws Exception
    {        
        return maCompMngDetailDAO.insertDetail(maCompMngDetailDTO, user);
    }
	
	public int updateDetail(MaCompMngDetailDTO maCompMngDetailDTO, User user) throws Exception
    {        
        return maCompMngDetailDAO.updateDetail(maCompMngDetailDTO, user);
    }
}
