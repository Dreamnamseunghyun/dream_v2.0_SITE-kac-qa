package dream.part.rpt.mawopthist.service.spring;

import common.bean.User;
import dream.part.rpt.mawopthist.dao.MaWoPtHistDetailDAO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistDetailDTO;
import dream.part.rpt.mawopthist.service.MaWoPtHistDetailService;

/**
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="maWoPtHistDetailServiceTarget"
 * @spring.txbn id="maWoPtHistDetailService"
 * @spring.property name="maWoPtHistDetailDAO" ref="maWoPtHistDetailDAO"
 */
public class MaWoPtHistDetailServiceImpl implements MaWoPtHistDetailService
{
    private MaWoPtHistDetailDAO maWoPtHistDetailDAO = null;
    
    public MaWoPtHistDetailDAO getMaWoPtHistDetailDAO() 
    {
		return maWoPtHistDetailDAO;
	}

	public void setMaWoPtHistDetailDAO(MaWoPtHistDetailDAO maWoPtHistDetailDAO) 
	{
		this.maWoPtHistDetailDAO = maWoPtHistDetailDAO;
	}

	public MaWoPtHistDetailDTO findDetail(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user)throws Exception
    {
        return maWoPtHistDetailDAO.findDetail(maWoPtHistCommonDTO, user);
    }
}
