package intf.enhance.dymos.erp.mapt.marec.service.spring;

import java.util.List;

import intf.enhance.dymos.erp.mapt.marec.dao.MaIfPtRecListDAO;
import intf.enhance.dymos.erp.mapt.marec.dto.MaIfPtRecCommonDTO;
import intf.enhance.dymos.erp.mapt.marec.service.MaIfPtRecListService;


/**
 * Interface - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maIfPtRecListServiceTarget"
 * @spring.txbn id="maIfPtRecListService"
 * @spring.property name="maIfPtRecListDAO" ref="maIfPtRecListDAO"
 */
public class MaIfPtRecListServiceImpl implements MaIfPtRecListService
{
    private MaIfPtRecListDAO maIfPtRecListDAO = null;

    public MaIfPtRecListDAO getMaIfPtRecListDAO() 
    {
		return maIfPtRecListDAO;
	}

	public void setMaIfPtRecListDAO(MaIfPtRecListDAO maIfPtRecListDAO) 
	{
		this.maIfPtRecListDAO = maIfPtRecListDAO;
	}

	public List findList(MaIfPtRecCommonDTO maIfPtRecCommonDTO)
    {      
        return maIfPtRecListDAO.findList(maIfPtRecCommonDTO);
    }
}

