package enhance.kac.edu.course.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.course.dao.LovEduCourseCertListDAO;
import enhance.kac.edu.course.dto.LovEduCourseCertListDTO;
import enhance.kac.edu.course.form.LovEduCourseCertListForm;
import enhance.kac.edu.course.service.LovEduCourseCertListService;

/**
 * 교육훈련과정 ServiceImpl
 * @author  hyosung
 * @version $Id: LovEduCourseCertListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduCourseCertListServiceTarget"
 * @spring.txbn id="lovEduCourseCertListService"
 * @spring.property name="lovEduCourseCertListDAO" ref="lovEduCourseCertListDAO"
 */
public class LovEduCourseCertListServiceImpl implements LovEduCourseCertListService
{
    /** 교육훈련 자격증 DAO */
    private LovEduCourseCertListDAO lovEduCourseCertListDAO=null;
    public LovEduCourseCertListDAO getLovEduCourseCertListDAO()
    {
        return lovEduCourseCertListDAO;
    }
    public void setLovEduCourseCertListDAO(LovEduCourseCertListDAO lovEduCourseCertListDAO)
    {
        this.lovEduCourseCertListDAO = lovEduCourseCertListDAO;
    }

    public List findList(LovEduCourseCertListDTO lovEduCourseCertListDTO, User loginUser, LovEduCourseCertListForm lovEduCourseCertListForm)
    {
        
        String jsonParam    = lovEduCourseCertListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
       
        return lovEduCourseCertListDAO.findList(lovEduCourseCertListDTO, loginUser,conditionMap);
    }
    
    public String findTotalCount(LovEduCourseCertListDTO lovEduCourseCertListDTO, User user)
    {
        return lovEduCourseCertListDAO.findTotalCount(lovEduCourseCertListDTO, user);
    }
  
}