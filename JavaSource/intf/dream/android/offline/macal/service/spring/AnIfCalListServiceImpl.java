package intf.dream.android.offline.macal.service.spring;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.reflect.TypeToken;

import common.util.CommonUtil;
import intf.dream.android.offline.macal.dao.AnIfCalListDAO;
import intf.dream.android.offline.macal.service.AnIfCalListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anIfCalListServiceTarget"
 * @spring.txbn id="anIfCalListService"
 * @spring.property name="anIfCalListDAO" ref="anIfCalListDAO"
 */
public class AnIfCalListServiceImpl implements AnIfCalListService
{
    private AnIfCalListDAO anIfCalListDAO = null;

	public AnIfCalListDAO getAnIfCalListDAO() {
		return anIfCalListDAO;
	}
	public void setAnIfCalListDAO(AnIfCalListDAO anIfCalListDAO) {
		this.anIfCalListDAO = anIfCalListDAO;
	}
	
	public List findHdrList(Map map) throws Exception
	{      
		return anIfCalListDAO.findHdrList(map);
	}
	public List findWocraftList(Map map) throws Exception
	{      
		return anIfCalListDAO.findWocraftList(map);
	}
	public List findWocalibList(Map map) throws Exception
	{      
		return anIfCalListDAO.findWocalibList(map);
	}
	public List findWocalibValueList(Map map) throws Exception
	{      
		return anIfCalListDAO.findWocalibValueList(map);
	}
	public List findWoequipList(Map map) throws Exception
	{      
		return anIfCalListDAO.findWoequipList(map);
	}
	public List findWocalibStdEq(Map map) throws Exception
	{      
		return anIfCalListDAO.findWocalibStdEq(map);
	}
	public List findWocalibGnlValue(Map map) throws Exception
	{      
		return anIfCalListDAO.findWocalibGnlValue(map);
	}
	public List findWocalibSclValue(Map map) throws Exception
	{      
		return anIfCalListDAO.findWocalibSclValue(map);
	}

	public int saveWorkorder(List list)  throws Exception
	{
		Type type = new TypeToken<List<Map<String, String>>>(){}.getType();
		
		int resultQty = 0;
        
		for(Object obj : list){
			Map map = (Map)obj;
            map.put("workTime", "");
            String equipJson = CommonUtil.convertString(map.get("EQUIP"));
            String craftJson = CommonUtil.convertString(map.get("CRAFT"));
            String calibJson = CommonUtil.convertString(map.get("CALIB"));
            String calibValueJson = CommonUtil.convertString(map.get("CALIBVALUE"));
            String calibStdEqJson = CommonUtil.convertString(map.get("CALIBSTDEQ"));
            String calibGnlValueJson = CommonUtil.convertString(map.get("CALIBGNLVALUE"));
            String calibSclValueJson = CommonUtil.convertString(map.get("CALIBSCLVALUE"));
            
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setLongSerializationPolicy( LongSerializationPolicy.STRING );
            Gson gson = gsonBuilder.create();

            List equipList = gson.fromJson(equipJson, type);
            List craftList = gson.fromJson(craftJson, type);
            List calibList = gson.fromJson(calibJson, type);
            List calibValueList = gson.fromJson(calibValueJson, type);
            List calibStdEqList = gson.fromJson(calibStdEqJson, type);
            List calibGnlValueList = gson.fromJson(calibGnlValueJson, type);
            List calibSclValueList = gson.fromJson(calibSclValueJson, type);
            
            String wkorId = "";
            if("Y".equals(CommonUtil.convertString(map.get("isNew")))){
            	wkorId = anIfCalListDAO.getNextSequence("SQAWKOR_ID");
            	//insert
            	anIfCalListDAO.insertWorkOrder(map, wkorId);
            	anIfCalListDAO.insertWorkOrderLog(map, wkorId);
            	//change Sequence
            	anIfCalListDAO.changeFileSeq(map, wkorId);
            	
            }else{
            	wkorId = CommonUtil.convertString(map.get("wkorId"));
            	//update
            	anIfCalListDAO.updateWorkOrder(map);
            }
          //하위 insert
            if(equipList.size() != 0)
            {
            	for(Object equipObj : equipList)
                {
            		Map equipMap = (Map)equipObj;
            		anIfCalListDAO.saveWoequip(equipMap,wkorId);
                }
            }
            if(craftList.size() != 0)
            {
            	for(Object craftObj : craftList)
                {
            		Map craftMap = (Map)craftObj;
            		anIfCalListDAO.saveWocraft(craftMap,wkorId);
                }
            }

            if(calibList.size() != 0)
            {
            	for(Object calibObj : calibList)
                {
            		Map calibMap = (Map)calibObj;
            		anIfCalListDAO.saveWocalib(calibMap,wkorId);
                }
            }

            if(calibValueList.size() != 0)
            {
            	for(Object calibValueObj : calibValueList)
                {
            		Map calibValueMap = (Map)calibValueObj;
            		anIfCalListDAO.saveWocalibValue(calibValueMap,wkorId);
                }
            }
            if(calibStdEqList.size() != 0)
            {
            	for(Object calibStdEqObj : calibStdEqList)
                {
            		Map calibStdEqMap = (Map)calibStdEqObj;
            		anIfCalListDAO.saveWocalibStdEq(calibStdEqMap,wkorId);
                }
            }
            if(calibGnlValueList.size() != 0)
            {
            	for(Object calibGnlValueObj : calibGnlValueList)
                {
            		Map calibGnlValueMap = (Map)calibGnlValueObj;
            		anIfCalListDAO.saveWocalibGnlValue(calibGnlValueMap,wkorId);
                }
            }
            if(calibSclValueList.size() != 0)
            {
            	for(Object calibSclValueObj : calibSclValueList)
                {
            		Map calibSclValueMap = (Map)calibSclValueObj;
            		anIfCalListDAO.saveWocalibSclValue(calibSclValueMap,wkorId);
                }
            }
        }
        return resultQty;
	}
	
}

