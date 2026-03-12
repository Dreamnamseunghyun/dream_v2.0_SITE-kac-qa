package enhance.ottogi.maeq.mamstr.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import enhance.ottogi.maeq.mamstr.dao.MaEqNotesAppListDAO;
import enhance.ottogi.maeq.mamstr.dto.MaEqNotesAppListDTO;
import enhance.ottogi.maeq.mamstr.service.MaEqNotesAppListService;

/**
 * 설비기안 목록
 * @author kim21017
 * @version $Id: MaEqNotesAppListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqNotesAppListServiceTarget"
 * @spring.txbn id="maEqNotesAppListService"
 * @spring.property name="maEqNotesAppListDAO" ref="maEqNotesAppListDAO"
 */
public class MaEqNotesAppListServiceImpl implements MaEqNotesAppListService
{
    private MaEqNotesAppListDAO maEqNotesAppListDAO = null;


	public List findEqAppList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqNotesAppListDTO maEqNotesAppListDTO, User loginUser)
    {      
        return maEqNotesAppListDAO.findEqAppList(maEqMstrCommonDTO, maEqNotesAppListDTO, loginUser);
    }

	public MaEqNotesAppListDAO getMaEqNotesAppListDAO() {
		return maEqNotesAppListDAO;
	}

	public void setMaEqNotesAppListDAO(MaEqNotesAppListDAO maEqNotesAppListDAO) {
		this.maEqNotesAppListDAO = maEqNotesAppListDAO;
	}
	
	public int deleteEqAppList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqNotesAppListDAO.deleteEqAppList(id, compNo);
            }
        
        return result;
    }
}

