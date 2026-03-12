package intf.enhance.dymos.erp.mapt.maisserp.service.spring;

import java.util.List;

import intf.enhance.dymos.erp.mapt.maisserp.dao.MaIfPtIssErpListDAO;
import intf.enhance.dymos.erp.mapt.maisserp.dto.MaIfPtIssErpCommonDTO;
import intf.enhance.dymos.erp.mapt.maisserp.service.MaIfPtIssErpListService;

/**
 * 자재출고처리내역 Interface - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maIfPtIssErpListServiceTarget"
 * @spring.txbn id="maIfPtIssErpListService"
 * @spring.property name="maIfPtIssErpListDAO" ref="maIfPtIssErpListDAO"
 */
public class MaIfPtIssErpListServiceImpl implements MaIfPtIssErpListService
{
    private MaIfPtIssErpListDAO maIfPtIssErpListDAO = null;

    public MaIfPtIssErpListDAO getMaIfPtIssErpListDAO() 
    {
		return maIfPtIssErpListDAO;
	}

	public void setMaIfPtIssErpListDAO(MaIfPtIssErpListDAO maIfPtIssErpListDAO) 
	{
		this.maIfPtIssErpListDAO = maIfPtIssErpListDAO;
	}

	public List findList(MaIfPtIssErpCommonDTO maIfPtIssErpCommonDTO)
    {      
        return maIfPtIssErpListDAO.findList(maIfPtIssErpCommonDTO);
    }
}

