package enhance.kac.edu.user.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.user.dao.LovEhrdEduUserListDAO;
import enhance.kac.edu.user.dto.LovEhrdEduUserListDTO;
import enhance.kac.edu.user.form.LovEhrdEduUserListForm;
import enhance.kac.edu.user.service.LovEhrdEduUserListService;

/**
 * LOV EHRD Edu User ServiceImpl
 * @author  hyosung
 * @version $Id: LovEhrdEduUserListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEhrdEduUserListServiceTarget"
 * @spring.txbn id="lovEhrdEduUserListService"
 * @spring.property name="lovEhrdEduUserListDAO" ref="lovEhrdEduUserListDAO"
 */
public class LovEhrdEduUserListServiceImpl implements LovEhrdEduUserListService
{
    private LovEhrdEduUserListDAO lovEhrdEduUserListDAO=null;
    
    public LovEhrdEduUserListDAO getLovEhrdEduUserListDAO()
    {
        return lovEhrdEduUserListDAO;
    }
    public void setLovEhrdEduUserListDAO(LovEhrdEduUserListDAO lovEhrdEduUserListDAO)
    {
        this.lovEhrdEduUserListDAO = lovEhrdEduUserListDAO;
    }

    public List findList(LovEhrdEduUserListDTO lovEhrdEduUserListDTO, User loginUser, LovEhrdEduUserListForm lovEhrdEduUserListForm)
    {
        
        String jsonParam    = lovEhrdEduUserListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovEhrdEduUserListDAO.findList(lovEhrdEduUserListDTO, loginUser,conditionMap);
    }
}
