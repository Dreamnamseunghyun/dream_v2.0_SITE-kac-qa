package enhance.kac.edu.trainrecord.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import enhance.kac.edu.trainrecord.dao.LovEduTrainRecordListDAO;
import enhance.kac.edu.trainrecord.dto.LovEduTrainRecordListDTO;
import enhance.kac.edu.trainrecord.form.LovEduTrainRecordListForm;
import enhance.kac.edu.trainrecord.service.LovEduTrainRecordListService;

/**
 * LOV 개인자격증 및 근무이력 ServiceImpl
 * @author  hyosung
 * @version $Id: LovEduTrainRecordListServiceImpl.java,v 1.5 2015/01/09 00:16:42 hyosung Exp $
 * @since   1.0
 *
 * @spring.bean id="lovEduTrainRecordListServiceTarget"
 * @spring.txbn id="lovEduTrainRecordListService"
 * @spring.property name="lovEduTrainRecordListDAO" ref="lovEduTrainRecordListDAO"
 */
public class LovEduTrainRecordListServiceImpl implements LovEduTrainRecordListService
{
    private LovEduTrainRecordListDAO lovEduTrainRecordListDAO=null;
    
    public LovEduTrainRecordListDAO getLovEduTrainRecordListDAO()
    {
        return lovEduTrainRecordListDAO;
    }
    public void setLovEduTrainRecordListDAO(LovEduTrainRecordListDAO lovEduTrainRecordListDAO)
    {
        this.lovEduTrainRecordListDAO = lovEduTrainRecordListDAO;
    }

    public List findList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User loginUser, LovEduTrainRecordListForm lovEduTrainRecordListForm)
    {
        String jsonParam    = lovEduTrainRecordListForm.getParam();
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovEduTrainRecordListDAO.findList(lovEduTrainRecordListDTO, loginUser,conditionMap);
    }
    public List findCertList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User loginUser, LovEduTrainRecordListForm lovEduTrainRecordListForm)
    {
        return lovEduTrainRecordListDAO.findCertList(lovEduTrainRecordListDTO, loginUser);
    }

    public List findWorkList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User loginUser, LovEduTrainRecordListForm lovEduTrainRecordListForm)
    {
        return lovEduTrainRecordListDAO.findWorkList(lovEduTrainRecordListDTO, loginUser);
    }
    public List findWrkgrpList(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User loginUser, LovEduTrainRecordListForm lovEduTrainRecordListForm)
    {
        return lovEduTrainRecordListDAO.findWrkgrpList(lovEduTrainRecordListDTO, loginUser);
    }
	
	public String findTotalCount(LovEduTrainRecordListDTO lovEduTrainRecordListDTO, User user,
			LovEduTrainRecordListForm lovEduTrainRecordListForm) {
		String jsonParam    = lovEduTrainRecordListForm.getParam();
        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovEduTrainRecordListDAO.findTotalCount(lovEduTrainRecordListDTO, user,conditionMap);
	}
}
