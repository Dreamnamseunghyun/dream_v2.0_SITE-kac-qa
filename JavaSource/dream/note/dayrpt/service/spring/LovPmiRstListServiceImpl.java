package dream.note.dayrpt.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.note.dayrpt.dao.LovPmiRstListDAO;
import dream.note.dayrpt.dto.LovPmiRstListDTO;
import dream.note.dayrpt.form.LovPmiRstListForm;
import dream.note.dayrpt.service.LovPmiRstListService;

/**
 * 점검결과추가 ServiceImpl
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @spring.bean id="lovPmiRstListServiceTarget"
 * @spring.txbn id="lovPmiRstListService"
 * @spring.property name="lovPmiRstListDAO" ref="lovPmiRstListDAO"
 */
public class LovPmiRstListServiceImpl implements LovPmiRstListService
{
    /** 표준점검항목팝업 DAO */
    private LovPmiRstListDAO lovPmiRstListDAO = null;
    

	public LovPmiRstListDAO getLovPmiRstListDAO()
    {
        return lovPmiRstListDAO;
    }

    public void setLovPmiRstListDAO(LovPmiRstListDAO lovPmiRstListDAO)
    {
        this.lovPmiRstListDAO = lovPmiRstListDAO;
    }

    public List findStdCheckPointList(LovPmiRstListDTO lovPmiRstListDTO, User loginUser)
    {
        List resultList = null;
        resultList = lovPmiRstListDAO.findStdCheckPointList(lovPmiRstListDTO,loginUser);
        
        return resultList;
    }

	@Override
	public List findStdCheckPointAcList(LovPmiRstListDTO lovPmiRstListDTO, User user, LovPmiRstListForm lovPmiRstListForm) {
		String jsonParam    = lovPmiRstListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

		return lovPmiRstListDAO.findStdCheckPointAcList(lovPmiRstListDTO, user ,conditionMap);
	}

	@Override
	public void mergePmList(LovPmiRstListDTO lovPmiRstListDTO, User user, LovPmiRstListForm lovPmiRstListForm) 
	{
		String jsonParam    = lovPmiRstListForm.getParam();  //Condition
		
		Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
		lovPmiRstListDAO.mergePmList(lovPmiRstListDTO, user ,conditionMap);
	}

	@Override
	public String findTotalCount(LovPmiRstListDTO lovPmiRstListDTO, User user, LovPmiRstListForm lovPmiRstListForm) {
		String jsonParam    = lovPmiRstListForm.getParam();  //Condition
		
		Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovPmiRstListDAO.findTotalCount(lovPmiRstListDTO, user ,conditionMap);
	}
}