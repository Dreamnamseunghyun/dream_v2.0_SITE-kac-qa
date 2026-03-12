package enhance.kac.edu.mng.dept.service.spring;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.mng.dept.dao.LovEduDeptListDAO;
import enhance.kac.edu.mng.dept.dto.LovEduDeptListDTO;
import enhance.kac.edu.mng.dept.form.LovEduDeptListForm;
import enhance.kac.edu.mng.dept.service.LovEduDeptListService;

/**
 * 교육부서 ServiceImpl
 * @author  hyosung
 * @version $Id: LovEduDeptListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduDeptListServiceTarget"
 * @spring.txbn id="lovEduDeptListService"
 * @spring.property name="lovEduDeptListDAO" ref="lovEduDeptListDAO"
 */
public class LovEduDeptListServiceImpl implements LovEduDeptListService
{
    /** 교육훈련 DAO */
    private LovEduDeptListDAO lovEduDeptListDAO=null;
    public LovEduDeptListDAO getLovEduDeptListDAO()
    {
        return lovEduDeptListDAO;
    }
    public void setLovEduDeptListDAO(LovEduDeptListDAO lovEduDeptListDAO)
    {
        this.lovEduDeptListDAO = lovEduDeptListDAO;
    }

    public List findList(LovEduDeptListDTO lovEduDeptListDTO, User loginUser, LovEduDeptListForm lovEduDeptListForm)
    {
        
        String jsonParam    = lovEduDeptListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        List list = null;
        
        list=lovEduDeptListDAO.findList(lovEduDeptListDTO, loginUser,conditionMap);
        
        List resultList = new ArrayList();

        if(list != null)
        for(Object resultMap : list)
        {
            Map resultM = (Map)resultMap;
            
            String locId = String.valueOf(resultM.get("eduDeptId"));
            String pLocId = String.valueOf(resultM.get("pEduDeptId"));
            String minLvl = String.valueOf(resultM.get("MINLVL"));
            String curLvl = String.valueOf(resultM.get("LEVEL"));
            
            if(curLvl.equals(minLvl))
            {
                List subList = getSubList(locId, list, "pEduDeptId", "eduDeptId");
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
    
}