package dream.work.pm.list.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.work.pm.list.dao.LovStdWrkPointListDAO;
import dream.work.pm.list.dto.LovStdWrkPointListDTO;
import dream.work.pm.list.form.LovStdWrkPointListForm;
import dream.work.pm.list.service.LovStdWrkPointListService;

/**
 * 표준점검항목 ServiceImpl
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @spring.bean id="lovStdWrkPointListServiceTarget"
 * @spring.txbn id="lovStdWrkPointListService"
 * @spring.property name="lovStdWrkPointListDAO" ref="lovStdWrkPointListDAO"
 */
public class LovStdWrkPointListServiceImpl implements LovStdWrkPointListService
{
    /** 표준점검항목팝업 DAO */
    private LovStdWrkPointListDAO lovStdWrkPointListDAO = null;

	public LovStdWrkPointListDAO getLovStdWrkPointListDAO()
    {
        return lovStdWrkPointListDAO;
    }

    public void setLovStdWrkPointListDAO(LovStdWrkPointListDAO lovStdWrkPointListDAO)
    {
        this.lovStdWrkPointListDAO = lovStdWrkPointListDAO;
    }

    public List findStdCheckPointList(LovStdWrkPointListDTO lovStdWrkPointListDTO, User loginUser)
    {
        List resultList = null;
        resultList = lovStdWrkPointListDAO.findStdCheckPointList(lovStdWrkPointListDTO,loginUser);
        
        return resultList;
    }

	@Override
	public List findStdCheckPointAcList(LovStdWrkPointListDTO lovStdWrkPointListDTO, User user, LovStdWrkPointListForm lovStdWrkPointListForm) {
		String jsonParam    = lovStdWrkPointListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

		return lovStdWrkPointListDAO.findStdCheckPointAcList(lovStdWrkPointListDTO, user ,conditionMap);
	}
}