package dream.asset.categ.list.service.spring;

import java.util.List;

import dream.asset.categ.list.dao.MaEqCtgPartListDAO;
import dream.asset.categ.list.service.MaEqCtgPartListService;

/**
 * 설비종류별 부품 목록
 * @author kim21017
 * @version $Id: MaEqCtgPartListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqCtgPartListServiceTarget"
 * @spring.txbn id="maEqCtgPartListService"
 * @spring.property name="maEqCtgPartListDAO" ref="maEqCtgPartListDAO"
 */
public class MaEqCtgPartListServiceImpl implements MaEqCtgPartListService
{
    private MaEqCtgPartListDAO maEqCtgPartListDAO = null;


	public List findPartList(String eqCtgId, String compNo)
    {      
        return maEqCtgPartListDAO.findPartList(eqCtgId, compNo);
    }

	public MaEqCtgPartListDAO getMaEqCtgPartListDAO() {
		return maEqCtgPartListDAO;
	}

	public void setMaEqCtgPartListDAO(MaEqCtgPartListDAO maEqCtgPartListDAO) {
		this.maEqCtgPartListDAO = maEqCtgPartListDAO;
	}
	
	public int deletePartList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqCtgPartListDAO.deletePartList(id, compNo);
            }
        
        return result;
    }
}

