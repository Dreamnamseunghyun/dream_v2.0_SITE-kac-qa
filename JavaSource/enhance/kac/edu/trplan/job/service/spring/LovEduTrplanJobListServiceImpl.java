package enhance.kac.edu.trplan.job.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.trplan.job.dao.LovEduTrplanJobListDAO;
import enhance.kac.edu.trplan.job.dto.LovEduTrplanJobListDTO;
import enhance.kac.edu.trplan.job.form.LovEduTrplanJobListForm;
import enhance.kac.edu.trplan.job.service.LovEduTrplanJobListService;

/**
 * LOV 직무교육훈련 ServiceImpl
 * @author  hyosung
 * @version $Id: LovEduTrplanJobListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduTrplanJobListServiceTarget"
 * @spring.txbn id="lovEduTrplanJobListService"
 * @spring.property name="lovEduTrplanJobListDAO" ref="lovEduTrplanJobListDAO"
 */
public class LovEduTrplanJobListServiceImpl implements LovEduTrplanJobListService
{
    private LovEduTrplanJobListDAO lovEduTrplanJobListDAO=null;
    
    public LovEduTrplanJobListDAO getLovEduTrplanJobListDAO()
    {
        return lovEduTrplanJobListDAO;
    }
    public void setLovEduTrplanJobListDAO(LovEduTrplanJobListDAO lovEduTrplanJobListDAO)
    {
        this.lovEduTrplanJobListDAO = lovEduTrplanJobListDAO;
    }

    public List findList(LovEduTrplanJobListDTO lovEduTrplanJobListDTO, User loginUser, LovEduTrplanJobListForm lovEduTrplanJobListForm)
    {
        
        String jsonParam    = lovEduTrplanJobListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovEduTrplanJobListDAO.findList(lovEduTrplanJobListDTO, loginUser,conditionMap);
    }
}
