package intf.enhance.dymos.mes.mamesrun.service.spring;

import java.util.List;

import intf.enhance.dymos.mes.mamesrun.dao.MaIfMesRunListDAO;
import intf.enhance.dymos.mes.mamesrun.dto.MaIfMesRunCommonDTO;
import intf.enhance.dymos.mes.mamesrun.service.MaIfMesRunListService;

/**
 * MES가동시간 Interface - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maIfMesRunListServiceTarget"
 * @spring.txbn id="maIfMesRunListService"
 * @spring.property name="maIfMesRunListDAO" ref="maIfMesRunListDAO"
 */
public class MaIfMesRunListServiceImpl implements MaIfMesRunListService
{
    private MaIfMesRunListDAO maIfMesRunListDAO = null;

    public MaIfMesRunListDAO getMaIfMesRunListDAO() 
    {
		return maIfMesRunListDAO;
	}

	public void setMaIfMesRunListDAO(MaIfMesRunListDAO maIfMesRunListDAO) 
	{
		this.maIfMesRunListDAO = maIfMesRunListDAO;
	}

	public List findList(MaIfMesRunCommonDTO maIfMesRunCommonDTO)
    {      
        return maIfMesRunListDAO.findList(maIfMesRunCommonDTO);
    }
}

