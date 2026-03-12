package enhance.kac.edu.mng.prof.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.mng.prof.dao.LovEduMngProfListDAO;
import enhance.kac.edu.mng.prof.dto.LovEduMngProfListDTO;
import enhance.kac.edu.mng.prof.form.LovEduMngProfListForm;
import enhance.kac.edu.mng.prof.service.LovEduMngProfListService;

/**
 * 교수관리 ServiceImpl
 * @author  hyosung
 * @version $Id: LovEduMngProfListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduMngProfListServiceTarget"
 * @spring.txbn id="lovEduMngProfListService"
 * @spring.property name="lovEduMngProfListDAO" ref="lovEduMngProfListDAO"
 */
public class LovEduMngProfListServiceImpl implements LovEduMngProfListService
{
    private LovEduMngProfListDAO lovEduMngProfListDAO=null;
    
    public LovEduMngProfListDAO getLovEduMngProfListDAO()
    {
        return lovEduMngProfListDAO;
    }
    public void setLovEduMngProfListDAO(LovEduMngProfListDAO lovEduMngProfListDAO)
    {
        this.lovEduMngProfListDAO = lovEduMngProfListDAO;
    }

    public List findList(LovEduMngProfListDTO lovEduMngProfListDTO, User loginUser, LovEduMngProfListForm lovEduMngProfListForm)
    {
        
        String jsonParam    = lovEduMngProfListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovEduMngProfListDAO.findList(lovEduMngProfListDTO, loginUser,conditionMap);
    }
}
