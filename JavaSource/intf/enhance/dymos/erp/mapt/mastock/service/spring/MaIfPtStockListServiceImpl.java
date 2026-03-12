package intf.enhance.dymos.erp.mapt.mastock.service.spring;

import java.util.List;

import intf.enhance.dymos.erp.mapt.mastock.dao.MaIfPtStockListDAO;
import intf.enhance.dymos.erp.mapt.mastock.dto.MaIfPtStockCommonDTO;
import intf.enhance.dymos.erp.mapt.mastock.service.MaIfPtStockListService;

/**
 * 재고 Interface - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maIfPtStockListServiceTarget"
 * @spring.txbn id="maIfPtStockListService"
 * @spring.property name="maIfPtStockListDAO" ref="maIfPtStockListDAO"
 */
public class MaIfPtStockListServiceImpl implements MaIfPtStockListService
{
    private MaIfPtStockListDAO maIfPtStockListDAO = null;

    public MaIfPtStockListDAO getMaIfPtStockListDAO() 
    {
		return maIfPtStockListDAO;
	}

	public void setMaIfPtStockListDAO(MaIfPtStockListDAO maIfPtStockListDAO) 
	{
		this.maIfPtStockListDAO = maIfPtStockListDAO;
	}

	public List findList(MaIfPtStockCommonDTO maIfPtStockCommonDTO)
    {      
        return maIfPtStockListDAO.findList(maIfPtStockCommonDTO);
    }
}

