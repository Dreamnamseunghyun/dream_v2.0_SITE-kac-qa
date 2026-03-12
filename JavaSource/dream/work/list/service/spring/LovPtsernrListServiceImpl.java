package dream.work.list.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import dream.work.list.dao.LovPtsernrListDAO;
import dream.work.list.dto.LovPtsernrListDTO;
import dream.work.list.form.LovPtsernrListForm;
import dream.work.list.service.LovPtsernrListService;

/**
 * 투입부품시리얼 ServiceImpl
 * @author  hyosung
 * @version $Id: LovPtsernrListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovPtsernrListServiceTarget"
 * @spring.txbn id="lovPtsernrListService"
 * @spring.property name="lovPtsernrListDAO" ref="lovPtsernrListDAO"
 */
public class LovPtsernrListServiceImpl implements LovPtsernrListService
{
    /** 투입부품시리얼 DAO */
    private LovPtsernrListDAO lovPtsernrListDAO=null;
    public LovPtsernrListDAO getLovPtsernrListDAO()
    {
        return lovPtsernrListDAO;
    }
    public void setLovPtsernrListDAO(LovPtsernrListDAO lovPtsernrListDAO)
    {
        this.lovPtsernrListDAO = lovPtsernrListDAO;
    }

    public List findList(LovPtsernrListDTO lovPtsernrListDTO, User loginUser, LovPtsernrListForm lovPtsernrListForm)
    {
        
        String jsonParam    = lovPtsernrListForm.getParam();  //Condition
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
       
        return lovPtsernrListDAO.findList(lovPtsernrListDTO, loginUser,conditionMap);
    }
}