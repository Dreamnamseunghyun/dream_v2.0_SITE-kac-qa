package dream.work.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.list.dao.MaWoResultPartListDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultPartListDTO;
import dream.work.list.service.MaWoResultPartListService;

/**
 * 작업결과 투입자재 목록
 * @author kim21017
 * @version $Id: MaWoResultPartListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoResultPartListServiceTarget"
 * @spring.txbn id="maWoResultPartListService"
 * @spring.property name="maWoResultPartListDAO" ref="maWoResultPartListDAO"
 */
public class MaWoResultPartListServiceImpl implements MaWoResultPartListService
{
    private MaWoResultPartListDAO maWoResultPartListDAO = null;


	public List findPartList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultPartListDTO maWoResultPartListDTO, User loginUser)
    {      
        return maWoResultPartListDAO.findPartList(maWoResultMstrCommonDTO, maWoResultPartListDTO, loginUser);
    }

	public MaWoResultPartListDAO getMaWoResultPartListDAO() {
		return maWoResultPartListDAO;
	}

	public void setMaWoResultPartListDAO(MaWoResultPartListDAO maWoResultPartListDAO) {
		this.maWoResultPartListDAO = maWoResultPartListDAO;
	}
	
	public int deletePartList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String woPartId : deleteRows)
            {
            	maWoResultPartListDAO.updateEmgPart(woPartId, compNo);
            	
                result = result + maWoResultPartListDAO.deletePartList(woPartId, compNo);
            }
        
        return result;
    }
}

