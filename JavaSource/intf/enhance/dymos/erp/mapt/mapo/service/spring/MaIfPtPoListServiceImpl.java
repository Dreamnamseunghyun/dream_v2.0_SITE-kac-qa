package intf.enhance.dymos.erp.mapt.mapo.service.spring;

import java.util.List;

import intf.enhance.dymos.erp.mapt.mapo.dao.MaIfPtPoListDAO;
import intf.enhance.dymos.erp.mapt.mapo.dto.MaIfPtPoCommonDTO;
import intf.enhance.dymos.erp.mapt.mapo.service.MaIfPtPoListService;

/**
 * 구매청구 Interface - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maIfPtPoListServiceTarget"
 * @spring.txbn id="maIfPtPoListService"
 * @spring.property name="maIfPtPoListDAO" ref="maIfPtPoListDAO"
 */
public class MaIfPtPoListServiceImpl implements MaIfPtPoListService
{
    private MaIfPtPoListDAO maIfPtPoListDAO = null;

    public MaIfPtPoListDAO getMaIfPtPoListDAO() 
    {
		return maIfPtPoListDAO;
	}

	public void setMaIfPtPoListDAO(MaIfPtPoListDAO maIfPtPoListDAO) 
	{
		this.maIfPtPoListDAO = maIfPtPoListDAO;
	}

	public List findList(MaIfPtPoCommonDTO maIfPtPoCommonDTO)
    {      
        return maIfPtPoListDAO.findList(maIfPtPoCommonDTO);
    }
}

