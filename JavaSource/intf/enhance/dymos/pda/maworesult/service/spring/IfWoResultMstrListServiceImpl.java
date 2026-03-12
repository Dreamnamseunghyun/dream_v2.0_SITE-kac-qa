package intf.enhance.dymos.pda.maworesult.service.spring;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;

import org.json.simple.parser.ParseException;

import common.util.CommonUtil;
import intf.enhance.dymos.pda.maworesult.dao.IfWoResultMstrListDAO;
import intf.enhance.dymos.pda.maworesult.service.IfWoResultMstrListService;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.reflect.TypeToken;

/**
 * 작업결과 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: IfWoResultMstrListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="ifWoResultMstrListServiceTarget"
 * @spring.txbn id="ifWoResultMstrListService"
 * @spring.property name="ifWoResultMstrListDAO" ref="ifWoResultMstrListDAO"
 */
public class IfWoResultMstrListServiceImpl implements IfWoResultMstrListService
{
    private IfWoResultMstrListDAO ifWoResultMstrListDAO = null;

    public IfWoResultMstrListDAO getIfWoResultMstrListDAO() {
		return ifWoResultMstrListDAO;
	}

	public void setIfWoResultMstrListDAO(IfWoResultMstrListDAO ifWoResultMstrListDAO) {
		this.ifWoResultMstrListDAO = ifWoResultMstrListDAO;
	}

	public List findWoResultMstrList(Map map)
    {      
        List list =  ifWoResultMstrListDAO.findWoResultMstrList(map);
        List resultList = new ArrayList();
        for(Object obj : list)
        {
            Map objMap = (Map)obj;
            
            List craftList = ifWoResultMstrListDAO.findWoCraftList(objMap);
            List partList   = ifWoResultMstrListDAO.findWoPartList(objMap);
            List equipList  = ifWoResultMstrListDAO.findWoEquipList(objMap);
            
            objMap.put("CRAFT",CommonUtil.makeNullToBlank(craftList));
            objMap.put("PART",CommonUtil.makeNullToBlank(partList));
            objMap.put("EQUIP",CommonUtil.makeNullToBlank(equipList));
            
            resultList.add(objMap);
        }
        
        return list;
    }

    public int saveWoResult(List list) throws ParseException
    {
        Type type = new TypeToken<List<Map<String, String>>>(){}.getType();
        
        int resultQty  = 0;
        for(Object obj : list)
        {
            Map map = (Map)obj;
            
            //시간계산
            String workTime = "";
            String startDate = convertString(map.get("startDate"));
            String startTime = convertString(map.get("startTime")); //5분전 없을경우
            String endDate = convertString(map.get("endDate"));
            String endTime = convertString(map.get("endTime"));
            
            if(endDate.length() == 8 && endTime.length() == 4) 
            {
                //끝나는 시간
                Calendar endDay = new GregorianCalendar( ); 
                endDay.set(Integer.parseInt(endDate.substring(0, 4)), Integer.parseInt(endDate.substring(4,6)) - 1, 
                        Integer.parseInt(endDate.substring(6,8)), Integer.parseInt(endTime.substring(0,2)), 
                        Integer.parseInt(endTime.substring(2,4)));

                //시작시간이 없으면 끝나는 시간에서 5분 전을 시작시간으로 입력
                GregorianCalendar today = new GregorianCalendar( ); 
                
                if("".equals(startTime))
                {
                    GregorianCalendar today2 = new GregorianCalendar( );   
                    today2 = (GregorianCalendar)endDay.clone();
                    
                    today2.add(today2.MINUTE, -5);
                    
                    today = today2;
                }
                else
                {
                    //시작시간
                    today.set(Integer.parseInt(startDate.substring(0, 4)), Integer.parseInt(startDate.substring(4,6)) - 1, 
                            Integer.parseInt(startDate.substring(6,8)), Integer.parseInt(startTime.substring(0,2)), 
                            Integer.parseInt(startTime.substring(2,4)));
                }
                
                workTime = ((endDay.getTimeInMillis()- today.getTimeInMillis())/60000) + "";
                if(workTime == "" || "0".equals(workTime)) workTime = "1";
                
                String eMonth = (endDay.get(Calendar.MONTH)+1)+"";
                String eYear = endDay.get(Calendar.YEAR)+"";
                eMonth = eMonth.length() ==1?"0"+eMonth:eMonth;
                String eDay = (endDay.get(Calendar.DATE)+"").length()==1?"0"+endDay.get(Calendar.DATE):endDay.get(Calendar.DATE)+"";
                String eHour =(endDay.get(Calendar.HOUR_OF_DAY )+"").length()==1?"0"+endDay.get(Calendar.HOUR_OF_DAY):endDay.get(Calendar.HOUR_OF_DAY)+"";
                String eMinute = (endDay.get(Calendar.MINUTE)+"").length()==1?"0"+endDay.get(Calendar.MINUTE):endDay.get(Calendar.MINUTE)+"";
                
                String sMonth = (today.get(Calendar.MONTH)+1)+"";
                String sYear = today.get(Calendar.YEAR)+"";
                sMonth = sMonth.length() ==1?"0"+sMonth:sMonth;
                String sDay = (today.get(Calendar.DATE)+"").length()==1?"0"+today.get(Calendar.DATE):today.get(Calendar.DATE)+"";
                String sHour =(today.get(Calendar.HOUR_OF_DAY)+"").length()==1?"0"+today.get(Calendar.HOUR_OF_DAY):today.get(Calendar.HOUR_OF_DAY)+"";
                String sMinute = (today.get(Calendar.MINUTE)+"").length()==1?"0"+today.get(Calendar.MINUTE):today.get(Calendar.MINUTE)+"";
                
                startDate = sYear+sMonth+sDay;
                startTime = sHour+sMinute;
                endDate	  = eYear+eMonth+eDay;
                endTime   = eHour+eMinute;
            }

            map.put("startDate", startDate);
            map.put("startTime", startTime);
            map.put("endDate", endDate);
            map.put("endTime", endTime);
            map.put("workTime", workTime);
            
            String wkorId = convertString(map.get("wkOrId"));
            String compNo = convertString(map.get("compNo"));

            String issedParts = convertString(map.get("PART"));
            String crafts = convertString(map.get("CRAFT"));
            
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setLongSerializationPolicy( LongSerializationPolicy.STRING );
            Gson gson = gsonBuilder.create();

            List partData = gson.fromJson(issedParts, type);
            List craftData = gson.fromJson(crafts, type);

            if("".equals(wkorId) || wkorId == "null")
            {
                String woType = convertString(map.get("woType"));
                String pmType = convertString(map.get("pmType"));
                
            	if("".equals(convertString(map.get("woType")))){
            		map.put("woType", "BM");
                }
                
                if("".equals(convertString(map.get("pmType")))){
                	if(partData.size() != 0)
                    {
                        map.put("pmType", "RPL"); //PDA에서 생성된 돌발 W/O의 자재가 없으면 수리로 타입 변경
                    }
                    else
                    {
                        map.put("pmType", "RPR");
                    }
                }
            	
            	//PDA에서 생성된 Work Order면 Insert
                wkorId = ifWoResultMstrListDAO.getNextSequence("SQAWKOR_ID");
                ifWoResultMstrListDAO.insertWoResult(map, wkorId);
                ifWoResultMstrListDAO.insertEquip(map, wkorId); //Equip은 1개
            }
            else  //시스템에서 생성된 Work Order면 update
            {
                ifWoResultMstrListDAO.updateWoResult(map);
                //자재에 대한 갱신준비..
//                ifWoResultMstrListDAO.updateEquip(map);
            }
            //고장코드 저장
            //wo_type= BM이고 pm_type=RPR, RPL일대 line_stop_time,
            ifWoResultMstrListDAO.saveWoFail(map, wkorId);
            
            //Insert PDA W/O Log
            ifWoResultMstrListDAO.insertTxWorkOrder(map, wkorId);     

            if(partData.size() != 0)
            {                            
                for(Object pObj : partData)
                {
                    Map pMap = (Map)pObj;   
                    pMap.put("compNo", compNo);
                    
                    String woPartId = convertString(pMap.get("wopartId"));
                    //작업자재번호가 있다면 출고 여부 확인한다.
                    String[] ptissStatus = null;

                    if(!"".equals(woPartId)) ptissStatus= ifWoResultMstrListDAO.checkPtIss(woPartId);

                    //출고완료된 자재라면 수정 입력 안한다.
                    if(ptissStatus != null && "C".equals(ptissStatus[0])) continue;

                    //PDA에서 생성된 자재라면 입력
                    if("".equals(woPartId) || woPartId == "null")
                    {
                        //insert
                        woPartId = ifWoResultMstrListDAO.getNextSequence("SQAWOPART_ID");
                        ifWoResultMstrListDAO.insertWoPart(pMap, wkorId, woPartId);
                    }
                    else
                    {
                        //update
                        ifWoResultMstrListDAO.updateWoPart(pMap);
                    }

                    //PDA 자재 LOG 입력
                    ifWoResultMstrListDAO.insertTxPart(pMap, wkorId);
                    
                    //출고대기 자재는 업데이트, 출고취소 또는 출고확정 전이면 입력
                    //if(ptissStatus != null && "W".equals(ptissStatus[0])) ifWoResultMstrListDAO.updatePtIssList(pMap, ptissStatus[1]); //"출고대기"상태는 업데이트
                    //else ifWoResultMstrListDAO.insertPtIssList(pMap, wkorId, woPartId); 
            
                }
            }
            
            if(craftData.size() != 0)
            {
                for(Object cObj : craftData)
                {
                    Map cMap = (Map)cObj;
                    cMap.put("compNo", compNo);
                    //merge craft
                    ifWoResultMstrListDAO.saveWoCraft(cMap, map, wkorId);
                    //PDA Craft LOG
                    ifWoResultMstrListDAO.insertTxCraft(cMap, wkorId);
                }
            }
            
        }
        return resultQty;
    }

    /*public int saveWoPart(List list)
    {
        int resultQty  = 0;
        for(Object obj : list)
        {
            Map map = (Map)obj;
            resultQty =+ ifWoResultMstrListDAO.insertWoPart(map);
        }
        return resultQty;
    }*/
    
    public String convertString(Object obj)
    {
        String result = String.valueOf(obj);
        if(result == "null") result = "";
        
        return result;
    }
    
}

