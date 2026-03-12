package dream.work.pm.list.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.work.pm.list.dao.LovFInfoPointListDAO;
import dream.work.pm.list.dto.LovFInfoPointListDTO;
import dream.work.pm.list.form.LovFInfoPointListForm;
import dream.work.pm.list.service.LovFInfoPointListService;

/**
 * 기술성능기록부 점검항목 ServiceImpl
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @spring.bean id="lovFInfoPointListServiceTarget"
 * @spring.txbn id="lovFInfoPointListService"
 * @spring.property name="lovFInfoPointListDAO" ref="lovFInfoPointListDAO"
 */
public class LovFInfoPointListServiceImpl implements LovFInfoPointListService
{
    /** 표준점검항목팝업 DAO */
    private LovFInfoPointListDAO lovFInfoPointListDAO = null;

	public LovFInfoPointListDAO getLovFInfoPointListDAO()
    {
        return lovFInfoPointListDAO;
    }

    public void setLovFInfoPointListDAO(LovFInfoPointListDAO lovFInfoPointListDAO)
    {
        this.lovFInfoPointListDAO = lovFInfoPointListDAO;
    }

    public List findStdCheckPointList(LovFInfoPointListDTO lovFInfoPointListDTO, User loginUser)
    {
        List resultList = null;
        resultList = lovFInfoPointListDAO.findStdCheckPointList(lovFInfoPointListDTO,loginUser);
        
        return resultList;
    }

	@Override
	public List findStdCheckPointAcList(LovFInfoPointListDTO lovFInfoPointListDTO, User user, LovFInfoPointListForm lovFInfoPointListForm) {
		String jsonParam    = lovFInfoPointListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

		return lovFInfoPointListDAO.findStdCheckPointAcList(lovFInfoPointListDTO, user ,conditionMap);
	}
}