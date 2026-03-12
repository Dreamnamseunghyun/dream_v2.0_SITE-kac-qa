package dream.asset.categ.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.categ.list.dao.MaEqCtgAsmbListDAO;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgAsmbListDTO;
import dream.asset.categ.list.service.MaEqCtgAsmbListService;

/**
 * 설비종류별 작업부위 목록
 * @author kim21017
 * @version $Id: MaEqCtgAsmbListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqCtgAsmbListServiceTarget"
 * @spring.txbn id="maEqCtgAsmbListService"
 * @spring.property name="maEqCtgAsmbListDAO" ref="maEqCtgAsmbListDAO"
 */
public class MaEqCtgAsmbListServiceImpl implements MaEqCtgAsmbListService
{
    private MaEqCtgAsmbListDAO maEqCtgAsmbListDAO = null;


	public List findAsmbList(MaEqCatalogCommonDTO maEqCatalogCommonDTO, MaEqCtgAsmbListDTO maEqCtgAsmbListDTO, User loginUser)
    {      
        return maEqCtgAsmbListDAO.findAsmbList(maEqCatalogCommonDTO, maEqCtgAsmbListDTO, loginUser);
    }

	public MaEqCtgAsmbListDAO getMaEqCtgAsmbListDAO() {
		return maEqCtgAsmbListDAO;
	}

	public void setMaEqCtgAsmbListDAO(MaEqCtgAsmbListDAO maEqCtgAsmbListDAO) {
		this.maEqCtgAsmbListDAO = maEqCtgAsmbListDAO;
	}
	
	public int deleteAsmbList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                //1. 설비에 해당 부위가 있으면 그 부위에 부위종류 데이타 clear
            	result = result + maEqCtgAsmbListDAO.updateEqAsmbList(id, compNo);
            	//2. 기존 부위 데이타 삭제
            	result = result + maEqCtgAsmbListDAO.deleteAsmbList(id, compNo);
            }
        
        return result;
    }
}

