package intf.dream.android.online.pmi.daycomb.service.spring;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.reflect.TypeToken;

import common.bean.User;
import common.util.CommonUtil;
import common.util.DateUtil;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.pm.list.dao.WorkPmiDInsDetailDAO;
import dream.work.pm.list.dao.WorkPmiDInsPointDetailDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListDInsPointDetailDTO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsDetailDTO;
import dream.work.pm.list.dto.WorkPmiDInsPointDetailDTO;
import dream.work.pm.list.service.WorkPmListDInsPointDetailService;
import dream.work.pm.list.service.WorkPmiDInsDetailService;
import dream.work.pm.list.service.WorkPmiDInsPointListService;
import intf.dream.android.online.pmi.daycomb.dao.AnOnPmiDayCombListDAO;
import intf.dream.android.online.pmi.daycomb.service.AnOnPmiDayCombListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anOnPmiDayCombListServiceTarget"
 * @spring.txbn id="anOnPmiDayCombListService"
 * @spring.property name="anOnPmiDayCombListDAO" ref="anOnPmiDayCombListDAO"
 * @spring.property name="workPmiDInsDetailDAO" ref="workPmiDInsDetailDAO"
 * @spring.property name="workPmiDInsPointDetailDAO" ref="workPmiDInsPointDetailDAO"
 * @spring.property name="workPmiDInsPointListService" ref="workPmiDInsPointListService"
 * @spring.property name="workPmiDInsDetailService" ref="workPmiDInsDetailService"
 * @spring.property name="workPmListDInsPointDetailService" ref="workPmListDInsPointDetailService"
 */
public class AnOnPmiDayCombListServiceImpl implements AnOnPmiDayCombListService
{
    private AnOnPmiDayCombListDAO anOnPmiDayCombListDAO = null;
    private WorkPmiDInsDetailDAO workPmiDInsDetailDAO = null;
    private WorkPmiDInsDetailService workPmiDInsDetailService = null;
    private WorkPmiDInsPointDetailDAO workPmiDInsPointDetailDAO = null;
    private WorkPmiDInsPointListService workPmiDInsPointListService = null;
    private WorkPmListDInsPointDetailService workPmListDInsPointDetailService = null;
    
	public WorkPmListDInsPointDetailService getWorkPmListDInsPointDetailService() {
		return workPmListDInsPointDetailService;
	}
	public void setWorkPmListDInsPointDetailService(WorkPmListDInsPointDetailService workPmListDInsPointDetailService) {
		this.workPmListDInsPointDetailService = workPmListDInsPointDetailService;
	}
	public WorkPmiDInsDetailService getWorkPmiDInsDetailService() {
		return workPmiDInsDetailService;
	}
	public void setWorkPmiDInsDetailService(WorkPmiDInsDetailService workPmiDInsDetailService) {
		this.workPmiDInsDetailService = workPmiDInsDetailService;
	}
	public WorkPmiDInsPointListService getWorkPmiDInsPointListService()
    {
        return workPmiDInsPointListService;
    }
    public void setWorkPmiDInsPointListService(
            WorkPmiDInsPointListService workPmiDInsPointListService)
    {
        this.workPmiDInsPointListService = workPmiDInsPointListService;
    }
    public WorkPmiDInsDetailDAO getWorkPmiDInsDetailDAO() {
		return workPmiDInsDetailDAO;
	}
	public void setWorkPmiDInsDetailDAO(WorkPmiDInsDetailDAO workPmiDInsDetailDAO) {
		this.workPmiDInsDetailDAO = workPmiDInsDetailDAO;
	}
	public WorkPmiDInsPointDetailDAO getWorkPmiDInsPointDetailDAO() {
		return workPmiDInsPointDetailDAO;
	}
	public void setWorkPmiDInsPointDetailDAO(
			WorkPmiDInsPointDetailDAO workPmiDInsPointDetailDAO) {
		this.workPmiDInsPointDetailDAO = workPmiDInsPointDetailDAO;
	}
	public AnOnPmiDayCombListDAO getAnOnPmiDayCombListDAO() {
		return anOnPmiDayCombListDAO;
	}
	public void setAnOnPmiDayCombListDAO(AnOnPmiDayCombListDAO anOnPmiDayCombListDAO) {
		this.anOnPmiDayCombListDAO = anOnPmiDayCombListDAO;
	}
	
	public List findPmiDayCombList(Map map) throws Exception
	{      
		return anOnPmiDayCombListDAO.findPmiDayCombList(map);
	}
	public List findPointList(Map map) throws Exception
	{      
		return anOnPmiDayCombListDAO.findPointList(map);
	}
	public List findPreviousPointList(Map map) throws Exception
	{      
		return anOnPmiDayCombListDAO.findPreviousPointList(map);
	}
	public List findRotationCount(Map map) throws Exception
	{      
		return anOnPmiDayCombListDAO.findRotationCount(map);
	}
	public List findPointHistList(Map map) throws Exception
	{      
		return anOnPmiDayCombListDAO.findPointHistList(map);
	}
	public List findWoPointCount(Map map) throws Exception
	{      
		return anOnPmiDayCombListDAO.findWoPointCount(map);
	}
	public List findStatus(Map map) throws Exception
	{      
		return anOnPmiDayCombListDAO.findStatus(map);
	}
	public synchronized int updateIsStarted(Map map) throws Exception
	{      
		return anOnPmiDayCombListDAO.updateIsStarted(map);
	}
	
	public int insertPoint(List list)  throws Exception
	{
		int resultQty = 0;
		MaWoResultMstrCommonDTO maWoResultMstrCommonDTO = new MaWoResultMstrCommonDTO();

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmiDayCombListDAO.insertPoint(map);
			
			String wopointCount = anOnPmiDayCombListDAO.getWopointCount(map);
			String pmpointCount = anOnPmiDayCombListDAO.getPmpointCount(map);
			
			if("1".equals(wopointCount)){
				//시작시간 업데이트
				anOnPmiDayCombListDAO.updateStartDate(map);
			}
			if(pmpointCount.equals(wopointCount)){
				//종료시간, 작업시간 업데이트
				anOnPmiDayCombListDAO.updateEndDate(map);
				//완료
				String userId = CommonUtil.convertString(map.get("userId"));
	            String pminsdlistId = CommonUtil.convertString(map.get("pminsdlistId"));
	            String compNo = CommonUtil.convertString(map.get("compNo"));
	            
	            if(!"".equals(pminsdlistId))
	            {
	            	//이상점검 insert 
	    			if(!"GD".equals(CommonUtil.convertString(map.get("resultStatus")))){
	    				anOnPmiDayCombListDAO.mergeAbnormalRslt(map);
	    				
	    			}
	            	
            		if ("Y".equals(CommonUtil.convertString(map.get("isComplete")))) {

                        // 확정시 TAPMINSDLIST.PM_POINT_RSLT_STATUS 값 변경
                        // 점검항목중에 이상이 하나라도 있으면 BD로 갱신하고 하나도 없으면 GD로 갱신.
                        WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
                        workPmiDInsCommonDTO.setPmInsDListId(pminsdlistId);
                        User user = new User();
                        user.setCompNo(compNo);
                        user.setUserId(userId);
                        
                        boolean isGood = true;
                        List<Map> workPmiPointList = workPmiDInsPointListService.findList(workPmiDInsCommonDTO, user);
                        
                        for(Map pointMap : workPmiPointList) 
                        {
                            if("BD".equals(String.valueOf(pointMap.get("pmPointRsltStatus"))))
                                isGood = false;
                        }
                        
                        if(isGood)
                            map.put("listPmPointRsltStatus", "GD");
                        else
                            map.put("listPmPointRsltStatus", "BD");
                        
            			//완료
            			anOnPmiDayCombListDAO.updatePmSched(map);
            			anOnPmiDayCombListDAO.updatePmPointSchedStatus(map);
            			anOnPmiDayCombListDAO.executePmUpdate(map);
            			anOnPmiDayCombListDAO.updatePminsList(map);
					}else {
            			anOnPmiDayCombListDAO.updateOnlySavePmSched(map);
            			anOnPmiDayCombListDAO.updateOnlySavePmPointSchedStatus(map);
            			anOnPmiDayCombListDAO.updateOnlySavePminsList(map);
					}
	            }
			}
		}
		return resultQty;
	}
	
	public int updatePoint(List list)  throws Exception
	{
		int resultQty = 0;
		for(Object obj : list){
			Map map = (Map)obj;
			
			String isListStatus = anOnPmiDayCombListDAO.getListStatus(map);
			if("C".equals(isListStatus)) continue;
			
			anOnPmiDayCombListDAO.updatePoint(map);
			
            if(!"".equals(CommonUtil.convertString(map.get("pminsdlistId"))))
            {
            	int rsltValueCnt = anOnPmiDayCombListDAO.findRsltValueCnt(CommonUtil.convertString(map.get("compNo")), CommonUtil.convertString(map.get("pminsdlistId")));

            	if(rsltValueCnt == 0)
            	{
                    String workTime = "";
                    String startDate = CommonUtil.convertString(map.get("startDate"));
                    String startTime = CommonUtil.convertString(map.get("startTime")); //5분전 없을경우
                    String endDate = CommonUtil.convertString(map.get("endDate"));
                    String endTime = CommonUtil.convertString(map.get("endTime"));
                    
                    workTime = DateUtil.getTimeInterval(startDate+startTime, endDate+endTime);
                    map.put("workTime", workTime);
            		if ("Y".equals(CommonUtil.convertString(map.get("isComplete")))) {

                        // 확정시 TAPMINSDLIST.PM_POINT_RSLT_STATUS 값 변경
                        // 점검항목중에 이상이 하나라도 있으면 BD로 갱신하고 하나도 없으면 GD로 갱신.
                        WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
                        workPmiDInsCommonDTO.setPmInsDListId(CommonUtil.convertString(map.get("pminsdlistId")));
                        
                        User user = new User();
                        user.setCompNo(CommonUtil.convertString(map.get("compNo")));
                        user.setUserId(CommonUtil.convertString(map.get("userId")));
                        
                        boolean isGood = true;
                        List<Map> workPmiPointList = workPmiDInsPointListService.findList(workPmiDInsCommonDTO, user);
                        
                        for(Map pointMap : workPmiPointList) 
                        {
                            if("BD".equals(String.valueOf(pointMap.get("pmPointRsltStatus"))))
                                isGood = false;
                        }
                        
                        if(isGood)
                            map.put("listPmPointRsltStatus", "GD");
                        else
                            map.put("listPmPointRsltStatus", "BD");
                        
            			//완료
//            			anOnPmiDayCombListDAO.updatePmSched(map);
            			anOnPmiDayCombListDAO.updatePmPointSchedStatus(map);
            			anOnPmiDayCombListDAO.updatePminsList(map);
            			anOnPmiDayCombListDAO.executePmUpdate(map);
            			
            	    	// 확정시 점검작업의 점검항목 수치값을 점검기준서의 마지막 점검항목 수치값으로 저장
            			try {

            				String pminsdlistId = String.valueOf(map.get("pminsdlistId"));
            				WorkPmiDInsDetailDTO workPmiDInsDetailDTO = new WorkPmiDInsDetailDTO();
            				workPmiDInsDetailDTO.setPmInsDListId(pminsdlistId);
            				
            				workPmiDInsDetailService.updatePointLastValue(workPmiDInsDetailDTO, user);
						} catch (Exception e) {
							e.printStackTrace();
						}
            			
					}else {
            			anOnPmiDayCombListDAO.updateOnlySavePmSched(map);
            			anOnPmiDayCombListDAO.updateOnlySavePmPointSchedStatus(map);
            			anOnPmiDayCombListDAO.updateOnlySavePminsList(map);
					}
            	}
            }
		}
		
		return resultQty;
	}
	public int updatePoints(List list)  throws Exception
	{
		Type type = new TypeToken<List<Map<String, String>>>(){}.getType();
		
		int resultQty = 0;
		
		for(Object obj : list){
			Map map = (Map)obj;

			String pointsJson = CommonUtil.convertString(map.get("POINTS"));
			
			GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.setLongSerializationPolicy( LongSerializationPolicy.STRING );
            Gson gson = gsonBuilder.create();
			
            List pointsList = gson.fromJson(pointsJson, type);
			if (pointsList == null || pointsList.isEmpty()) return 0;
			Map first = (Map) pointsList.get(0);
			String userId = CommonUtil.convertString(first.get("userId"));
			String compNo = CommonUtil.convertString(first.get("compNo"));

			String startDate = CommonUtil.convertString(first.get("startDate"));
			String startTime = CommonUtil.convertString(first.get("startTime")); //5분전 없을경우
			String endDate = CommonUtil.convertString(first.get("endDate"));
			String endTime = CommonUtil.convertString(first.get("endTime"));
			String workTime = DateUtil.getTimeInterval(startDate+startTime, endDate+endTime);

			User user = new User();
			user.setCompNo(compNo);
			user.setUserId(userId);

			for(Map pointMap : (List<Map>) pointsList) {
				String isListStatus = anOnPmiDayCombListDAO.getListStatus(pointMap);
				if("C".equals(isListStatus)) continue;

				// TAPMINSDPOINT
				anOnPmiDayCombListDAO.updatePoint(pointMap);
				// TAPMPOINT.LAST_RESULT_VALUE 값 변경
				this.updatePointLastValueByOne(pointMap, user);

				// 점검List 전체 입력 완료 시
				String pminsdlistId = CommonUtil.convertString(pointMap.get("pminsdlistId"));
				int rsltValueCnt = anOnPmiDayCombListDAO.findRsltValueCnt(compNo, pminsdlistId);
				if(rsltValueCnt == 0) {
					String pmInsdSchedId = anOnPmiDayCombListDAO.findPmSchedData(compNo, pminsdlistId);
					pointMap.put("pminsdschedId", pmInsdSchedId);
					pointMap.put("workTime", workTime);

					if ("Y".equals(CommonUtil.convertString(pointMap.get("isComplete")))) { // 확정
						// 확정 시 수정이력 기록 후 점검결과(GD, BD) 반환
						boolean isGood = insertHistoryAndEvaluateIsGood(pminsdlistId, user);
						pointMap.put("listPmPointRsltStatus", (isGood?"GD":"BD"));
						anOnPmiDayCombListDAO.updatePmSched(pointMap);
						anOnPmiDayCombListDAO.updatePmPointSchedStatus(pointMap);
//						anOnPmiDayCombListDAO.executePmUpdate(pointMap);
						anOnPmiDayCombListDAO.updatePminsList(pointMap);
					}else { // 저장
						anOnPmiDayCombListDAO.updateOnlySavePminsList(pointMap);
						anOnPmiDayCombListDAO.updateOnlySavePmSched(pointMap);
						anOnPmiDayCombListDAO.updateOnlySavePmPointSchedStatus(pointMap);
					}
				}// end if
			}

		}
        return resultQty;
	}

	private void updatePointLastValueByOne(Map pointMap, User user) throws Exception {
		String pmpointId = String.valueOf(pointMap.get("pmPointId"));
		String resultValue = String.valueOf(pointMap.get("resultVal"));

		MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
		maPmMstrCommonDTO.setPmPointId(pmpointId);
		WorkPmListDInsPointDetailDTO workPmListDInsPointDetailDTO = workPmListDInsPointDetailService.findDetail(maPmMstrCommonDTO, user);
		workPmListDInsPointDetailDTO.setLastResultValue(CommonUtil.getRowMoneyToNum(resultValue));

		try {
			workPmiDInsDetailService.updatePointLastValueByOne(workPmListDInsPointDetailDTO, user);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private boolean insertHistoryAndEvaluateIsGood(String pminsdlistId, User user) throws Exception {
		boolean isGood = true;

		// 확정 시 수정이력 기록 - Header
		String dataChangeLogId = anOnPmiDayCombListDAO.getNextSequence("SQADATACHANGELOG_ID");
		workPmiDInsDetailDAO.insertDataChangeLog(pminsdlistId, user, dataChangeLogId, "C", "PM", "DINS", "확정(모바일)");

		WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
		workPmiDInsCommonDTO.setPmInsDListId(pminsdlistId);
		List<Map> workPmiPointList = workPmiDInsPointListService.findList(workPmiDInsCommonDTO, user);

		// 확정 시 수정이력 기록 - Detail
		for(Map pointMap2 : workPmiPointList) {
			WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO = (WorkPmiDInsPointDetailDTO) CommonUtil.makeDTO(pointMap2, WorkPmiDInsPointDetailDTO.class);

			// 점검항목중에 이상이 하나라도 있으면 BD로 갱신하고 하나도 없으면 GD로 갱신.
			if("BD".equals(workPmiDInsPointDetailDTO.getPmPointRsltStatusId())) isGood = false;

			String dataTitle = workPmiDInsPointDetailDTO.getCheckPoint();
			String objectDtlId = workPmiDInsPointDetailDTO.getPmPointId();

			for (Field fields : workPmiDInsPointDetailDTO.getClass().getDeclaredFields()) {
				fields.setAccessible(true);
				try{
					String fieldId = fields.getName();
					String fieldValue = String.valueOf(fields.get(workPmiDInsPointDetailDTO));

					switch(fieldId)
					{
						case "resultValue" :
						case "pmPointRsltStatusDesc" :
							workPmiDInsDetailDAO.insertDataChangeLogDtlPoint(dataChangeLogId
																			, dataTitle
																			, "SUB"
																			, fieldId
																			, fieldValue
																			, "workPmiDInsDetail"
																			, "workPmiDInsPointDetailDTO"
																			, objectDtlId);
					}

				}catch(Exception e){
					e.printStackTrace();
				}
			}// end for

		}// end for
		return isGood;
	}

}

