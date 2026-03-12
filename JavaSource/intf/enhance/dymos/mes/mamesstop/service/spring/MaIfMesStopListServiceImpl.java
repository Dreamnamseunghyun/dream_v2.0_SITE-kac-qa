package intf.enhance.dymos.mes.mamesstop.service.spring;

import java.util.List;

import intf.enhance.dymos.mes.mamesstop.dao.MaIfMesStopListDAO;
import intf.enhance.dymos.mes.mamesstop.dto.MaIfMesStopCommonDTO;
import intf.enhance.dymos.mes.mamesstop.service.MaIfMesStopListService;

/**
 * MES정지시간 Interface - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maIfMesStopListServiceTarget"
 * @spring.txbn id="maIfMesStopListService"
 * @spring.property name="maIfMesStopListDAO" ref="maIfMesStopListDAO"
 */
public class MaIfMesStopListServiceImpl implements MaIfMesStopListService
{
    private MaIfMesStopListDAO maIfMesStopListDAO = null;

    public MaIfMesStopListDAO getMaIfMesStopListDAO() 
    {
		return maIfMesStopListDAO;
	}

	public void setMaIfMesStopListDAO(MaIfMesStopListDAO maIfMesStopListDAO) 
	{
		this.maIfMesStopListDAO = maIfMesStopListDAO;
	}

	public List findList(MaIfMesStopCommonDTO maIfMesStopCommonDTO)
    {      
        return maIfMesStopListDAO.findList(maIfMesStopCommonDTO);
    }
}

