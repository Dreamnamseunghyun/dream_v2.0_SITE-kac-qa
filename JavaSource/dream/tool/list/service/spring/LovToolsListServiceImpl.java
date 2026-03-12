package dream.tool.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.tool.list.dao.LovToolsListDAO;
import dream.tool.list.dto.LovToolsListDTO;
import dream.tool.list.service.LovToolsListService;

/**
 * 자재팝업 ServiceImpl
 * @author  kim21017
 * @version $Id: LovToolsListServiceImpl.java,v 1.5 2015/01/09 00:16:42 kim21017 Exp $
 * @since   1.0
 *
 * @spring.bean id="lovToolsListServiceTarget"
 * @spring.txbn id="lovToolsListService"
 * @spring.property name="lovToolsListDAO" ref="lovToolsListDAO"
 */
public class LovToolsListServiceImpl implements LovToolsListService
{
    /** 자재팝업 DAO */
    private LovToolsListDAO lovToolsListDAO = null;

    public LovToolsListDAO getLovToolsListDAO() {
		return lovToolsListDAO;
	}

	public void setLovToolsListDAO(LovToolsListDAO lovToolsListDAO) {
		this.lovToolsListDAO = lovToolsListDAO;
	}

	public List findPartsList(LovToolsListDTO lovToolsListDTO, User loginUser)
    {
        List resultList = null;
        resultList = lovToolsListDAO.findPartsList(lovToolsListDTO, loginUser);
        
        
        return resultList;
    }
}