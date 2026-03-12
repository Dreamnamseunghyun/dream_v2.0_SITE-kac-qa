package dream.note.dayrpt.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.note.dayrpt.dao.LovPmiSchedListDAO;
import dream.note.dayrpt.dto.LovPmiSchedListDTO;
import dream.note.dayrpt.form.LovPmiSchedListForm;
import dream.note.dayrpt.service.LovPmiSchedListService;

/**
 * 점검결과추가 ServiceImpl
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @spring.bean id="lovPmiSchedListServiceTarget"
 * @spring.txbn id="lovPmiSchedListService"
 * @spring.property name="lovPmiSchedListDAO" ref="lovPmiSchedListDAO"
 */
public class LovPmiSchedListServiceImpl implements LovPmiSchedListService
{
    /** 표준점검항목팝업 DAO */
    private LovPmiSchedListDAO lovPmiSchedListDAO = null;

	public LovPmiSchedListDAO getLovPmiSchedListDAO()
    {
        return lovPmiSchedListDAO;
    }

    public void setLovPmiSchedListDAO(LovPmiSchedListDAO lovPmiSchedListDAO)
    {
        this.lovPmiSchedListDAO = lovPmiSchedListDAO;
    }

    public List findStdCheckPointList(LovPmiSchedListDTO lovPmiSchedListDTO, User loginUser)
    {
        List resultList = null;
        resultList = lovPmiSchedListDAO.findStdCheckPointList(lovPmiSchedListDTO,loginUser);
        
        return resultList;
    }

	@Override
	public List findStdCheckPointAcList(LovPmiSchedListDTO lovPmiSchedListDTO, User user, LovPmiSchedListForm lovPmiSchedListForm) {
		String jsonParam    = lovPmiSchedListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

		return lovPmiSchedListDAO.findStdCheckPointAcList(lovPmiSchedListDTO, user ,conditionMap);
	}

	@Override
	public void mergePmList(LovPmiSchedListDTO lovPmiSchedListDTO, User user, LovPmiSchedListForm lovPmiSchedListForm) {
		String jsonParam    = lovPmiSchedListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

		lovPmiSchedListDAO.mergePmList(lovPmiSchedListDTO, user ,conditionMap);
	}

	@Override
	public String findTotalCount(LovPmiSchedListDTO lovPmiSchedListDTO, User user,LovPmiSchedListForm lovPmiSchedListForm) {
		String jsonParam    = lovPmiSchedListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

		return lovPmiSchedListDAO.findTotalCount(lovPmiSchedListDTO, user ,conditionMap);
	}
}