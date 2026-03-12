package dream.asset.categ.list.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.asset.categ.list.dao.MaEqCatalogListDAO;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.service.MaEqCatalogListService;

/**
 * 설비종류 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaEqCatalogListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqCatalogListServiceTarget"
 * @spring.txbn id="maEqCatalogListService"
 * @spring.property name="maEqCatalogListDAO" ref="maEqCatalogListDAO"
 */
public class MaEqCatalogListServiceImpl implements MaEqCatalogListService
{
    private MaEqCatalogListDAO maEqCatalogListDAO = null;

    public MaEqCatalogListDAO getMaEqCatalogListDAO() {
		return maEqCatalogListDAO;
	}

	public void setMaEqCatalogListDAO(MaEqCatalogListDAO maEqCatalogListDAO) {
		this.maEqCatalogListDAO = maEqCatalogListDAO;
	}

	public List findEqCatalogList(MaEqCatalogCommonDTO maEqCatalogCommonDTO, User loginUser)
    {      
		List list = maEqCatalogListDAO.findEqCatalogList(maEqCatalogCommonDTO,loginUser);

		List resultList = new ArrayList();
        List clonedList = new ArrayList();
        List subList = null;
        
        String ctgId;
        String pCtgId;
        String minLvl;
        String curLvl;
        
        clonedList.addAll(list);

        if(list != null)
        for(Object resultMap : list)
        {
            Map resultM = (Map)resultMap;
            
            ctgId = String.valueOf(resultM.get("EQCTGID"));
            pCtgId = String.valueOf(resultM.get("PEQCTGID"));
            minLvl = String.valueOf(resultM.get("MINLVL"));
            curLvl = String.valueOf(resultM.get("LVL"));
            
            if(curLvl.equals(minLvl))
            {
                clonedList.remove(resultM);
                subList = getSubList(ctgId, list, "PEQCTGID", "EQCTGID");
                if(subList.size() > 0) resultM.put("rows", subList);

                resultList.add(resultM);
            }
            else clonedList.remove(resultM);
            
        }
        return resultList;
    }
	
	public int deleteEqCatalog(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqCatalogListDAO.deleteEqCatalog(id,compNo);
            }
        return result;
    }
	
	public List getSubList(String pCode, List resultList, String pCodeCol, String codeCol)
    {
        List subList = new ArrayList();
        List clonedList = new ArrayList();
        Map rMap = null;
        
        clonedList.addAll(resultList);
        
        //Parent Equip Location Code 가 0인 Equipment를 찾아주세요.
        for(Object object : resultList)
        {
            rMap = (Map)object;
            if(String.valueOf(rMap.get(pCodeCol)).equals(pCode))
            {
                String eqLocId = String.valueOf(rMap.get(codeCol));
                clonedList.remove(rMap);
                List list = getSubList(eqLocId, clonedList, pCodeCol, codeCol);
                
                rMap.put("rows", list);
                subList.add(rMap);
            }
        }
        
        return subList;
    }
}

