package dream.asset.loc.time.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.asset.loc.time.dao.MaLineTimeListDAO;
import dream.asset.loc.time.dto.MaLineTimeCommonDTO;
import dream.asset.loc.time.service.MaLineTimeListService;

/**
 * 가동시간설정 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaLineTimeListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maLineTimeListServiceTarget"
 * @spring.txbn id="maLineTimeListService"
 * @spring.property name="maLineTimeListDAO" ref="maLineTimeListDAO"
 */
public class MaLineTimeListServiceImpl implements MaLineTimeListService
{
    private MaLineTimeListDAO maLineTimeListDAO = null;

    public MaLineTimeListDAO getMaLineTimeListDAO() {
		return maLineTimeListDAO;
	}

	public void setMaLineTimeListDAO(MaLineTimeListDAO maLineTimeListDAO) {
		this.maLineTimeListDAO = maLineTimeListDAO;
	}

	public List findEqLocList(MaLineTimeCommonDTO maLineTimeCommonDTO, User user)
    {      
        List list =  maLineTimeListDAO.findEqLocList(maLineTimeCommonDTO, user);
        
        List resultList = new ArrayList();

        if(list != null)
        for(Object resultMap : list)
        {
            Map resultM = (Map)resultMap;
            
            String locId = String.valueOf(resultM.get("EQLOCID"));
            String pLocId = String.valueOf(resultM.get("PEQLOCID"));
            String minLvl = String.valueOf(resultM.get("MINLVL"));
            String curLvl = String.valueOf(resultM.get("LVL"));
            
            if(curLvl.equals(minLvl))
            {
                List subList = getSubList(locId, list, "PEQLOCID", "EQLOCID");
                if(subList.size() > 0)
                {
//                    resultM.put("OPEN","true");
                    resultM.put("rows", subList);
                }

                resultList.add(resultM);
            }
            
        }
        return resultList;
    }
	
	public List getSubList(String pCode, List resultList, String pCodeCol, String codeCol)
	{
	    List subList = new ArrayList();
	    Map rMap = null;
	    //Parent Equip Location Code 가 0인 Equipment를 찾아주세요.
        for(Object object : resultList)
        {
            rMap = (Map)object;
            if(String.valueOf(rMap.get(pCodeCol)).equals(pCode))
            {
                String eqLocId = String.valueOf(rMap.get(codeCol));

                List list = getSubList(eqLocId, resultList, pCodeCol, codeCol);
                
//                if(list.size() > 0) rMap.put("OPEN","true");
                
                rMap.put("rows", list);
                subList.add(rMap);
            }
        }
        
        return subList;
	}
}

