package enhance.ottogi.makpi.manstline.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import enhance.ottogi.makpi.manstline.dao.MaNstLineListDAO;
import enhance.ottogi.makpi.manstline.dto.MaNstLineListDTO;
import enhance.ottogi.makpi.manstline.service.MaNstLineListService;

/**
 * 무정지현황 serviceimpl
 * @author kim21017
 * @version $Id: MaNstLineListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maNstLineListServiceTarget"
 * @spring.txbn id="maNstLineListService"
 * @spring.property name="maNstLineListDAO" ref="maNstLineListDAO"
 */
public class MaNstLineListServiceImpl implements MaNstLineListService
{
    private MaNstLineListDAO maNstLineListDAO = null;

    public MaNstLineListDAO getMaNstLineListDAO() {
		return maNstLineListDAO;
	}

	public void setMaNstLineListDAO(MaNstLineListDAO maNstLineListDAO) {
		this.maNstLineListDAO = maNstLineListDAO;
	}

    public List findGoalList(MaNstLineListDTO maNstLineListDTO)
    {
        // TODO Auto-generated method stub
        return maNstLineListDAO.findGoalList(maNstLineListDTO);
    }

    public List findSumList(MaNstLineListDTO maNstLineListDTO)
    {
        // TODO Auto-generated method stub
        return maNstLineListDAO.findSumList(maNstLineListDTO);
    }

    public List findDayList(MaNstLineListDTO maNstLineListDTO)
    {
        // TODO Auto-generated method stub
    	List list = maNstLineListDAO.findDayList(maNstLineListDTO);
	/*	List resultList = new ArrayList();
		
		if(list != null)
	        for(Object resultMap : list)
	        {
	            Map resultM = (Map)resultMap;
	            
	            String deptId  = String.valueOf(resultM.get("POPLINEID"));
	            String pDeptId = String.valueOf(resultM.get("PPOPLINEID"));
	            String minLvl  = String.valueOf(resultM.get("MINLVL"));
	            String curLvl  = String.valueOf(resultM.get("LVL"));
	            
	            if(curLvl.equals(minLvl))
	            {
	                List subList = getSubList(deptId, list, "PPOPLINEID", "POPLINEID");
	                if(subList.size() > 0) resultM.put("rows", subList);

	                resultList.add(resultM);
	            }
	            
	        }*/
		
        return list;
    }
    
    public List getSubList(String pCode, List resultList, String pCodeCol, String codeCol)
	{
	    List subList = new ArrayList();
	    Map rMap = null;
        for(Object object : resultList)
        {
            rMap = (Map)object;
            if(String.valueOf(rMap.get(pCodeCol)).equals(pCode))
            {
                String deptId = String.valueOf(rMap.get(codeCol));
                
                List list = getSubList(deptId, resultList, pCodeCol, codeCol);
                rMap.put("rows", list);
                subList.add(rMap);
            }
        }
        
        return subList;
	}
}