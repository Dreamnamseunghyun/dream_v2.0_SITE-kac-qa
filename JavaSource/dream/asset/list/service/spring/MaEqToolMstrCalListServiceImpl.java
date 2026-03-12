package dream.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dao.MaEqToolMstrCalListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalListDTO;
import dream.asset.list.service.MaEqToolMstrCalListService;

/**
 * 검교정이력등록 목록
 * @author euna0207
 * @version $Id: MaEqToolMstrCalListServiceImpl.java,v 1.0 2015/12/02 09:12:51 euna0207 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqToolMstrCalListServiceTarget"
 * @spring.txbn id="maEqToolMstrCalListService"
 * @spring.property name="maEqToolMstrCalListDAO" ref="maEqToolMstrCalListDAO"
 */
public class MaEqToolMstrCalListServiceImpl implements MaEqToolMstrCalListService
{
    private MaEqToolMstrCalListDAO maEqToolMstrCalListDAO = null;


	public List findSpecList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqToolMstrCalListDTO maEqToolMstrCalListDTO, User loginUser)
    {      
        return maEqToolMstrCalListDAO.findSpecList(maEqMstrCommonDTO, maEqToolMstrCalListDTO, loginUser);
    }

	public MaEqToolMstrCalListDAO getMaEqToolMstrCalListDAO() {
		return maEqToolMstrCalListDAO;
	}

	public void setMaEqToolMstrCalListDAO(MaEqToolMstrCalListDAO maEqToolMstrCalListDAO) {
		this.maEqToolMstrCalListDAO = maEqToolMstrCalListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqToolMstrCalListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

