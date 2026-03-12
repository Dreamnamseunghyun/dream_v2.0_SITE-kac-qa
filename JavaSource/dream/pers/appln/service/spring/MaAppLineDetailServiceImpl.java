package dream.pers.appln.service.spring;

import dream.pers.appln.dao.MaAppLineDetailDAO;
import dream.pers.appln.dto.MaAppLineCommonDTO;
import dream.pers.appln.dto.MaAppLineDetailDTO;
import dream.pers.appln.service.MaAppLineDetailService;

/**
 * 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaAppLineDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maAppLineDetailServiceTarget"
 * @spring.txbn id="maAppLineDetailService"
 * @spring.property name="maAppLineDetailDAO" ref="maAppLineDetailDAO"
 */
public class MaAppLineDetailServiceImpl implements MaAppLineDetailService
{
    private MaAppLineDetailDAO maAppLineDetailDAO = null;
    
    public MaAppLineDetailDAO getMaAppLineDetailDAO() {
		return maAppLineDetailDAO;
	}

	public void setMaAppLineDetailDAO(MaAppLineDetailDAO maAppLineDetailDAO) {
		this.maAppLineDetailDAO = maAppLineDetailDAO;
	}

	public MaAppLineDetailDTO findDetail(MaAppLineCommonDTO maAppLineCommonDTO)throws Exception
    {
        return maAppLineDetailDAO.findDetail(maAppLineCommonDTO);
    }
	
	public int updateDetail(MaAppLineDetailDTO maAppLineDetailDTO) throws Exception
    {        
        return maAppLineDetailDAO.updateDetail(maAppLineDetailDTO);
    }
	public int confirmDetail(MaAppLineDetailDTO maAppLineDetailDTO) throws Exception
    {        
        return maAppLineDetailDAO.confirmDetail(maAppLineDetailDTO);
    }
	public int insertDetail(MaAppLineDetailDTO maAppLineDetailDTO) throws Exception
    {        
        return maAppLineDetailDAO.insertDetail(maAppLineDetailDTO);
    }
}
