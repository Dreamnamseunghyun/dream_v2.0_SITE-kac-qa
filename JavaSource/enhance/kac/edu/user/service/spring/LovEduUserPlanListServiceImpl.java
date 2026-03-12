package enhance.kac.edu.user.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.user.dao.LovEduUserPlanListDAO;
import enhance.kac.edu.user.dto.LovEduUserPlanListDTO;
import enhance.kac.edu.user.form.LovEduUserPlanListForm;
import enhance.kac.edu.user.service.LovEduUserPlanListService;

/**
 * LOV 초기교육완료목록 ServiceImpl
 * @author  hyosung
 * @version $Id: LovEduUserPlanListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduUserPlanListServiceTarget"
 * @spring.txbn id="lovEduUserPlanListService"
 * @spring.property name="lovEduUserPlanListDAO" ref="lovEduUserPlanListDAO"
 */
public class LovEduUserPlanListServiceImpl implements LovEduUserPlanListService
{
    private LovEduUserPlanListDAO lovEduUserPlanListDAO=null;
    
    public LovEduUserPlanListDAO getLovEduUserPlanListDAO()
    {
        return lovEduUserPlanListDAO;
    }
    public void setLovEduUserPlanListDAO(LovEduUserPlanListDAO lovEduUserPlanListDAO)
    {
        this.lovEduUserPlanListDAO = lovEduUserPlanListDAO;
    }

    public List findList(LovEduUserPlanListDTO lovEduUserPlanListDTO, User loginUser, LovEduUserPlanListForm lovEduUserPlanListForm)
    {
        
        String jsonParam    = lovEduUserPlanListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovEduUserPlanListDAO.findList(lovEduUserPlanListDTO, loginUser,conditionMap);
    }
}
