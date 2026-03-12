package intf.dream.android.online.pmi.routine.service.spring;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import common.util.DateUtil;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pm.list.service.MaPmMstrPointDetailService;
import dream.work.pmi.list.dao.WorkPmiDetailDAO;
import dream.work.pmi.list.dao.WorkPmiPointDetailDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiPointDetailDTO;
import dream.work.pmi.list.dto.WorkPmiPointListDTO;
import dream.work.pmi.list.service.WorkPmiDetailService;
import dream.work.pmi.list.service.WorkPmiPointListService;
import intf.dream.android.online.pmi.routine.dao.AnOnPmiRoutineListDAO;
import intf.dream.android.online.pmi.routine.service.AnOnPmiRoutineListService;

/**
 * serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="anOnPmiRoutineListServiceTarget"
 * @spring.txbn id="anOnPmiRoutineListService"
 * @spring.property name="anOnPmiRoutineListDAO" ref="anOnPmiRoutineListDAO"
 * @spring.property name="workPmiDetailDAO" ref="workPmiDetailDAO"
 * @spring.property name="workPmiPointDetailDAO" ref="workPmiPointDetailDAO"
 * @spring.property name="workPmiPointListService" ref="workPmiPointListService"
 * @spring.property name="maPmMstrPointDetailService" ref="maPmMstrPointDetailService"
 * @spring.property name="workPmiDetailService" ref="workPmiDetailService"
 */
public class AnOnPmiRoutineListServiceImpl implements AnOnPmiRoutineListService
{
    private AnOnPmiRoutineListDAO anOnPmiRoutineListDAO = null;
    private WorkPmiDetailDAO workPmiDetailDAO = null;
    private WorkPmiPointDetailDAO workPmiPointDetailDAO = null;
    private WorkPmiPointListService workPmiPointListService = null;
    private MaPmMstrPointDetailService maPmMstrPointDetailService = null;
    private WorkPmiDetailService workPmiDetailService = null;
    
	public WorkPmiDetailService getWorkPmiDetailService() {
		return workPmiDetailService;
	}
	public void setWorkPmiDetailService(WorkPmiDetailService workPmiDetailService) {
		this.workPmiDetailService = workPmiDetailService;
	}
	public MaPmMstrPointDetailService getMaPmMstrPointDetailService() {
		return maPmMstrPointDetailService;
	}
	public void setMaPmMstrPointDetailService(MaPmMstrPointDetailService maPmMstrPointDetailService) {
		this.maPmMstrPointDetailService = maPmMstrPointDetailService;
	}
	public WorkPmiPointListService getWorkPmiPointListService()
    {
        return workPmiPointListService;
    }
    public void setWorkPmiPointListService(
            WorkPmiPointListService workPmiPointListService)
    {
        this.workPmiPointListService = workPmiPointListService;
    }
    public WorkPmiPointDetailDAO getWorkPmiPointDetailDAO() {
		return workPmiPointDetailDAO;
	}
	public void setWorkPmiPointDetailDAO(WorkPmiPointDetailDAO workPmiPointDetailDAO) {
		this.workPmiPointDetailDAO = workPmiPointDetailDAO;
	}
	public WorkPmiDetailDAO getWorkPmiDetailDAO() {
		return workPmiDetailDAO;
	}
	public void setWorkPmiDetailDAO(WorkPmiDetailDAO workPmiDetailDAO) {
		this.workPmiDetailDAO = workPmiDetailDAO;
	}
	public AnOnPmiRoutineListDAO getAnOnPmiRoutineListDAO() {
		return anOnPmiRoutineListDAO;
	}
	public void setAnOnPmiRoutineListDAO(AnOnPmiRoutineListDAO anOnPmiRoutineListDAO) {
		this.anOnPmiRoutineListDAO = anOnPmiRoutineListDAO;
	}
	
	public List findPmiRoutineList(Map map) throws Exception
	{      
		return anOnPmiRoutineListDAO.findPmiRoutineList(map);
	}
	public List findPointList(Map map) throws Exception
	{      
		return anOnPmiRoutineListDAO.findPointList(map);
	}
	public List findPointHistList(Map map) throws Exception
	{      
		return anOnPmiRoutineListDAO.findPointHistList(map);
	}
	public List findWoPointCount(Map map) throws Exception
	{      
		return anOnPmiRoutineListDAO.findWoPointCount(map);
	}
	public List findStatus(Map map) throws Exception
	{      
		return anOnPmiRoutineListDAO.findStatus(map);
	}
	
	public int insertPoint(List list)  throws Exception
	{
		int resultQty = 0;
        boolean isGood = true;
        
		MaWoResultMstrCommonDTO maWoResultMstrCommonDTO = new MaWoResultMstrCommonDTO();

		for(Object obj : list){
			Map map = (Map)obj;
			anOnPmiRoutineListDAO.insertPoint(map);
			
			String wopointCount = anOnPmiRoutineListDAO.getWopointCount(map);
			String pmpointCount = anOnPmiRoutineListDAO.getPmpointCount(map);
			
			if("1".equals(wopointCount)){
				//시작시간 업데이트
				anOnPmiRoutineListDAO.updateStartDate(map);
			}
			if(pmpointCount.equals(wopointCount)){
				//종료시간, 작업시간 업데이트
				anOnPmiRoutineListDAO.updateEndDate(map);
				//완료
				String userId = CommonUtil.convertString(map.get("userId"));
	            String pminslistId = CommonUtil.convertString(map.get("pminslistId"));
	            String compNo = CommonUtil.convertString(map.get("compNo"));
	            
	            if(!"".equals(pminslistId))
	            {
	            	//이상점검 insert 
	    			if(!"GD".equals(CommonUtil.convertString(map.get("resultStatus")))){
	    				anOnPmiRoutineListDAO.mergeAbnormalRslt(map);
	    			}
	            	anOnPmiRoutineListDAO.updatePmSched(map);
	            	anOnPmiRoutineListDAO.updatePmPointSchedStatus(map);
	            	anOnPmiRoutineListDAO.executePmUpdate(map);
	            	
	            	String workTime = "";
	                String startDate = CommonUtil.convertString(map.get("startDate"));
	                String startTime = CommonUtil.convertString(map.get("startTime")); //5분전 없을경우
	                String endDate = CommonUtil.convertString(map.get("endDate"));
	                String endTime = CommonUtil.convertString(map.get("endTime"));
	                
	                workTime = DateUtil.getTimeInterval(startDate+startTime, endDate+endTime);
	                map.put("workTime", workTime);
	            	
	                // 확정시 TAPMINSDLIST.PM_POINT_RSLT_STATUS 값 변경
                    // 점검항목중에 이상이 하나라도 있으면 BD로 갱신하고 하나도 없으면 GD로 갱신.
                    WorkPmiPointListDTO workPmiPointListDTO = new WorkPmiPointListDTO();
                    WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
                    workPmiCommonDTO.setPminslistId(pminslistId);
                    User user = new User();
                    user.setCompNo(compNo);
                    user.setUserId(userId);
                    List<Map> workPmiPointList = workPmiPointListService.findPointList(workPmiCommonDTO, workPmiPointListDTO, user);
                    
                    for(Map pointMap : workPmiPointList) 
                    {
                        if("BD".equals(String.valueOf(pointMap.get("pmPointRsltStatus"))))
                            isGood = false;
                    }
                    
                    map.put("listPmPointRsltStatus", (isGood?"GD":"BD"));
	                
	            	anOnPmiRoutineListDAO.updatePminsList(map);
	            }
			}
		}
		return resultQty;
	}
	
	public int updatePoint(List list)  throws Exception
	{
		int resultQty = 0;
        boolean isGood = true;

		if (list == null || list.isEmpty()) return 0;
		Map first = (Map) list.get(0);
		String userId = CommonUtil.convertString(first.get("userId"));
		String compNo = CommonUtil.convertString(first.get("compNo"));
		String pminslistId = CommonUtil.convertString(first.get("pminslistId"));
		String pmId = CommonUtil.convertString(first.get("pmId"));

		String startDate = CommonUtil.convertString(first.get("startDate"));
		String startTime = CommonUtil.convertString(first.get("startTime")); //5분전 없을경우
		String endDate = CommonUtil.convertString(first.get("endDate"));
		String endTime = CommonUtil.convertString(first.get("endTime"));
		String workTime = DateUtil.getTimeInterval(startDate+startTime, endDate+endTime);

		User user = new User();
		user.setCompNo(compNo);
		user.setUserId(userId);

		for(Map map : (List<Map>) list) {

			// TAPMINSPOINT
			anOnPmiRoutineListDAO.updatePoint(map);
			// TAPMPOINT.LAST_RESULT_VALUE 값 변경
			this.updatePointLastValueByOne(map, user);

			//이상점검 insert 
			if("BD".equals(CommonUtil.convertString(map.get("resultStatus")))){
				isGood = false;
				anOnPmiRoutineListDAO.mergeAbnormalRslt(map);
			}
		    
			//종료시간, 작업시간 업데이트
			anOnPmiRoutineListDAO.updateEndDate(map);

			// 점검List 전체 입력 완료 시
			int rsltValueCnt = anOnPmiRoutineListDAO.findRsltValueCnt(compNo, pminslistId);
			if(rsltValueCnt == 0) {
				map.put("listPmPointRsltStatus", (isGood?"GD":"BD"));
				map.put("workTime", workTime);
				anOnPmiRoutineListDAO.updatePmSched(map);
				anOnPmiRoutineListDAO.updatePmPointSchedStatus(map);
				anOnPmiRoutineListDAO.executePmUpdate(map);
				anOnPmiRoutineListDAO.updatePminsList(map);
			}
		} // end for

		this.insertHistory((List<Map>) list, pmId, pminslistId, user);

		return resultQty;
	}

	private void insertHistory(List<Map> list, String pmId, String pminslistId, User user) throws Exception {
		String workKind = anOnPmiRoutineListDAO.findWorkKind(pmId);
		String procSubType = ("FUNCINS".equals(workKind)) ? workKind : "RINS";

		// 확정 시 수정이력 기록 - Header
		String dataChangeLogId = anOnPmiRoutineListDAO.getNextSequence("SQADATACHANGELOG_ID");
		workPmiDetailDAO.insertDataChangeLog(pminslistId, user, dataChangeLogId, "C", "PM", procSubType, "확정(모바일)");

		// 확정 시 수정이력 기록 - Detail
		for(Map dataMap : list) {
			WorkPmiPointDetailDTO workPmiPointDetailDTO = workPmiPointDetailDAO.findDetail(pminslistId, dataMap.get("pminspointId").toString(), dataMap.get("pmPointId").toString(), user);

			String dataTitle = workPmiPointDetailDTO.getCheckPoint();
			String objectDtlId = workPmiPointDetailDTO.getPmPointId();

			for (Field fields : workPmiPointDetailDTO.getClass().getDeclaredFields()) {
				fields.setAccessible(true);
				try{
					String fieldId = fields.getName();
					String fieldValue = String.valueOf(fields.get(workPmiPointDetailDTO));
					switch(fieldId)
					{
						case "resultValue" :
						case "pmPointRsltStatusDesc" :
							workPmiDetailDAO.insertDataChangeLogDtlPoint(dataChangeLogId
																		, dataTitle
																		, "SUB"
																		, fieldId
																		, fieldValue
																		, "workPmiRInsDetail"
																		, "workPmiPointDetailDTO"
																		, objectDtlId);
					}
				}catch(Exception e){
					e.printStackTrace();
				}
			}// end for

		}// end for
	}

	private void updatePointLastValueByOne(Map map, User user) throws Exception {
		String pmpointId = String.valueOf(map.get("pmPointId"));
		String resultValue = String.valueOf(map.get("resultVal"));

		MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
		maPmMstrCommonDTO.setPmPointId(pmpointId);
		maPmMstrCommonDTO.setCompNo(user.getCompNo());
		MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = maPmMstrPointDetailService.findDetail(null, pmpointId, user);
		maPmMstrPointDetailDTO.setLastResultValue(CommonUtil.getRowMoneyToNum(resultValue));

		try {
			workPmiDetailService.updatePointLastValueByOne(maPmMstrPointDetailDTO, maPmMstrCommonDTO, user);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public int updateIsStarted(Map map) throws Exception {
		int resultQty = 0;
		resultQty+=anOnPmiRoutineListDAO.updateIsStarted(map);
		
		return resultQty;
	}
}

