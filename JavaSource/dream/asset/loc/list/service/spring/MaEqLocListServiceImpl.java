package dream.asset.loc.list.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.asset.loc.list.dao.MaEqLocListDAO;
import dream.asset.loc.list.dto.MaEqLocCommonDTO;
import dream.asset.loc.list.service.MaEqLocListService;

/**
 * 설비위치 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaEqLocListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqLocListServiceTarget"
 * @spring.txbn id="maEqLocListService"
 * @spring.property name="maEqLocListDAO" ref="maEqLocListDAO"
 */
public class MaEqLocListServiceImpl implements MaEqLocListService
{
    private MaEqLocListDAO maEqLocListDAO = null;

    public MaEqLocListDAO getMaEqLocListDAO() {
		return maEqLocListDAO;
	}

	public void setMaEqLocListDAO(MaEqLocListDAO maEqLocListDAO) {
		this.maEqLocListDAO = maEqLocListDAO;
	}

	public List findEqLocList(MaEqLocCommonDTO maEqLocCommonDTO, User user)
    {      
        List list =  maEqLocListDAO.findEqLocList(maEqLocCommonDTO, user);
        
        List resultList = new ArrayList();

        if(list != null)
        for(Object resultMap : list)
        {
            Map resultM = (Map)resultMap;
            
            String locId = String.valueOf(resultM.get("EQLOCID"));
            String minLvl = String.valueOf(resultM.get("MINLVL"));
            String curLvl = String.valueOf(resultM.get("LVL"));
            
            if(curLvl.equals(minLvl))
            {
                List subList = getSubList(locId, list, "PEQLOCID", "EQLOCID");
                if(subList.size() > 0) resultM.put("rows", subList);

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
                rMap.put("rows", list);
                subList.add(rMap);
            }
        }
        
        return subList;
	}
	
	public int deleteEqLoc(String[] deleteRows, MaEqLocCommonDTO maEqLocCommonDTO) throws Exception{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maEqLocListDAO.deleteEqLoc(id,maEqLocCommonDTO);
            }
        return result;
    }
}

