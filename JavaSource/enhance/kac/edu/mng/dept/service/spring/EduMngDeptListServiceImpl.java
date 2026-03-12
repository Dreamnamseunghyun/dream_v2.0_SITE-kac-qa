package enhance.kac.edu.mng.dept.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.edu.mng.dept.dao.EduMngDeptListDAO;
import enhance.kac.edu.mng.dept.dto.EduMngDeptCommonDTO;
import enhance.kac.edu.mng.dept.service.EduMngDeptListService;

/**
 * 교육조직관리 - 목록 serviceimpl
 * @author ssong
 * @version
 * @since 1.0
 * 
 * @spring.bean id="eduMngDeptListServiceTarget"
 * @spring.txbn id="eduMngDeptListService"
 * @spring.property name="eduMngDeptListDAO" ref="eduMngDeptListDAO"
 */
public class EduMngDeptListServiceImpl implements EduMngDeptListService
{
    private EduMngDeptListDAO eduMngDeptListDAO = null;

    public EduMngDeptListDAO getEduMngDeptListDAO() 
    {
		return eduMngDeptListDAO;
	}

	public void setEduMngDeptListDAO(EduMngDeptListDAO eduMngDeptListDAO) 
	{
		this.eduMngDeptListDAO = eduMngDeptListDAO;
	}

	public List findList(EduMngDeptCommonDTO eduMngDeptCommonDTO,User user)
    {      
        List list = null;
        list = eduMngDeptListDAO.findList(eduMngDeptCommonDTO,user);
        
        List resultList = new ArrayList();

        if(list != null) 
        for(Object resultMap : list)
        {
            Map resultM = (Map)resultMap;
            
            String eduDeptId = String.valueOf(resultM.get("EDUDEPTID"));
            String pEduDeptId = String.valueOf(resultM.get("PEDUDEPTID"));
            String minLvl = String.valueOf(resultM.get("MINLVL"));
            String curLvl = String.valueOf(resultM.get("LEVEL"));
           
            
            if(curLvl.equals(minLvl))
            {
                List subList = getSubList(eduDeptId, list, "PEDUDEPTID", "EDUDEPTID");
                if(subList.size() > 0) resultM.put("rows", subList);

                resultList.add(resultM);
            }
            
        }
        return resultList;
    }

	public int deleteList(String compNo, String[] deleteRows) throws Exception
	{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + eduMngDeptListDAO.deleteDept(compNo, id);
            }
        
        return result;
    }
	
	   
    public List getSubList(String pCode, List resultList, String pCodeCol, String codeCol)
    {
        List subList = new ArrayList();
        Map rMap = null;
        //Parent Dept Id 가 0인 Equipment를 찾아주세요.
        for(Object object : resultList)
        {
            rMap = (Map)object;
            if(String.valueOf(rMap.get(pCodeCol)).equals(pCode))
            {
                String eqDeptId = String.valueOf(rMap.get(codeCol));
                
                List list = getSubList(eqDeptId, resultList, pCodeCol, codeCol);
                rMap.put("rows", list);
                subList.add(rMap);
            }
        }
        
        return subList;
    }
}

