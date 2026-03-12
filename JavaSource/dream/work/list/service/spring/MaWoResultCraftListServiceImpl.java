package dream.work.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.list.dao.MaWoResultCraftListDAO;
import dream.work.list.dto.MaWoResultCraftListDTO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.service.MaWoResultCraftListService;

/**
 * 작업결과 작업자 목록
 * @author kim21017
 * @version $Id: MaWoResultCraftListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoResultCraftListServiceTarget"
 * @spring.txbn id="maWoResultCraftListService"
 * @spring.property name="maWoResultCraftListDAO" ref="maWoResultCraftListDAO"
 */
public class MaWoResultCraftListServiceImpl implements MaWoResultCraftListService
{
    private MaWoResultCraftListDAO maWoResultCraftListDAO = null;


	public List findCraftList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultCraftListDTO maWoResultCraftListDTO, User loginUser)
    {      
        return maWoResultCraftListDAO.findCraftList(maWoResultMstrCommonDTO, maWoResultCraftListDTO, loginUser);
    }

	public MaWoResultCraftListDAO getMaWoResultCraftListDAO() {
		return maWoResultCraftListDAO;
	}

	public void setMaWoResultCraftListDAO(MaWoResultCraftListDAO maWoResultCraftListDAO) {
		this.maWoResultCraftListDAO = maWoResultCraftListDAO;
	}
	
	public int deleteCraftList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoResultCraftListDAO.deleteCraftList(id, compNo);
            }
        
        return result;
    }
}

