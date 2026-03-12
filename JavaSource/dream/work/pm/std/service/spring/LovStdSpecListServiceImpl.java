package dream.work.pm.std.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.work.pm.std.dao.LovStdSpecListDAO;
import dream.work.pm.std.dto.LovStdSpecListDTO;
import dream.work.pm.std.form.LovStdSpecListForm;
import dream.work.pm.std.service.LovStdSpecListService;

/**
 * 표준재원 ServiceImpl
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @spring.bean id="lovStdSpecListServiceTarget"
 * @spring.txbn id="lovStdSpecListService"
 * @spring.property name="lovStdSpecListDAO" ref="lovStdSpecListDAO"
 */
public class LovStdSpecListServiceImpl implements LovStdSpecListService
{
    /** 표준재원 DAO */
    private LovStdSpecListDAO lovStdSpecListDAO = null;

	public LovStdSpecListDAO getLovStdSpecListDAO()
    {
        return lovStdSpecListDAO;
    }

    public void setLovStdSpecListDAO(LovStdSpecListDAO lovStdSpecListDAO)
    {
        this.lovStdSpecListDAO = lovStdSpecListDAO;
    }

	@Override
	public List findStdSpecAcList(LovStdSpecListDTO lovStdSpecListDTO, User user, LovStdSpecListForm lovStdSpecListForm) {
		String jsonParam    = lovStdSpecListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

		return lovStdSpecListDAO.findStdSpecAcList(lovStdSpecListDTO, user ,conditionMap);
	}
}