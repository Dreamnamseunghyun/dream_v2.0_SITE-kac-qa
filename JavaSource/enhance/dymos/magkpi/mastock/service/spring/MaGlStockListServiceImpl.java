package enhance.dymos.magkpi.mastock.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.dymos.magkpi.mastock.dao.MaGlStockListDAO;
import enhance.dymos.magkpi.mastock.dto.MaGlStockCommonDTO;
import enhance.dymos.magkpi.mastock.service.MaGlStockListService;

/**
 * 공장별 현재고 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="maGlStockListServiceTarget"
 * @spring.txbn id="maGlStockListService"
 * @spring.property name="maGlStockListDAO" ref="maGlStockListDAO"
 */
public class MaGlStockListServiceImpl implements MaGlStockListService
{
    private MaGlStockListDAO maGlStockListDAO = null;

    public MaGlStockListDAO getMaGlStockListDAO() 
    {
		return maGlStockListDAO;
	}

	public void setMaGlStockListDAO(MaGlStockListDAO maGlStockListDAO) 
	{
		this.maGlStockListDAO = maGlStockListDAO;
	}

	public List findGlStockList(MaGlStockCommonDTO maGlStockCommonDTO, User user) throws IOException
    {      
        return maGlStockListDAO.findGlStockList(maGlStockCommonDTO, user);
    }

}

