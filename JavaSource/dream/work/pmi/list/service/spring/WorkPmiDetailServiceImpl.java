package dream.work.pmi.list.service.spring;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.util.CommonUtil;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pm.list.service.MaPmMstrPointDetailService;
import dream.work.pmi.list.dao.WorkPmiDetailDAO;
import dream.work.pmi.list.dao.WorkPmiPointDetailDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiDetailDTO;
import dream.work.pmi.list.dto.WorkPmiFInsDetailDTO;
import dream.work.pmi.list.dto.WorkPmiPointDetailDTO;
import dream.work.pmi.list.dto.WorkPmiPointListDTO;
import dream.work.pmi.list.service.WorkPmiDetailService;
import dream.work.pmi.list.service.WorkPmiPointDetailService;
import dream.work.pmi.list.service.WorkPmiPointListService;

/**
 * 점검작업- 상세 serviceimpl 
 * @author  kim21017
 * @version $Id: WorkPmiDetailServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmiDetailServiceTarget"
 * @spring.txbn id="workPmiDetailService"
 * @spring.property name="workPmiDetailDAO" ref="workPmiDetailDAO"
 * @spring.property name="workPmiPointDetailDAO" ref="workPmiPointDetailDAO"
 * @spring.property name="workPmiPointListService" ref="workPmiPointListService"
 * @spring.property name="workPmiPointDetailService" ref="workPmiPointDetailService"
 * @spring.property name="maPmMstrPointDetailService" ref="maPmMstrPointDetailService"
 */
public class WorkPmiDetailServiceImpl implements WorkPmiDetailService 
{
    private WorkPmiDetailDAO workPmiDetailDAO = null;
    private WorkPmiPointDetailDAO workPmiPointDetailDAO = null;
    private WorkPmiPointListService workPmiPointListService = null;
    private WorkPmiPointDetailService workPmiPointDetailService = null;
    private MaPmMstrPointDetailService maPmMstrPointDetailService = null;
    
	public WorkPmiPointDetailService getWorkPmiPointDetailService() {
		return workPmiPointDetailService;
	}

	public void setWorkPmiPointDetailService(WorkPmiPointDetailService workPmiPointDetailService) {
		this.workPmiPointDetailService = workPmiPointDetailService;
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

    public WorkPmiDetailDAO getWorkPmiDetailDAO() {
		return workPmiDetailDAO;
	}

	public void setWorkPmiDetailDAO(WorkPmiDetailDAO workPmiDetailDAO) {
		this.workPmiDetailDAO = workPmiDetailDAO;
	}

	public WorkPmiPointDetailDAO getWorkPmiPointDetailDAO() {
		return workPmiPointDetailDAO;
	}

	public void setWorkPmiPointDetailDAO(WorkPmiPointDetailDAO workPmiPointDetailDAO) {
		this.workPmiPointDetailDAO = workPmiPointDetailDAO;
	}

	public WorkPmiDetailDTO findDetail(WorkPmiCommonDTO workPmiCommonDTO, User user)throws Exception
    {
        return workPmiDetailDAO.findDetail(workPmiCommonDTO, user);
    }
	
	public WorkPmiDetailDTO findDetailWithPoint(WorkPmiCommonDTO workPmiCommonDTO, User user)throws Exception
	{
	    return workPmiDetailDAO.findDetailWithPoint(workPmiCommonDTO, user);
	}
	
	public WorkPmiFInsDetailDTO findFRegInsDetail(WorkPmiCommonDTO workPmiCommonDTO, User user)throws Exception
	{
	    return workPmiDetailDAO.findFRegInsDetail(workPmiCommonDTO, user);
	}
	
	public WorkPmiFInsDetailDTO findFRstInsDetail(WorkPmiCommonDTO workPmiCommonDTO, User user)throws Exception
	{
	    return workPmiDetailDAO.findFRstInsDetail(workPmiCommonDTO, user);
	}
	
	public int updateDetail(WorkPmiDetailDTO workPmiDetailDTO, User user) throws Exception
    {
        workPmiDetailDTO.setEnterBy(user.getUserId());
        workPmiDetailDTO.setCompNo(user.getCompNo());
        
        if(workPmiDetailDTO.getStartTime() == null || workPmiDetailDTO.getStartTime() == "")
        {
        	workPmiDetailDTO.setStartTime(workPmiDetailDTO.getEndTime());
        }

    	// 점검상세(헤더) 저장시 점검항목의 값이 없는 경우 기준서의 마지막 점검값으로 모두 입력함.
    	updatePointResultValue(workPmiDetailDTO, user);
    	
		return workPmiDetailDAO.updateDetail(workPmiDetailDTO);
    }
	
    public void updatePointResultValue(WorkPmiDetailDTO workPmiDetailDTO, User user) throws Exception
    {
    	// TAPMINSPOINT 조회
		WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
		WorkPmiPointListDTO workPmiPointListDTO = new WorkPmiPointListDTO();
		workPmiCommonDTO.setPminslistId(workPmiDetailDTO.getPminslistId());
		List<Map> pminspointList = workPmiPointListService.findPointList(workPmiCommonDTO,workPmiPointListDTO, user);
		
		if(pminspointList.size()>0) 
		{
			for(Map pointMap : pminspointList) 
			{
				WorkPmiPointDetailDTO workPmiPointDetailDTO = (WorkPmiPointDetailDTO) CommonUtil.makeDTO(pointMap, WorkPmiPointDetailDTO.class);
				MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
				maPmMstrCommonDTO.setPmPointId(workPmiPointDetailDTO.getPmPointId());
				maPmMstrCommonDTO.setCompNo(user.getCompNo());
				
				workPmiPointDetailDTO = workPmiPointDetailService.findDetail(workPmiDetailDTO.getPminslistId(), workPmiPointDetailDTO.getPmInsPointId(), workPmiPointDetailDTO.getPmPointId(), user);
				workPmiCommonDTO.setCompNo(user.getCompNo());
				
				if(!CommonUtil.isNullCheck(workPmiPointDetailDTO.getLastResultValue()) 			// 기준서쪽 값이 있고 (TAPMPOINT)
						&& CommonUtil.isNullCheck(workPmiPointDetailDTO.getRsltResultValue())) 	// 결과서쪽 테이블에 값이 없는 경우 (TAPMINSPOINT)
				{
					try {
						workPmiPointDetailDTO.setResultValue(workPmiPointDetailDTO.getLastResultValue());
						workPmiPointDetailService.updateDetail(workPmiPointDetailDTO, workPmiCommonDTO);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}
		}
    }
	
	public int updateFRegInsDetail(WorkPmiDetailDTO workPmiDetailDTO, WorkPmiFInsDetailDTO workPmiFInsDetailDTO) throws Exception
	{
	    return workPmiDetailDAO.updateFRegInsDetail(workPmiDetailDTO, workPmiFInsDetailDTO);
	}
	
	public int updateFRstInsDetail(WorkPmiDetailDTO workPmiDetailDTO, WorkPmiFInsDetailDTO workPmiFInsDetailDTO) throws Exception
	{
	    return workPmiDetailDAO.updateFRstInsDetail(workPmiDetailDTO, workPmiFInsDetailDTO);
	}
	
	public int completeDetail(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiDetailDTO workPmiDetailDTO, User user, Map auditMap) throws Exception
    {  
		int rsltCnt = 0;
		
		// 확정시 TAPMINSLIST.PM_POINT_RSLT_STATUS 값 변경
		// 점검항목중에 이상이 하나라도 있으면 BD로 갱신하고 하나도 없으면 GD로 갱신.
		WorkPmiPointListDTO workPmiPointListDTO = new WorkPmiPointListDTO();
		List<Map> workPmiPointList = workPmiPointListService.findPointList(workPmiCommonDTO, workPmiPointListDTO, user);
		boolean isGood = true;
		
		for(Map pointMap : workPmiPointList) 
		{
		    if("BD".equals(String.valueOf(pointMap.get("pmPointRsltStatus"))))
		        isGood = false;
		}

        // isGood 이 false 인 경우 tapminslist.pm_point_rslt_status = 'BD' 로 update
        //            true 인 경우 tapminslist.pm_point_rslt_status = 'GD' 로 update
		if(isGood)
		    workPmiDetailDTO.setListPmPointRsltStatus("GD");
		else
		    workPmiDetailDTO.setListPmPointRsltStatus("BD");
		
		if(!"".equals(workPmiDetailDTO.getPmPointRsltStatus()))
		{
			workPmiDetailDAO.updatePmPointRslt(workPmiDetailDTO, workPmiDetailDTO.getPmPointRsltStatus());
		}
		rsltCnt += workPmiDetailDAO.completeSched(workPmiDetailDTO);
		rsltCnt += workPmiDetailDAO.executePmUpdate(workPmiDetailDTO);
		rsltCnt += workPmiDetailDAO.completeDetail(workPmiDetailDTO);
		
		// 확정시 점검작업의 점검항목 수치값을 점검기준서의 마지막 점검항목 수치값으로 저장
		updatePointLastValue(workPmiDetailDTO, user);

        // 데이터 수정이력 저장
        /*
         * 데이터 수정이력 DATA_CUD_TYPE 분류
         * S : 저장
         * C : 확정
         */
        /*
         * 데이터 수정이력 PROC_TYPE 분류
         * PM : 점검
         * EQ : 설비
         * WO : 작업
         */
        /*
         * 데이터 수정이력 PROC_SUB_TYPE 분류(PM)
         * RINS : 성능점검
         * DINS : 일상점검
         * FUNCINS : 성능확인점검
         */
        /*
         * 데이터 수정이력 FEILD_LOC_TYPE 분류
         * MAIN : 헤더정보
         * TAB : 탭정보
         */
        String dataChangeLogId = workPmiDetailDAO.getNextSequence("SQADATACHANGELOG_ID");
        
        String procType = "PM";
        String procSubType = "";
        
        if("FUNCINS".equals(workPmiDetailDTO.getWorkKind())) procSubType=workPmiDetailDTO.getWorkKind();
        else procSubType="RINS";
        
        workPmiDetailDAO.insertDataChangeLog(workPmiDetailDTO.getPminslistId(), user, dataChangeLogId, "C", procType, procSubType, workPmiDetailDTO.getChangeReason());
        
        List<Map<String, Object>> listDtl = workPmiDetailDAO.findDataDtlMap(workPmiDetailDTO.getPminslistId(), user);
        
        String currantPage = String.valueOf(auditMap.get("currentPageId"));
        
        for (Map<String, Object> dataMap : listDtl)
        {
             WorkPmiPointDetailDTO dataPointDTO = workPmiPointDetailDAO.findDetail(workPmiDetailDTO.getPminslistId(), dataMap.get("PMINSPOINTID").toString(), dataMap.get("PMPOINTID").toString(), user);
             
             String dataTitle = dataPointDTO.getCheckPoint();
             String objectDtlId = dataPointDTO.getPmPointId();

             for (Field fields : dataPointDTO.getClass().getDeclaredFields()) {
                 fields.setAccessible(true);
                    try{
                        String fieldId = fields.getName();
                        String fieldValue = String.valueOf(fields.get(dataPointDTO));
                        String dtoName = "workPmiPointDetailDTO";
                     
                        switch(fieldId)
		            	{
			            	case "resultValue" : 
			            	case "pmPointRsltStatusDesc" : 
			            		workPmiDetailDAO.insertDataChangeLogDtlPoint(dataChangeLogId, dataTitle, "SUB", fieldId, fieldValue, currantPage, dtoName, objectDtlId);
	            		}
                        
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                }        
        }
		
		return rsltCnt;
    }
	
	public void updatePointLastValue(WorkPmiDetailDTO workPmiDetailDTO, User user) throws Exception
	{
		// TAPMINSPOINT 조회
		WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
		WorkPmiPointListDTO workPmiPointListDTO = new WorkPmiPointListDTO();
		workPmiCommonDTO.setPminslistId(workPmiDetailDTO.getPminslistId());
		List<Map> pminspointList = workPmiPointListService.findPointList(workPmiCommonDTO,workPmiPointListDTO, user);
		
		if(pminspointList.size()>0) 
		{
			for(Map pointMap : pminspointList) 
			{
				WorkPmiPointDetailDTO workPmiPointDetailDTO = (WorkPmiPointDetailDTO) CommonUtil.makeDTO(pointMap, WorkPmiPointDetailDTO.class);
				
				MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
				maPmMstrCommonDTO.setPmPointId(workPmiPointDetailDTO.getPmPointId());
				maPmMstrCommonDTO.setCompNo(user.getCompNo());
				
				try {
					MaPmMstrPointDetailDTO maPmMstrPointDetailDTO = maPmMstrPointDetailService.findDetail(null, workPmiPointDetailDTO.getPmPointId(), user);
					maPmMstrPointDetailDTO.setLastResultValue(workPmiPointDetailDTO.getResultValue());
					updatePointLastValueByOne(maPmMstrPointDetailDTO, maPmMstrCommonDTO, user);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	public void updatePointLastValueByOne(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO, User user) throws Exception
	{
		try {
			maPmMstrPointDetailService.updateDetail(maPmMstrPointDetailDTO, maPmMstrCommonDTO);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public String checkPoint(WorkPmiDetailDTO workPmiDetailDTO,User user) throws Exception
	{
		String checkPoint = workPmiDetailDAO.checkPoint(workPmiDetailDTO,user );

		// 점검값을 모두 입력한 상태면
		// '이상' 항목이 있는지 확인
		if("0".equals(checkPoint)) {
			WorkPmiPointListService workPmiPointListService = (WorkPmiPointListService) CommonUtil.getBean("workPmiPointListService", user);
			WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
			WorkPmiPointListDTO workPmiPointListDTO = new WorkPmiPointListDTO();
			workPmiCommonDTO.setPminslistId(workPmiDetailDTO.getPminslistId());
			List<Map> pointList = workPmiPointListService.findPointList(workPmiCommonDTO, workPmiPointListDTO, user);

			for(Map pointMap:pointList) {
				if("BD".equals(String.valueOf(pointMap.get("pmPointRsltStatus"))))
					return "1";
			}
		}

		return checkPoint;
	}
	
	public int cancelComplete(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiDetailDTO workPmiDetailDTO, User user) throws Exception
    {   
	    // 계획 확정상태 Id
	    workPmiDetailDTO.setPmschedStatusId("S");
	    if(!"".equals(workPmiDetailDTO.getPmPointRsltStatus()))
        {
	        workPmiDetailDAO.updatePmschedStatus(workPmiDetailDTO, user);
        }
	    workPmiDetailDAO.cancelCompleteSched(workPmiDetailDTO, user);
	    workPmiDetailDAO.executePmUpdate(workPmiDetailDTO);
	    
	    // 확정취소시 TAPMINSLIST.PM_POINT_RSLT_STATUS 초기화
        workPmiDetailDTO.setListPmPointRsltStatus("");
	    
	    return workPmiDetailDAO.cancelComplete(workPmiDetailDTO, user);
    }
	
	public String checkEqLoc(WorkPmiDetailDTO workPmiDetailDTO, User user) throws Exception
    {
	    return workPmiDetailDAO.checkEqLoc(workPmiDetailDTO, user);
    }

    @Override
    public String valWorkResultApprStatus(WorkPmiDetailDTO workPmiDetailDTO,User user)
    {
        String rtnMsg = "-1";
        StringBuilder sb = new StringBuilder();
        
        System.out.println(workPmiDetailDTO);
        
        List<ListOrderedMap> workRsultApprStatus = workPmiDetailDAO.valWorkResultApprStatus(workPmiDetailDTO, user);
        
        for (ListOrderedMap statusMap : workRsultApprStatus) {
            String status = (String) statusMap.get("WRKDAYRPT_STATUS"); // 가져온 상태값을 문자열로 캐스팅
            if ("R".equals(status) || "P".equals(status) || "C".equals(status)) {
                rtnMsg = "점검결과가 결재대기(결재요청, 결재 중, 결재완료) 상태입니다. \n확정취소가 불가능합니다.";
                break; // 하나라도 찾으면 반복문을 빠져나옴
            }
        }        
        
        return rtnMsg;
    }
}
