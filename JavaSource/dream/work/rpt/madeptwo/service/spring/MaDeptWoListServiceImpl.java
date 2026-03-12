package dream.work.rpt.madeptwo.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.rpt.madeptwo.dao.MaDeptWoListDAO;
import dream.work.rpt.madeptwo.dto.MaDeptWoListDTO;
import dream.work.rpt.madeptwo.service.MaDeptWoListService;

/**
 * 부서별작업분석 serviceimpl
 * @author kim21017
 * @version $Id: MaDeptWoListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maDeptWoListServiceTarget"
 * @spring.txbn id="maDeptWoListService"
 * @spring.property name="maDeptWoListDAO" ref="maDeptWoListDAO"
 */
public class MaDeptWoListServiceImpl implements MaDeptWoListService
{
    private MaDeptWoListDAO maDeptWoListDAO = null;

    public MaDeptWoListDAO getMaDeptWoListDAO() {
		return maDeptWoListDAO;
	}

	public void setMaDeptWoListDAO(MaDeptWoListDAO maDeptWoListDAO) {
		this.maDeptWoListDAO = maDeptWoListDAO;
	}
	public List findCntChart(MaDeptWoListDTO maDeptWoListDTO)
    {      
        return maDeptWoListDAO.findCntChart(maDeptWoListDTO);
    }
	public List findTimeChart(MaDeptWoListDTO maDeptWoListDTO)
    {      
        return maDeptWoListDAO.findTimeChart(maDeptWoListDTO);
    }
	public List findDeptWoList(MaDeptWoListDTO maDeptWoListDTO, User user)
    {      
		List list = maDeptWoListDAO.findDeptWoList(maDeptWoListDTO,user);
		
		List resultList = new ArrayList();

        if(list != null)
        for(Object resultMap : list)
        {
            Map resultM = (Map)resultMap;
            
            String deptId = String.valueOf(resultM.get("DEPTID"));
            String pDeptId = String.valueOf(resultM.get("PDEPTID"));
            String minLvl = String.valueOf(resultM.get("MINLVL"));
            String curLvl = String.valueOf(resultM.get("LEVEL"));
            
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