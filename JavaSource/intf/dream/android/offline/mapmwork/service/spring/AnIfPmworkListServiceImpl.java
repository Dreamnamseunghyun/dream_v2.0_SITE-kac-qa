package intf.dream.android.offline.mapmwork.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.reflect.TypeToken;

import common.util.CommonUtil;
import common.util.DateUtil;
import intf.dream.android.offline.mapmwork.dao.AnIfPmworkListDAO;
import intf.dream.android.offline.mapmwork.service.AnIfPmworkListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anIfPmworkListServiceTarget"
 * @spring.txbn id="anIfPmworkListService"
 * @spring.property name="anIfPmworkListDAO" ref="anIfPmworkListDAO"
 */
public class AnIfPmworkListServiceImpl implements AnIfPmworkListService
{
    private AnIfPmworkListDAO anIfPmworkListDAO = null;

	public AnIfPmworkListDAO getAnIfPmworkListDAO() {
		return anIfPmworkListDAO;
	}
	public void setAnIfPmworkListDAO(AnIfPmworkListDAO anIfPmworkListDAO) {
		this.anIfPmworkListDAO = anIfPmworkListDAO;
	}
	
	public List findHdrList(Map map) throws Exception
	{      
		return anIfPmworkListDAO.findHdrList(map);
	}
	public List findWocraftList(Map map) throws Exception
	{      
		return anIfPmworkListDAO.findWocraftList(map);
	}
	public List findWopartsList(Map map) throws Exception
	{      
		return anIfPmworkListDAO.findWopartsList(map);
	}
	public List findWoequipList(Map map) throws Exception
	{      
		return anIfPmworkListDAO.findWoequipList(map);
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
            
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setLongSerializationPolicy( LongSerializationPolicy.STRING );
            Gson gson = gsonBuilder.create();

            List equipList = gson.fromJson(equipJson, type);
            List craftList = gson.fromJson(craftJson, type);
            List partsList = gson.fromJson(partsJson, type);
            String wkorId = "";
            if("Y".equals(CommonUtil.convertString(map.get("isNew")))){
            	wkorId = anIfPmworkListDAO.getNextSequence("SQAWKOR_ID");
            	//insert
            	anIfPmworkListDAO.insertWorkOrder(map, wkorId);
            	anIfPmworkListDAO.insertWorkOrderLog(map, wkorId);
            	
            	anIfPmworkListDAO.changeFileSeq(map, wkorId);
            }else{
            	wkorId = CommonUtil.convertString(map.get("wkorId"));
            	//update
            	anIfPmworkListDAO.updateWorkOrder(map);
            }
            
            //하위 insert
            if(equipList.size() != 0)
            {
            	for(Object equipObj : equipList)
                {
            		Map equipMap = (Map)equipObj;
            		anIfPmworkListDAO.saveWoequip(equipMap,wkorId);
                }
            }
            
            if(craftList.size() != 0)
            {
            	for(Object craftObj : craftList)
                {
            		Map craftMap = (Map)craftObj;
            		anIfPmworkListDAO.saveWocraft(craftMap,wkorId);
                }
            }
            
            if(partsList.size() != 0)
            {
            	for(Object partsObj : partsList)
                {
            		Map partsMap = (Map)partsObj;
            		anIfPmworkListDAO.saveWoparts(partsMap,wkorId);
                }
            }
        }
        return resultQty;
	}
}

