package enhance.kac.edu.mng.tch.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.mng.tch.dao.LovEduMngTchListDAO;
import enhance.kac.edu.mng.tch.dto.LovEduMngTchListDTO;
import enhance.kac.edu.mng.tch.form.LovEduMngTchListForm;
import enhance.kac.edu.mng.tch.service.LovEduMngTchListService;

/**
 * 교관관리 ServiceImpl
 * @author  hyosung
 * @version $Id: LovEduMngTchListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduMngTchListServiceTarget"
 * @spring.txbn id="lovEduMngTchListService"
 * @spring.property name="lovEduMngTchListDAO" ref="lovEduMngTchListDAO"
 */
public class LovEduMngTchListServiceImpl implements LovEduMngTchListService
{
    /** 교관관리 DAO */
    private LovEduMngTchListDAO lovEduMngTchListDAO=null;
    
    public LovEduMngTchListDAO getLovEduMngTchListDAO()
    {
        return lovEduMngTchListDAO;
    }
    public void setLovEduMngTchListDAO(LovEduMngTchListDAO lovEduMngTchListDAO)
    {
        this.lovEduMngTchListDAO = lovEduMngTchListDAO;
    }

    public List findList(LovEduMngTchListDTO lovEduMngTchListDTO, User loginUser, LovEduMngTchListForm lovEduMngTchListForm)
    {
        
        String jsonParam    = lovEduMngTchListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovEduMngTchListDAO.findList(lovEduMngTchListDTO, loginUser,conditionMap);
    }
}
