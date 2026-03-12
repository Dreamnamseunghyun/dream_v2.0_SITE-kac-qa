package dream.asset.loc.time.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.loc.time.dao.MaLineTimeDowListDAO;
import dream.asset.loc.time.dto.MaLineTimeCommonDTO;
import dream.asset.loc.time.dto.MaLineTimeDowListDTO;
import dream.asset.loc.time.service.MaLineTimeDowListService;

/**
 * 요일별 설정  목록
 * @author kim21017
 * @version $Id: MaLineTimeDowListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maLineTimeDowListServiceTarget"
 * @spring.txbn id="maLineTimeDowListService"
 * @spring.property name="maLineTimeDowListDAO" ref="maLineTimeDowListDAO"
 */
public class MaLineTimeDowListServiceImpl implements MaLineTimeDowListService
{
    private MaLineTimeDowListDAO maLineTimeDowListDAO = null;


	public List findDowList(MaLineTimeCommonDTO maLineTimeCommonDTO, MaLineTimeDowListDTO maLineTimeDowListDTO, User loginUser)
    {      
        return maLineTimeDowListDAO.findDowList(maLineTimeCommonDTO, maLineTimeDowListDTO, loginUser);
    }

	public MaLineTimeDowListDAO getMaLineTimeDowListDAO() {
		return maLineTimeDowListDAO;
	}

	public void setMaLineTimeDowListDAO(MaLineTimeDowListDAO maLineTimeDowListDAO) {
		this.maLineTimeDowListDAO = maLineTimeDowListDAO;
	}
	
	public int deleteDowList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maLineTimeDowListDAO.deleteDowList(id, compNo);
            }
        
        return result;
    }
}

