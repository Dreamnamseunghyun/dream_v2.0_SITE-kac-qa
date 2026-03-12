package enhance.kac.edu.course.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.course.dao.LovEduCourseListDAO;
import enhance.kac.edu.course.dto.LovEduCourseListDTO;
import enhance.kac.edu.course.form.LovEduCourseListForm;
import enhance.kac.edu.course.service.LovEduCourseListService;

/**
 * 교육훈련과정 ServiceImpl
 * @author  hyosung
 * @version $Id: LovEduCourseListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduCourseListServiceTarget"
 * @spring.txbn id="lovEduCourseListService"
 * @spring.property name="lovEduCourseListDAO" ref="lovEduCourseListDAO"
 */
public class LovEduCourseListServiceImpl implements LovEduCourseListService
{
    /** 교육훈련 DAO */
    private LovEduCourseListDAO lovEduCourseListDAO=null;
    public LovEduCourseListDAO getLovEduCourseListDAO()
    {
        return lovEduCourseListDAO;
    }
    public void setLovEduCourseListDAO(LovEduCourseListDAO lovEduCourseListDAO)
    {
        this.lovEduCourseListDAO = lovEduCourseListDAO;
    }

    public List findList(LovEduCourseListDTO lovEduCourseListDTO, User loginUser, LovEduCourseListForm lovEduCourseListForm)
    {
        
        String jsonParam    = lovEduCourseListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
       
        return lovEduCourseListDAO.findList(lovEduCourseListDTO, loginUser,conditionMap);
    }
    

    public String findTotalCount(LovEduCourseListDTO lovEduCourseListDTO, User user, LovEduCourseListForm lovEduCourseListForm)
    {
        String jsonParam    = lovEduCourseListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

        return lovEduCourseListDAO.findTotalCount(lovEduCourseListDTO, user,conditionMap);
    }
}