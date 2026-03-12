package dream.work.mng.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.work.mng.dao.LovMnginsListDAO;
import dream.work.mng.dto.LovMnginsListDTO;
import dream.work.mng.form.LovMnginsListForm;
import dream.work.mng.service.LovMnginsListService;

/**
 * 관리검사 대상자LOV ServiceImpl
 * @author  hyosung
 * @version $Id: LovMnginsListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovMnginsListServiceTarget"
 * @spring.txbn id="lovMnginsListService"
 * @spring.property name="lovMnginsListDAO" ref="lovMnginsListDAO"
 */
public class LovMnginsListServiceImpl implements LovMnginsListService
{
    /** 관리검사 대상자 DAO */
    private LovMnginsListDAO lovMnginsListDAO = null;
    
    public LovMnginsListDAO getLovMnginsListDAO()
    {
        return lovMnginsListDAO;
    }
    public void setLovMnginsListDAO(LovMnginsListDAO lovMnginsListDAO)
    {
        this.lovMnginsListDAO = lovMnginsListDAO;
    }

    public List findWrkgrpList(LovMnginsListDTO lovMnginsListDTO, User loginUser, LovMnginsListForm lovMnginsListForm)
    {
        
        String jsonParam    = lovMnginsListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
       
        return lovMnginsListDAO.findWrkgrpList(lovMnginsListDTO, loginUser,conditionMap);
    }
}