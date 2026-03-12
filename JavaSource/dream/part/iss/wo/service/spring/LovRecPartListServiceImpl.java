package dream.part.iss.wo.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.part.iss.wo.dao.LovRecPartListDAO;
import dream.part.iss.wo.dto.LovRecPartListDTO;
import dream.part.iss.wo.form.LovRecPartListForm;
import dream.part.iss.wo.service.LovRecPartListService;

/**
 * 설비부위팝업 ServiceImpl
 * @author  hyosung
 * @version $Id: LovRecPartListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovRecPartListServiceTarget"
 * @spring.txbn id="lovRecPartListService"
 * @spring.property name="lovRecPartListDAO" ref="lovRecPartListDAO"
 */
public class LovRecPartListServiceImpl implements LovRecPartListService
{
    /** 순환자재 DAO */
    private LovRecPartListDAO lovRecPartListDAO = null;
    
    public LovRecPartListDAO getLovRecPartListDAO()
    {
        return lovRecPartListDAO;
    }
    public void setLovRecPartListDAO(LovRecPartListDAO lovRecPartListDAO)
    {
        this.lovRecPartListDAO = lovRecPartListDAO;
    }

    public List findRecPartList(LovRecPartListDTO lovRecPartListDTO, User loginUser, LovRecPartListForm lovRecPartListForm)
    {
        
        String jsonParam    = lovRecPartListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
       
        return lovRecPartListDAO.findRecPartList(lovRecPartListDTO, loginUser,conditionMap);
    }
}