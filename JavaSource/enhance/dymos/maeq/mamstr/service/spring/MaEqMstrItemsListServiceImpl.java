package enhance.dymos.maeq.mamstr.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.dymos.maeq.mamstr.dao.MaEqMstrItemsListDAO;
import enhance.dymos.maeq.mamstr.dto.MaEqMstrItemsListDTO;
import enhance.dymos.maeq.mamstr.service.MaEqMstrItemsListService;

/**
 * 설비(악세사리) 목록
 * @author kim21017
 * @version $Id: MaEqMstrItemsListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMstrItemsListServiceTarget"
 * @spring.txbn id="maEqMstrItemsListService"
 * @spring.property name="maEqMstrItemsListDAO" ref="maEqMstrItemsListDAO"
 */
public class MaEqMstrItemsListServiceImpl implements MaEqMstrItemsListService
{
    private MaEqMstrItemsListDAO maEqMstrItemsListDAO = null;


	public List findItemsList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrItemsListDTO maEqMstrItemsListDTO, User loginUser)
    {      
        return maEqMstrItemsListDAO.findItemsList(maEqMstrCommonDTO, maEqMstrItemsListDTO, loginUser);
    }

	public MaEqMstrItemsListDAO getMaEqMstrItemsListDAO() {
		return maEqMstrItemsListDAO;
	}

	public void setMaEqMstrItemsListDAO(MaEqMstrItemsListDAO maEqMstrItemsListDAO) {
		this.maEqMstrItemsListDAO = maEqMstrItemsListDAO;
	}
	
	public int deleteItemsList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqMstrItemsListDAO.deleteItemsList(id, compNo);
            }
        
        return result;
    }
}

