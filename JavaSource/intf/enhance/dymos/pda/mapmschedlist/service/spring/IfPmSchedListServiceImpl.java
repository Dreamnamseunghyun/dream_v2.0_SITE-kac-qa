package intf.enhance.dymos.pda.mapmschedlist.service.spring;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;

import common.util.CommonUtil;
import common.util.DateUtil;
import intf.enhance.dymos.pda.mapmschedlist.dao.IfPmSchedListDAO;
import intf.enhance.dymos.pda.mapmschedlist.dto.IfPmSchedCommonDTO;
import intf.enhance.dymos.pda.mapmschedlist.service.IfPmSchedListService;
import dream.work.cal.pmyear.dao.MaWoYearSchedDetailDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultMstrDetailDTO;
import dream.work.list.dto.MaWoResultPmCalDTO;
import dream.work.list.service.MaWoResultMstrDetailService;

/**
 * 월간예방일정 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: IfPmSchedListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="ifPmSchedListServiceTarget"
 * @spring.txbn id="ifPmSchedListService"
 * @spring.property name="ifPmSchedListDAO" ref="ifPmSchedListDAO"
 * @spring.property name="maWoYearSchedDetailDAO" ref="maWoYearSchedDetailDAO"
 * @spring.property name="maWoResultMstrDetailService" ref="maWoResultMstrDetailService"
 */
public class IfPmSchedListServiceImpl implements IfPmSchedListService
{
    private IfPmSchedListDAO ifPmSchedListDAO = null;

    private MaWoYearSchedDetailDAO maWoYearSchedDetailDAO = null;

    private MaWoResultMstrDetailService maWoResultMstrDetailService = null;
    
    public MaWoResultMstrDetailService getMaWoResultMstrDetailService()
    {
        return maWoResultMstrDetailService;
    }

    public void setMaWoResultMstrDetailService(
            MaWoResultMstrDetailService maWoResultMstrDetailService)
    {
        this.maWoResultMstrDetailService = maWoResultMstrDetailService;
    }

    public MaWoYearSchedDetailDAO getMaWoYearSchedDetailDAO()
    {
        return maWoYearSchedDetailDAO;
    }

    public void setMaWoYearSchedDetailDAO(
            MaWoYearSchedDetailDAO maWoYearSchedDetailDAO)
    {
        this.maWoYearSchedDetailDAO = maWoYearSchedDetailDAO;
    }

    public IfPmSchedListDAO getIfPmSchedListDAO() {
		return ifPmSchedListDAO;
	}

	public void setIfPmSchedListDAO(IfPmSchedListDAO ifPmSchedListDAO) {
		this.ifPmSchedListDAO = ifPmSchedListDAO;
	}

	public List findSchedList(Map map) throws Exception
    {      
	    IfPmSchedCommonDTO ifPmSchedCommonDTO = new IfPmSchedCommonDTO();

	    String startDate = convertString(map.get("planFromDate"));
	    String endDate	= convertString(map.get("planToDate"));
	    String currDate = DateUtil.getDate();
	    
        ifPmSchedCommonDTO.setCompNo(convertString(map.get("compNo")));
        ifPmSchedCommonDTO.setPlanFromDate(startDate);
        ifPmSchedCommonDTO.setPlanToDate(endDate);
        ifPmSchedCommonDTO.setDeptNo(convertString(map.get("deptNo")));
        ifPmSchedCommonDTO.setWkctrNo(convertString(map.get("wkCtrNo")));
        ifPmSchedCommonDTO.setEqCtgType(convertString(map.get("eqCtgType")));
        ifPmSchedCommonDTO.setEqLocNo(convertString(map.get("eqLocNo")));

        int prevDays = DateUtil.getDayInterval(startDate, currDate);
        int nextDays = DateUtil.getDayInterval(currDate, endDate);
        List list= null;
        
        /** 시작일이 30일 이전 또는 종료일이 23일 이후면 전체스케쥴에서 검색 */
        if(prevDays > 30 || nextDays  > 23)  
        	list =  ifPmSchedListDAO.findSchedList(ifPmSchedCommonDTO);
        else 
        	list = ifPmSchedListDAO.find4WoSchedList(ifPmSchedCommonDTO);

      List resultList = new ArrayList();
      ArrayList wkorIdArr = new ArrayList();
      StringBuffer wkorIdbuf = new StringBuffer();
      int cnt = 0;
      
      
      if(list.size() >0){

    	  for(Object obj : list)
	      {
	          Map objMap = (Map)obj;
	          String wkorId = convertString(objMap.get("wkorId"));
	          if(cnt==0) wkorIdbuf.append("'"+wkorId+"'");
	          else wkorIdbuf.append(",'"+wkorId+"'");
	        	  
	          cnt++;
	      }
	      
	      List pointList = ifPmSchedListDAO.findPointList(wkorIdbuf.toString(),ifPmSchedCommonDTO);
	      List equipList = ifPmSchedListDAO.findEquipList(wkorIdbuf.toString(),ifPmSchedCommonDTO);
	      
	      for(Object obj : list)
	      {
	    	  Map objMap = (Map)obj;
	    	  
	    	  String woWkorId = convertString(objMap.get("wkorId"));
	    	  List resultPntList = new ArrayList();
	    	  List resultEquipList = new ArrayList();
	    	  
	    	  for(Object pointObj : pointList)
	    	  {
	    		  Map pointObjMap = (Map)pointObj;
	    		  String wkorId = convertString(pointObjMap.get("wkorId"));
	    		  if(woWkorId.equals(wkorId)) resultPntList.add(pointObj);
	    	  }
	    	  
	    	  for(Object equipObj : equipList)
	    	  {
	    		  Map equipObjMap = (Map)equipObj;
	    		  String wkorId = convertString(equipObjMap.get("wkorId"));
	    		  if(woWkorId.equals(wkorId)) resultEquipList.add(equipObj);
	    	  }
	    	  
	    	  objMap.put("POINT",CommonUtil.makeNullToBlank(resultPntList));
	          objMap.put("EQUIP",CommonUtil.makeNullToBlank(resultEquipList));
	      
	        resultList.add(objMap);
	      }
      }
      
      
      return list;
      
    }
	
	
	public List findAllSchedList(Map map) throws Exception
    {      
	    IfPmSchedCommonDTO ifPmSchedCommonDTO = new IfPmSchedCommonDTO();

	    String startDate = convertString(map.get("planFromDate"));
	    String endDate	= convertString(map.get("planToDate"));
	    String currDate = DateUtil.getDate();
	    
        ifPmSchedCommonDTO.setCompNo(convertString(map.get("compNo")));
        ifPmSchedCommonDTO.setPlanFromDate(convertString(map.get("planFromDate")));
        ifPmSchedCommonDTO.setPlanToDate(convertString(map.get("planToDate")));
        ifPmSchedCommonDTO.setDeptNo(convertString(map.get("deptNo")));
        ifPmSchedCommonDTO.setWkctrNo(convertString(map.get("wkCtrNo")));
        ifPmSchedCommonDTO.setEqCtgType(convertString(map.get("eqCtgType")));
        ifPmSchedCommonDTO.setEqLocNo(convertString(map.get("eqLocNo")));
        
        int prevDays = DateUtil.getDayInterval(startDate, currDate);
        int nextDays = DateUtil.getDayInterval(currDate, endDate);
        List list= null;
        
        /** 시작일이 30일 이전 또는 종료일이 23일 이후면 전체스케쥴에서 검색 */
        if(prevDays > 30 || nextDays  > 23)  
        	list =  ifPmSchedListDAO.findAllSchedList(ifPmSchedCommonDTO);
        else 
        	list = ifPmSchedListDAO.findAll4WoSchedList(ifPmSchedCommonDTO);

        return list;
      
    }


    public int updatePoint(List list) throws Exception
    {
        int resultQty  = 0;
        MaWoResultMstrCommonDTO maWoResultMstrCommonDTO = new MaWoResultMstrCommonDTO();
        for(Object obj : list)
        {
            Map map = (Map)obj;
            
            //시간계산
            String workTime = "";
            String startDate = convertString(map.get("scanDate"));
            String startTime = convertString(map.get("scanTime")); //5분전 없을경우
            String endDate = convertString(map.get("actualDate"));
            String endTime = convertString(map.get("actualTime"));
            
            if(endDate.length() == 8 && endTime.length() == 4) 
            {
                //끝나는 시간
                Calendar endDay = new GregorianCalendar( ); 
                endDay.set(Integer.parseInt(endDate.substring(0, 4)), Integer.parseInt(endDate.substring(4,6))-1, 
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
                    today.set(Integer.parseInt(startDate.substring(0, 4)), Integer.parseInt(startDate.substring(4,6))-1, 
                            Integer.parseInt(startDate.substring(6,8)), Integer.parseInt(startTime.substring(0,2)), 
                            Integer.parseInt(startTime.substring(2,4)));
                }
                
                workTime = ((endDay.getTimeInMillis()- today.getTimeInMillis())/60000) + "";
                if(workTime == "" || "0".equals(workTime)) workTime = "1";

                String eMonth = (endDay.get(Calendar.MONTH)+1) + "";     
                String eYear = endDay.get(Calendar.YEAR)+"";
                eMonth = eMonth.length() ==1?"0"+eMonth:eMonth;
                String eDay = (endDay.get(Calendar.DATE)+"").length()==1?"0"+endDay.get(Calendar.DATE):endDay.get(Calendar.DATE)+"";
                String eHour =(endDay.get(Calendar.HOUR_OF_DAY )+"").length()==1?"0"+endDay.get(Calendar.HOUR_OF_DAY):endDay.get(Calendar.HOUR_OF_DAY)+"";
                String eMinute = (endDay.get(Calendar.MINUTE)+"").length()==1?"0"+endDay.get(Calendar.MINUTE):endDay.get(Calendar.MINUTE)+"";
                
                String sMonth = (today.get(Calendar.MONTH)+1) + "";         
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

            ifPmSchedListDAO.updatePmSched(map); // 스캐줄 완료 

            resultQty =+ ifPmSchedListDAO.updatePoint(map); //점검 업로드
            
            //scanTime(start_time), actualTime(end_time)은 TAWORKORDER , 교대조(shiftType) 입력.
            ifPmSchedListDAO.updateWorkOrder(map);  
            
            ifPmSchedListDAO.updateWoCraft(map);
            
            String pmPointRsltStatus = convertString(map.get("pmPointRsltStatus"));
            if(!"GD".equals(pmPointRsltStatus)) ifPmSchedListDAO.mergeAbnormalRslt(map);
            else ifPmSchedListDAO.deleteAbnormalRslt(map);
            
            //PDA POINT LOG
            ifPmSchedListDAO.insertPdaWoPoint(map);
            String userId = ifPmSchedListDAO.getUserId(map);
            
            String wkOrId = convertString(map.get("wkOrId"));
            String compNo = convertString(map.get("compNo"));
            if(!"".equals(wkOrId))
            {   
                maWoResultMstrCommonDTO.setWkOrId(wkOrId);
                maWoResultMstrCommonDTO.setCompNo(compNo);
                MaWoResultMstrDetailDTO maWoResultMstrDetailDTO = maWoResultMstrDetailService.findDetail(maWoResultMstrCommonDTO);
                MaWoResultPmCalDTO maWoResultPmCalDTO = new MaWoResultPmCalDTO();
                maWoResultMstrDetailDTO.setCompNo(compNo);
                maWoResultMstrDetailDTO.setEnterBy(userId);
                
                //완료가 아니면 완료 시킴
                if(!"C".equals(maWoResultMstrDetailDTO.getWoStatusId())&&maWoResultMstrDetailDTO.getWkOrId()!=null&&!"".equals(maWoResultMstrDetailDTO.getWkOrId())){
                	maWoResultMstrDetailService.completeDetail(maWoResultMstrDetailDTO, maWoResultPmCalDTO);
                }
            }
        }
        return resultQty;
    }
    
    public String convertString(Object obj)
    {
        String result = String.valueOf(obj);
        if(result == "null") result = "";
        
        return result;
    }
}

