package dream.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dao.MaEqMstrSpecListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqMstrSpecListDTO;
import dream.asset.list.service.MaEqMstrSpecListService;

/**
 * 설비제원(스펙) 목록
 * @author kim21017
 * @version $Id: MaEqMstrSpecListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMstrSpecListServiceTarget"
 * @spring.txbn id="maEqMstrSpecListService"
 * @spring.property name="maEqMstrSpecListDAO" ref="maEqMstrSpecListDAO"
 */
public class MaEqMstrSpecListServiceImpl implements MaEqMstrSpecListService
{
    private MaEqMstrSpecListDAO maEqMstrSpecListDAO = null;


	public List findSpecList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMstrSpecListDTO maEqMstrSpecListDTO, User loginUser)
    {      
        return maEqMstrSpecListDAO.findSpecList(maEqMstrCommonDTO, maEqMstrSpecListDTO, loginUser);
    }

	public MaEqMstrSpecListDAO getMaEqMstrSpecListDAO() {
		return maEqMstrSpecListDAO;
	}

	public void setMaEqMstrSpecListDAO(MaEqMstrSpecListDAO maEqMstrSpecListDAO) {
		this.maEqMstrSpecListDAO = maEqMstrSpecListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqMstrSpecListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

