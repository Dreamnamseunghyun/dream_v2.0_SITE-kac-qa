package intf.enhance.dymos.erp.mapt.mamstr.service.spring;

import java.util.List;

import intf.enhance.dymos.erp.mapt.mamstr.dao.MaIfPtMstrListDAO;
import intf.enhance.dymos.erp.mapt.mamstr.dto.MaIfPtMstrCommonDTO;
import intf.enhance.dymos.erp.mapt.mamstr.service.MaIfPtMstrListService;

/**
 * 자재마스터 Interface - 목록 serviceimpl
 * @author kim21017
 * @version
 * @since 1.0
 * 
 * @spring.bean id="maIfPtMstrListServiceTarget"
 * @spring.txbn id="maIfPtMstrListService"
 * @spring.property name="maIfPtMstrListDAO" ref="maIfPtMstrListDAO"
 */
public class MaIfPtMstrListServiceImpl implements MaIfPtMstrListService
{
    private MaIfPtMstrListDAO maIfPtMstrListDAO = null;

    public MaIfPtMstrListDAO getMaIfPtMstrListDAO() 
    {
		return maIfPtMstrListDAO;
	}

	public void setMaIfPtMstrListDAO(MaIfPtMstrListDAO maIfPtMstrListDAO) 
	{
		this.maIfPtMstrListDAO = maIfPtMstrListDAO;
	}

	public List findList(MaIfPtMstrCommonDTO maIfPtMstrCommonDTO)
    {      
        return maIfPtMstrListDAO.findList(maIfPtMstrCommonDTO);
    }
}

