package dream.part.stk.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.part.stk.dao.LovChargListDAO;
import dream.part.stk.dto.LovChargListDTO;
import dream.part.stk.form.LovChargListForm;
import dream.part.stk.service.LovChargListService;

/**
 * 배치번호LOV ServiceImpl
 * @author  hyosung
 * @version $Id: LovChargListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovChargListServiceTarget"
 * @spring.txbn id="lovChargListService"
 * @spring.property name="lovChargListDAO" ref="lovChargListDAO"
 */
public class LovChargListServiceImpl implements LovChargListService
{
    /** 교육훈련 DAO */
    private LovChargListDAO lovChargListDAO=null;
    public LovChargListDAO getLovChargListDAO()
    {
        return lovChargListDAO;
    }
    public void setLovChargListDAO(LovChargListDAO lovChargListDAO)
    {
        this.lovChargListDAO = lovChargListDAO;
    }

    public List findList(LovChargListDTO lovChargListDTO, User loginUser, LovChargListForm lovChargListForm)
    {
        
        String jsonParam    = lovChargListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
       
        return lovChargListDAO.findList(lovChargListDTO, loginUser,conditionMap);
    }

	public String findTotalCount(LovChargListDTO lovChargListDTO, User loginUser, LovChargListForm lovChargListForm) {
		String jsonParam    = lovChargListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
       
        return lovChargListDAO.findTotalCount(lovChargListDTO, loginUser,conditionMap);
	}
}