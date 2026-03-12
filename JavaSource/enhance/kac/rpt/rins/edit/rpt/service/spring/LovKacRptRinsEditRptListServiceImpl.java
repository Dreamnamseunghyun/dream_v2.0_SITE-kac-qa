package enhance.kac.rpt.rins.edit.rpt.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.rpt.rins.edit.rpt.dao.LovKacRptRinsEditRptListDAO;
import enhance.kac.rpt.rins.edit.rpt.dto.LovKacRptRinsEditRptListDTO;
import enhance.kac.rpt.rins.edit.rpt.form.LovKacRptRinsEditRptListForm;
import enhance.kac.rpt.rins.edit.rpt.service.LovKacRptRinsEditRptListService;

/**
 * 점검결과추가 ServiceImpl
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @spring.bean id="lovKacRptRinsEditRptListServiceTarget"
 * @spring.txbn id="lovKacRptRinsEditRptListService"
 * @spring.property name="lovKacRptRinsEditRptListDAO" ref="lovKacRptRinsEditRptListDAO"
 */
public class LovKacRptRinsEditRptListServiceImpl implements LovKacRptRinsEditRptListService
{
    /** 표준점검항목팝업 DAO */
    private LovKacRptRinsEditRptListDAO lovKacRptRinsEditRptListDAO = null;
    

	public LovKacRptRinsEditRptListDAO getLovKacRptRinsEditRptListDAO()
    {
        return lovKacRptRinsEditRptListDAO;
    }

    public void setLovKacRptRinsEditRptListDAO(LovKacRptRinsEditRptListDAO lovKacRptRinsEditRptListDAO)
    {
        this.lovKacRptRinsEditRptListDAO = lovKacRptRinsEditRptListDAO;
    }

	@Override
	public List findRptRinsEditAcList(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user, LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm) {
		String jsonParam    = lovKacRptRinsEditRptListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

		return lovKacRptRinsEditRptListDAO.findRptRinsEditAcList(lovKacRptRinsEditRptListDTO, user ,conditionMap);
	}

	@Override
	public String findTotalCount(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user, LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm) {
		String jsonParam    = lovKacRptRinsEditRptListForm.getParam();  //Condition
		
		Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovKacRptRinsEditRptListDAO.findTotalCount(lovKacRptRinsEditRptListDTO, user ,conditionMap);
	}

	@Override
	public void mergeZpminsList(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user,LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm) {
		String jsonParam    = lovKacRptRinsEditRptListForm.getParam();  //Condition
		
        String[] selectRows = lovKacRptRinsEditRptListForm.getSelectRows();
        if(!CommonUtil.isNullCheck(selectRows))
        {
            for(String id : selectRows)
            {	
            	String zinsUpdRptPmId = lovKacRptRinsEditRptListDAO.getNextSequence("SQAZINSUPDRPTPM_ID");
            	lovKacRptRinsEditRptListDTO.setZinsUpdRptPmId(zinsUpdRptPmId);
            	lovKacRptRinsEditRptListDTO.setZpminsListId(id);
                lovKacRptRinsEditRptListDAO.mergeZpminsList(lovKacRptRinsEditRptListDTO, user); 
            }
        }
	}
	
}