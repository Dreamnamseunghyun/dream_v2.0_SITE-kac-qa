package dream.asset.categ.list.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;

import dream.asset.categ.list.dao.LovEqCtgAsmbListDAO;
import dream.asset.categ.list.dto.LovEqCtgAsmbListDTO;
import dream.asset.categ.list.form.LovEqCtgAsmbListForm;
import dream.asset.categ.list.service.LovEqCtgAsmbListService;

/**
 * 설비종류작업부위팝업 ServiceImpl
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 * @spring.bean id="lovEqCtgAsmbListServiceTarget"
 * @spring.txbn id="lovEqCtgAsmbListService"
 * @spring.property name="lovEqCtgAsmbListDAO" ref="lovEqCtgAsmbListDAO"
 */
public class LovEqCtgAsmbListServiceImpl implements LovEqCtgAsmbListService
{
    /** 설비종류작업부위팝업 DAO */
    private LovEqCtgAsmbListDAO lovEqCtgAsmbListDAO = null;

    public LovEqCtgAsmbListDAO getLovEqCtgAsmbListDAO() 
    {
		return lovEqCtgAsmbListDAO;
	}

	public void setLovEqCtgAsmbListDAO(LovEqCtgAsmbListDAO lovEqCtgAsmbListDAO) 
	{
		this.lovEqCtgAsmbListDAO = lovEqCtgAsmbListDAO;
	}

	public List findEqCtgAsmbList(LovEqCtgAsmbListDTO lovEqCtgAsmbListDTO, User loginUser)
    {
        List resultList = null;
        resultList = lovEqCtgAsmbListDAO.findEqCtgAsmbList(lovEqCtgAsmbListDTO,loginUser);
        
        return resultList;
    }

    @Override
    public List findEqCtgAsmbACList(LovEqCtgAsmbListDTO lovEqCtgAsmbListDTO, User loginUser, LovEqCtgAsmbListForm lovEqCtgAsmbListForm)
    {
        String jsonParam    = lovEqCtgAsmbListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

        List resultList =  lovEqCtgAsmbListDAO.findEqCtgAsmbACList(lovEqCtgAsmbListDTO, loginUser ,conditionMap);
        return resultList;
    }
}