package dream.org.wrkgrp.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.org.wrkgrp.dao.LovWrkgrpListDAO;
import dream.org.wrkgrp.dto.LovWrkgrpListDTO;
import dream.org.wrkgrp.form.LovWrkgrpListForm;
import dream.org.wrkgrp.service.LovWrkgrpListService;

/**
 * 전문분야 대상자LOV ServiceImpl
 * @author  hyosung
 * @version $Id: LovWrkgrpListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovWrkgrpListServiceTarget"
 * @spring.txbn id="lovWrkgrpListService"
 * @spring.property name="lovWrkgrpListDAO" ref="lovWrkgrpListDAO"
 */
public class LovWrkgrpListServiceImpl implements LovWrkgrpListService
{
    /** 전문분야 대상자 DAO */
    private LovWrkgrpListDAO lovWrkgrpListDAO = null;
    
    public LovWrkgrpListDAO getLovWrkgrpListDAO()
    {
        return lovWrkgrpListDAO;
    }
    public void setLovWrkgrpListDAO(LovWrkgrpListDAO lovWrkgrpListDAO)
    {
        this.lovWrkgrpListDAO = lovWrkgrpListDAO;
    }
    //total
  	public String findTotalCount(LovWrkgrpListDTO lovWrkgrpListDTO, User user,LovWrkgrpListForm lovWrkgrpListForm)
  	  {
  	  String jsonParam    = lovWrkgrpListForm.getParam();  //Condition
      Gson gson = new Gson();
      Type type = new TypeToken<Map<String, String>>(){}.getType();
      Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
  			
          return lovWrkgrpListDAO.findTotalCount(lovWrkgrpListDTO, user,conditionMap);
      }
  	

    public List findWrkgrpList(LovWrkgrpListDTO lovWrkgrpListDTO, User loginUser, LovWrkgrpListForm lovWrkgrpListForm)
    {
        
        String jsonParam    = lovWrkgrpListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
       
        return lovWrkgrpListDAO.findWrkgrpList(lovWrkgrpListDTO, loginUser,conditionMap);
    }
}