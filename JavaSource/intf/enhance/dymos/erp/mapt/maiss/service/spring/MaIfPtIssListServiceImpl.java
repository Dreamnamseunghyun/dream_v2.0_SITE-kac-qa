package intf.enhance.dymos.erp.mapt.maiss.service.spring;

import java.util.List;

import intf.enhance.dymos.erp.mapt.maiss.dao.MaIfPtIssListDAO;
import intf.enhance.dymos.erp.mapt.maiss.dto.MaIfPtIssCommonDTO;
import intf.enhance.dymos.erp.mapt.maiss.service.MaIfPtIssListService;

/**
 * 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="maIfPtIssListServiceTarget"
 * @spring.txbn id="maIfPtIssListService"
 * @spring.property name="maIfPtIssListDAO" ref="maIfPtIssListDAO"
 */
public class MaIfPtIssListServiceImpl implements MaIfPtIssListService
{
    private MaIfPtIssListDAO maIfPtIssListDAO = null;

    public MaIfPtIssListDAO getMaIfPtIssListDAO() 
    {
		return maIfPtIssListDAO;
	}

	public void setMaIfPtIssListDAO(MaIfPtIssListDAO maIfPtIssListDAO) 
	{
		this.maIfPtIssListDAO = maIfPtIssListDAO;
	}

	public List findEmpList(MaIfPtIssCommonDTO maIfPtIssCommonDTO)
    {      
        return maIfPtIssListDAO.findEmpList(maIfPtIssCommonDTO);
    }
}

