package enhance.kac.edu.mng.course.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.mng.course.dao.LovEduMngCourseListDAO;
import enhance.kac.edu.mng.course.dto.LovEduMngCourseListDTO;
import enhance.kac.edu.mng.course.form.LovEduMngCourseListForm;
import enhance.kac.edu.mng.course.service.LovEduMngCourseListService;

/**
 * 교과목관리 ServiceImpl
 * @author  hyosung
 * @version $Id: LovEduMngCourseListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduMngCourseListServiceTarget"
 * @spring.txbn id="lovEduMngCourseListService"
 * @spring.property name="lovEduMngCourseListDAO" ref="lovEduMngCourseListDAO"
 */
public class LovEduMngCourseListServiceImpl implements LovEduMngCourseListService
{
    private LovEduMngCourseListDAO lovEduMngCourseListDAO=null;
    
    public LovEduMngCourseListDAO getLovEduMngCourseListDAO()
    {
        return lovEduMngCourseListDAO;
    }
    public void setLovEduMngCourseListDAO(LovEduMngCourseListDAO lovEduMngCourseListDAO)
    {
        this.lovEduMngCourseListDAO = lovEduMngCourseListDAO;
    }

    public List findList(LovEduMngCourseListDTO lovEduMngCourseListDTO, User loginUser, LovEduMngCourseListForm lovEduMngCourseListForm)
    {
        
        String jsonParam    = lovEduMngCourseListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovEduMngCourseListDAO.findList(lovEduMngCourseListDTO, loginUser,conditionMap);
    }
}
