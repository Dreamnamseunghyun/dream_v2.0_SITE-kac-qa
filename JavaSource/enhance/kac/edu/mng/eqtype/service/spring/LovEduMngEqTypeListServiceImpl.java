package enhance.kac.edu.mng.eqtype.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.mng.eqtype.dao.LovEduMngEqTypeListDAO;
import enhance.kac.edu.mng.eqtype.dto.LovEduMngEqTypeListDTO;
import enhance.kac.edu.mng.eqtype.form.LovEduMngEqTypeListForm;
import enhance.kac.edu.mng.eqtype.service.LovEduMngEqTypeListService;

/**
 * @author  hyosung
 * @version $Id: LovEduMngEqTypeListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduMngEqTypeListServiceTarget"
 * @spring.txbn id="lovEduMngEqTypeListService"
 * @spring.property name="lovEduMngEqTypeListDAO" ref="lovEduMngEqTypeListDAO"
 */
public class LovEduMngEqTypeListServiceImpl implements LovEduMngEqTypeListService
{
    private LovEduMngEqTypeListDAO lovEduMngEqTypeListDAO=null;
    
    public LovEduMngEqTypeListDAO getLovEduMngEqTypeListDAO()
    {
        return lovEduMngEqTypeListDAO;
    }
    public void setLovEduMngEqTypeListDAO(LovEduMngEqTypeListDAO lovEduMngEqTypeListDAO)
    {
        this.lovEduMngEqTypeListDAO = lovEduMngEqTypeListDAO;
    }

    public List findList(LovEduMngEqTypeListDTO lovEduMngEqTypeListDTO, User loginUser, LovEduMngEqTypeListForm lovEduMngEqTypeListForm)
    {
        String jsonParam    = lovEduMngEqTypeListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovEduMngEqTypeListDAO.findList(lovEduMngEqTypeListDTO, loginUser,conditionMap);
    }
}
