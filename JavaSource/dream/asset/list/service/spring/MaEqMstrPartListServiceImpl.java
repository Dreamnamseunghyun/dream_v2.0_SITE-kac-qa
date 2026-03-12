package dream.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dao.MaEqMstrPartListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrPartListDTO;
import dream.asset.list.service.MaEqMstrPartListService;

/**
 * 구성자재 목록
 * @author kim21017
 * @version $Id: MaEqMstrPartListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMstrPartListServiceTarget"
 * @spring.txbn id="maEqMstrPartListService"
 * @spring.property name="maEqMstrPartListDAO" ref="maEqMstrPartListDAO"
 */
public class MaEqMstrPartListServiceImpl implements MaEqMstrPartListService
{
    private MaEqMstrPartListDAO maEqMstrPartListDAO = null;


	public List findPartList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrPartListDTO maEqMstrPartListDTO, User loginUser)
    {      
        return maEqMstrPartListDAO.findPartList(maEqMstrCommonDTO, maEqMstrPartListDTO, loginUser);
    }

	public MaEqMstrPartListDAO getMaEqMstrPartListDAO() {
		return maEqMstrPartListDAO;
	}

	public void setMaEqMstrPartListDAO(MaEqMstrPartListDAO maEqMstrPartListDAO) {
		this.maEqMstrPartListDAO = maEqMstrPartListDAO;
	}
	
	public int deletePartList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqMstrPartListDAO.deletePartList(id, compNo);
            }
        
        return result;
    }
}

