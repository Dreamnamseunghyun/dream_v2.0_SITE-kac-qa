package dream.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dao.MaEqToolMstrWoListDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrWoListDTO;
import dream.asset.list.service.MaEqToolMstrWoListService;

/**
 * 측정기기이력 목록
 * @author euna0207
 * @version $Id: MaEqToolMstrWoListServiceImpl.java,v 1.0 2015/12/02 09:12:51 euna0207 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqToolMstrWoListServiceTarget"
 * @spring.txbn id="maEqToolMstrWoListService"
 * @spring.property name="maEqToolMstrWoListDAO" ref="maEqToolMstrWoListDAO"
 */
public class MaEqToolMstrWoListServiceImpl implements MaEqToolMstrWoListService
{
    private MaEqToolMstrWoListDAO maEqToolMstrWoListDAO = null;


	public List findSpecList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqToolMstrWoListDTO maEqToolMstrWoListDTO, User loginUser)
    {      
        return maEqToolMstrWoListDAO.findSpecList(maEqMstrCommonDTO, maEqToolMstrWoListDTO, loginUser);
    }

	public MaEqToolMstrWoListDAO getMaEqToolMstrWoListDAO() {
		return maEqToolMstrWoListDAO;
	}

	public void setMaEqToolMstrWoListDAO(MaEqToolMstrWoListDAO maEqToolMstrWoListDAO) {
		this.maEqToolMstrWoListDAO = maEqToolMstrWoListDAO;
	}
	
	public int deleteSpecList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqToolMstrWoListDAO.deleteSpecList(id, compNo);
            }
        
        return result;
    }
}

