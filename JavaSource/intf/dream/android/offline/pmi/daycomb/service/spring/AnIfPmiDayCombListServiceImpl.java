package intf.dream.android.offline.pmi.daycomb.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.reflect.TypeToken;

import common.util.CommonUtil;
import common.util.DateUtil;
import intf.dream.android.offline.pmi.daycomb.dao.AnIfPmiDayCombListDAO;
import intf.dream.android.offline.pmi.daycomb.service.AnIfPmiDayCombListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anIfPmiDayCombListServiceTarget"
 * @spring.txbn id="anIfPmiDayCombListService"
 * @spring.property name="anIfPmiDayCombListDAO" ref="anIfPmiDayCombListDAO"
 */
public class AnIfPmiDayCombListServiceImpl implements AnIfPmiDayCombListService
{
    private AnIfPmiDayCombListDAO anIfPmiDayCombListDAO = null;
	public AnIfPmiDayCombListDAO getAnIfPmiDayCombListDAO() {
		return anIfPmiDayCombListDAO;
	}
	public void setAnIfPmiDayCombListDAO(AnIfPmiDayCombListDAO anIfPmiDayCombListDAO) {
		this.anIfPmiDayCombListDAO = anIfPmiDayCombListDAO;
	}
	
	public List findSchedList(Map map) throws Exception
	{      
		return anIfPmiDayCombListDAO.findSchedList(map);
	}
	public List findPmlstList(Map map) throws Exception
	{      
		return anIfPmiDayCombListDAO.findPmlstList(map);
	}
	public List findPmequipList(Map map) throws Exception
	{      
		return anIfPmiDayCombListDAO.findPmequipList(map);
	}
	public List findPmpointList(Map map) throws Exception
	{      
		return anIfPmiDayCombListDAO.findPmpointList(map);
	}
	
	public int saveInsdList(List list)  throws Exception
	{
        Type type = new TypeToken<List<Map<String, String>>>(){}.getType();
		int resultQty = 0;
		
		for(Object obj : list){
			Map map = (Map)obj;
			
			//시간계산
            String workTime = "";
            String startDate = CommonUtil.convertString(map.get("startDate"));
            String startTime = CommonUtil.convertString(map.get("startTime")); //5분전 없을경우
            String endDate = CommonUtil.convertString(map.get("endDate"));
            String endTime = CommonUtil.convertString(map.get("endTime"));
            
            workTime = DateUtil.getTimeInterval(startDate+startTime, endDate+endTime);
            map.put("workTime", workTime);
            
            String userId = CommonUtil.convertString(map.get("userId"));
            String pminsdlistId = CommonUtil.convertString(map.get("pminsdlistId"));
            String compNo = CommonUtil.convertString(map.get("compNo"));
            
            String wopointJson = CommonUtil.convertString(map.get("POINT"));
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setLongSerializationPolicy( LongSerializationPolicy.STRING );
            Gson gson = gsonBuilder.create();
            
            List wopointList = gson.fromJson(wopointJson, type);
            
            if(wopointList.size() != 0)
            {
            	for(Object pointObj : wopointList)
                {
            		Map pointMap = (Map)pointObj;   
            		String pmPointRsltStatus = CommonUtil.convertString(pointMap.get("PM_POINT_RSLT_STATUS"));
            		String pminsdpointId = "";
            		pminsdpointId = anIfPmiDayCombListDAO.getInsdpoint(pointMap);
            		if("".equals(pminsdpointId)){
            			pminsdpointId = anIfPmiDayCombListDAO.getNextSequence("SQAPMINSDPOINT_ID");
            		}
            		
            		anIfPmiDayCombListDAO.saveInsdpoint(pointMap,pminsdpointId); //점검 업로드
            		
                    if(!"GD".equals(pmPointRsltStatus)) anIfPmiDayCombListDAO.mergeAbnormalRslt(pointMap,pminsdpointId);
                }
            }
            
            anIfPmiDayCombListDAO.updatePmSched(map);
            anIfPmiDayCombListDAO.updatePmPointSchedStatus(map);
            anIfPmiDayCombListDAO.executePmUpdate(map);
            anIfPmiDayCombListDAO.updatePminsdList(map);
        }
        return resultQty;
	}
}

