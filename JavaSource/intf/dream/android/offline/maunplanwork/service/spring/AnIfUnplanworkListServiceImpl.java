package intf.dream.android.offline.maunplanwork.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.reflect.TypeToken;

import common.util.CommonUtil;
import common.util.DateUtil;
import intf.dream.android.offline.maunplanwork.dao.AnIfUnplanworkListDAO;
import intf.dream.android.offline.maunplanwork.service.AnIfUnplanworkListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anIfUnplanworkListServiceTarget"
 * @spring.txbn id="anIfUnplanworkListService"
 * @spring.property name="anIfUnplanworkListDAO" ref="anIfUnplanworkListDAO"
 */
public class AnIfUnplanworkListServiceImpl implements AnIfUnplanworkListService
{
    private AnIfUnplanworkListDAO anIfUnplanworkListDAO = null;

	public AnIfUnplanworkListDAO getAnIfUnplanworkListDAO() {
		return anIfUnplanworkListDAO;
	}
	public void setAnIfUnplanworkListDAO(AnIfUnplanworkListDAO anIfUnplanworkListDAO) {
		this.anIfUnplanworkListDAO = anIfUnplanworkListDAO;
	}
	
	public int saveWorkorder(List list)  throws Exception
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

            String equipJson = CommonUtil.convertString(map.get("EQUIP"));
            String craftJson = CommonUtil.convertString(map.get("CRAFT"));
            String partsJson = CommonUtil.convertString(map.get("PARTS"));
            String failJson  = CommonUtil.convertString(map.get("FAIL"));
            
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setLongSerializationPolicy( LongSerializationPolicy.STRING );
            Gson gson = gsonBuilder.create();

            List equipList = gson.fromJson(equipJson, type);
            List craftList = gson.fromJson(craftJson, type);
            List partsList = gson.fromJson(partsJson, type);
            List failList  = gson.fromJson(failJson, type);
            String wkorId = "";
            if("Y".equals(CommonUtil.convertString(map.get("isNew")))){
            	wkorId = anIfUnplanworkListDAO.getNextSequence("SQAWKOR_ID");
            	//insert
            	anIfUnplanworkListDAO.insertWorkOrder(map, wkorId);
            	anIfUnplanworkListDAO.insertWorkOrderLog(map, wkorId);
            	//change Sequence
            	anIfUnplanworkListDAO.changeFileSeq(map, wkorId);
            	anIfUnplanworkListDAO.changeWoReqResWkorId(map, wkorId);
            }else{
            	wkorId = CommonUtil.convertString(map.get("wkorId"));
            	//update
            	anIfUnplanworkListDAO.updateWorkOrder(map);
            }

          //하위 insert
            if(equipList.size() != 0)
            {
            	for(Object equipObj : equipList)
                {
            		Map equipMap = (Map)equipObj;
            		anIfUnplanworkListDAO.saveWoequip(equipMap,wkorId);
                }
            }
            
            if(craftList.size() != 0)
            {
            	for(Object craftObj : craftList)
                {
            		Map craftMap = (Map)craftObj;
            		anIfUnplanworkListDAO.saveWocraft(craftMap,wkorId);
                }
            }
            
            if(partsList.size() != 0)
            {
            	for(Object partsObj : partsList)
                {
            		Map partsMap = (Map)partsObj;
            		anIfUnplanworkListDAO.saveWoparts(partsMap,wkorId);
                }
            }
            if(failList.size() != 0)
            {
            	for(Object failObj : failList)
                {
            		Map failMap = (Map)failObj;
            		
            		String wt = "";
                    String sd = CommonUtil.convertString(failMap.get("EQDNSTARTDATE"));
                    String st = CommonUtil.convertString(failMap.get("EQDNSTARTTIME")); //5분전 없을경우
                    String ed = CommonUtil.convertString(failMap.get("EQDNENDDATE"));
                    String et = CommonUtil.convertString(failMap.get("EQDNENDTIME"));
                    
                    wt = DateUtil.getTimeInterval(sd+st, ed+et);
                    failMap.put("WORKTIME", wt);
            		
            		anIfUnplanworkListDAO.saveWofail(failMap,wkorId);
                }
            }
        }
        return resultQty;
	}
}

