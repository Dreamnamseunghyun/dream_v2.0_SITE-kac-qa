package dream.consult.program.menu.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import dream.consult.program.menu.dao.MaMenuMngListDAO;
import dream.consult.program.menu.dto.MaMenuMngCommonDTO;
import dream.consult.program.menu.service.MaMenuMngListService;

/**
 * 메뉴 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaMenuMngListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maMenuMngListServiceTarget"
 * @spring.txbn id="maMenuMngListService"
 * @spring.property name="maMenuMngListDAO" ref="maMenuMngListDAO"
 */
public class MaMenuMngListServiceImpl implements MaMenuMngListService
{
    private MaMenuMngListDAO maMenuMngListDAO = null;

    public MaMenuMngListDAO getMaMenuMngListDAO() {
		return maMenuMngListDAO;
	}

	public void setMaMenuMngListDAO(MaMenuMngListDAO maMenuMngListDAO) {
		this.maMenuMngListDAO = maMenuMngListDAO;
	}

	public List findMenuList(MaMenuMngCommonDTO maMenuMngCommonDTO, User loginUser)
    {      
        List list = maMenuMngListDAO.findMenuList(maMenuMngCommonDTO, loginUser);
        //List list = CommonUtil.makeJsonNoId(resultl);
        
        List resultList = new ArrayList();

        if(list != null)
        for(Object resultMap : list)
        {
            Map resultM = (Map)resultMap;
            
            String locId = String.valueOf(resultM.get("MENUID"));
            String minLvl = String.valueOf(resultM.get("MINLVL"));
            String curLvl = String.valueOf(resultM.get("LVL"));

            if(curLvl.equals(minLvl))
            {
                List subList = getSubList(locId, list, "PMENUID", "MENUID");
                if(subList.size() > 0) resultM.put("rows", subList);

                resultList.add(resultM);
            }           
        }
       // System.out.println("리스트값");
       // System.out.println(resultList);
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
	
	public int deleteMenu(String[] deleteRows) throws Exception{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maMenuMngListDAO.deleteMenu(id);
            }
        
        return result;
    }
}

