package dream.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dao.MaEqMstrAsmbListDAO;
import dream.asset.list.dto.MaEqMstrAsmbListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.service.MaEqMstrAsmbListService;

/**
 * 설비부위 목록
 * @author kim21017
 * @version $Id: MaEqMstrAsmbListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMstrAsmbListServiceTarget"
 * @spring.txbn id="maEqMstrAsmbListService"
 * @spring.property name="maEqMstrAsmbListDAO" ref="maEqMstrAsmbListDAO"
 */
public class MaEqMstrAsmbListServiceImpl implements MaEqMstrAsmbListService
{
    private MaEqMstrAsmbListDAO maEqMstrAsmbListDAO = null;


	public List findAsmbList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrAsmbListDTO maEqMstrAsmbListDTO, User loginUser)
    {      
        return maEqMstrAsmbListDAO.findAsmbList(maEqMstrCommonDTO, maEqMstrAsmbListDTO, loginUser);
    }

	public MaEqMstrAsmbListDAO getMaEqMstrAsmbListDAO() {
		return maEqMstrAsmbListDAO;
	}

	public void setMaEqMstrAsmbListDAO(MaEqMstrAsmbListDAO maEqMstrAsmbListDAO) {
		this.maEqMstrAsmbListDAO = maEqMstrAsmbListDAO;
	}
	
	public int deleteAsmbList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqMstrAsmbListDAO.deleteAsmbList(id, compNo);
            }
        
        return result;
    }
}

