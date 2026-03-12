package enhance.ottogi.makpi.maptbg.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.ottogi.makpi.maptbg.dao.MaPtBgListDAO;
import enhance.ottogi.makpi.maptbg.dto.MaPtBgListDTO;
import enhance.ottogi.makpi.maptbg.service.MaPtBgListService;

/**
 *  serviceimpl
 * @author kim21017
 * @version $Id: MaPtBgListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maPtBgListServiceTarget"
 * @spring.txbn id="maPtBgListService"
 * @spring.property name="maPtBgListDAO" ref="maPtBgListDAO"
 */
public class MaPtBgListServiceImpl implements MaPtBgListService
{
    private MaPtBgListDAO maPtBgListDAO = null;

    public MaPtBgListDAO getMaPtBgListDAO() {
		return maPtBgListDAO;
	}

	public void setMaPtBgListDAO(MaPtBgListDAO maPtBgListDAO) {
		this.maPtBgListDAO = maPtBgListDAO;
	}

	public List findBmList(MaPtBgListDTO maPtBgListDTO, User user)
    {      
        List list =  maPtBgListDAO.findBmList(maPtBgListDTO,user);
        
        List resultList = new ArrayList();
		
		if(list != null)
	        for(Object resultMap : list)
	        {
	            Map resultM = (Map)resultMap;
	            
	            String deptId  = String.valueOf(resultM.get("DEPTID"));
	            String pDeptId = String.valueOf(resultM.get("PDEPTID"));
	            String minLvl  = String.valueOf(resultM.get("MINLVL"));
	            String curLvl  = String.valueOf(resultM.get("LVL"));
	            
	            if(curLvl.equals(minLvl))
	            {
	                List subList = getSubList(deptId, list, "PDEPTID", "DEPTID");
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