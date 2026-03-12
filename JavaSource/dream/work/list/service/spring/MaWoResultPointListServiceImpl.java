package dream.work.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.work.list.dao.MaWoResultPointListDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultPointListDTO;
import dream.work.list.service.MaWoResultPointListService;

/**
 * 작업결과 검사항목 목록
 * @author kim21017
 * @version $Id: MaWoResultPointListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoResultPointListServiceTarget"
 * @spring.txbn id="maWoResultPointListService"
 * @spring.property name="maWoResultPointListDAO" ref="maWoResultPointListDAO"
 */
public class MaWoResultPointListServiceImpl implements MaWoResultPointListService
{
    private MaWoResultPointListDAO maWoResultPointListDAO = null;


	public List findPointList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultPointListDTO maWoResultPointListDTO, User loginUser)
    {      
        return maWoResultPointListDAO.findPointList(maWoResultMstrCommonDTO,maWoResultPointListDTO, loginUser);
    }

	public MaWoResultPointListDAO getMaWoResultPointListDAO() {
		return maWoResultPointListDAO;
	}

	public void setMaWoResultPointListDAO(MaWoResultPointListDAO maWoResultPointListDAO) {
		this.maWoResultPointListDAO = maWoResultPointListDAO;
	}
	
	public int deletePointList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoResultPointListDAO.deletePointList(id, compNo);
            }
        
        return result;
    }
}

