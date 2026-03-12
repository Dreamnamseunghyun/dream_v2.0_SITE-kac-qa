package enhance.kac.rpt.rins.edit.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.rpt.rins.edit.dao.LovKacRptRinsEditListDAO;
import enhance.kac.rpt.rins.edit.dto.LovKacRptRinsEditListDTO;
import enhance.kac.rpt.rins.edit.form.LovKacRptRinsEditListForm;
import enhance.kac.rpt.rins.edit.service.LovKacRptRinsEditListService;

/**
 * 점검결과추가 ServiceImpl
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 * @spring.bean id="lovKacRptRinsEditListServiceTarget"
 * @spring.txbn id="lovKacRptRinsEditListService"
 * @spring.property name="lovKacRptRinsEditListDAO" ref="lovKacRptRinsEditListDAO"
 */
public class LovKacRptRinsEditListServiceImpl implements LovKacRptRinsEditListService
{
    /** 표준점검항목팝업 DAO */
    private LovKacRptRinsEditListDAO lovKacRptRinsEditListDAO = null;
    

	public LovKacRptRinsEditListDAO getLovKacRptRinsEditListDAO()
    {
        return lovKacRptRinsEditListDAO;
    }

    public void setLovKacRptRinsEditListDAO(LovKacRptRinsEditListDAO lovKacRptRinsEditListDAO)
    {
        this.lovKacRptRinsEditListDAO = lovKacRptRinsEditListDAO;
    }

	@Override
	public List findRptRinsEditAcList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user, LovKacRptRinsEditListForm lovKacRptRinsEditListForm) {
		String jsonParam    = lovKacRptRinsEditListForm.getParam();  //Condition

        Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);

		return lovKacRptRinsEditListDAO.findRptRinsEditAcList(lovKacRptRinsEditListDTO, user ,conditionMap);
	}

	@Override
	public String findTotalCount(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user, LovKacRptRinsEditListForm lovKacRptRinsEditListForm) {
		String jsonParam    = lovKacRptRinsEditListForm.getParam();  //Condition
		
		Gson gson = new Gson();
        Type type = new TypeToken<Map<String, String>>(){}.getType();
        Map<String,String> conditionMap = gson.fromJson(jsonParam, type);
        
        return lovKacRptRinsEditListDAO.findTotalCount(lovKacRptRinsEditListDTO, user ,conditionMap);
	}

	@Override
	public void insertPminsList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user,LovKacRptRinsEditListForm lovKacRptRinsEditListForm) {
    	String[] deleteRows = lovKacRptRinsEditListForm.getDeleteRows();    // sheet 내역
    	if(!CommonUtil.isNullCheck(deleteRows)) 
    	{   
    		String zpminslistId = lovKacRptRinsEditListDTO.getZpminslistId();
    		LovKacRptRinsEditListDTO pminsListDTO = new LovKacRptRinsEditListDTO();
    		List pminsList = findPminsList(lovKacRptRinsEditListDTO,user);
    		pminsListDTO = (LovKacRptRinsEditListDTO) CommonUtil.makeDetailFromList(pminsList,new LovKacRptRinsEditListDTO());
    		pminsListDTO.setZpminslistId(zpminslistId);

    		lovKacRptRinsEditListDAO.insertPminsList(pminsListDTO, user);
    		
    		LovKacRptRinsEditListDTO pmPointDTO = new LovKacRptRinsEditListDTO();
    		List<Map<String,Object>> pmPmPointlist = findPmPointId(lovKacRptRinsEditListDTO,user);
    		
    		for(Map<String, Object> pmPoint : pmPmPointlist) {
        		String zpminsPointId = lovKacRptRinsEditListDAO.getNextSequence("SQAZPMINSPOINT_ID");
    			pmPointDTO = (LovKacRptRinsEditListDTO) CommonUtil.makeDTO(pmPoint,LovKacRptRinsEditListDTO.class);
    			pmPointDTO.setZpminslistId(zpminslistId);
    			pmPointDTO.setZpminsPointId(zpminsPointId);
    			lovKacRptRinsEditListDAO.insertPminsPointList(pmPointDTO, user);
    		}
    	}
	}
	
	public List findPmPointId(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user)
	{
		return lovKacRptRinsEditListDAO.findPmPointId(lovKacRptRinsEditListDTO, user);
	}
	
	public List findPminsList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user)
	{
		return lovKacRptRinsEditListDAO.findPminsList(lovKacRptRinsEditListDTO, user);
	}
}