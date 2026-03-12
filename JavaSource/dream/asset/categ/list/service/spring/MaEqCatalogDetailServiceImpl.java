package dream.asset.categ.list.service.spring;

import common.bean.User;
import dream.asset.categ.list.dao.MaEqCatalogDetailDAO;
import dream.asset.categ.list.dto.MaEqCatalogDetailDTO;
import dream.asset.categ.list.service.MaEqCatalogDetailService;

/**
 * 설비종류 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: MaEqCatalogDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqCatalogDetailServiceTarget"
 * @spring.txbn id="maEqCatalogDetailService"
 * @spring.property name="maEqCatalogDetailDAO" ref="maEqCatalogDetailDAO"
 */
public class MaEqCatalogDetailServiceImpl implements MaEqCatalogDetailService
{
    private MaEqCatalogDetailDAO maEqCatalogDetailDAO = null;
    
    public MaEqCatalogDetailDAO getMaEqCatalogDetailDAO() {
		return maEqCatalogDetailDAO;
	}

	public void setMaEqCatalogDetailDAO(MaEqCatalogDetailDAO maEqCatalogDetailDAO) {
		this.maEqCatalogDetailDAO = maEqCatalogDetailDAO;
	}

	public MaEqCatalogDetailDTO findDetail(String eqCtgId,User loginUser)throws Exception
    {
        return maEqCatalogDetailDAO.findDetail(eqCtgId,loginUser);
    }
	
	public int insertDetail(MaEqCatalogDetailDTO maEqCatalogDetailDTO) throws Exception
    {        
        return maEqCatalogDetailDAO.insertDetail(maEqCatalogDetailDTO);
    }
	
	public int updateDetail(MaEqCatalogDetailDTO maEqCatalogDetailDTO) throws Exception
    {        
        return maEqCatalogDetailDAO.updateDetail(maEqCatalogDetailDTO);
    }
}
