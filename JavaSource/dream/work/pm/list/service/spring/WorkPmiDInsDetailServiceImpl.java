package dream.work.pm.list.service.spring;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.util.CommonUtil;
import common.util.DateUtil;
import dream.work.pm.list.dao.WorkPmiDInsDetailDAO;
import dream.work.pm.list.dao.WorkPmiDInsPointDetailDAO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListDInsPointDetailDTO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsDetailDTO;
import dream.work.pm.list.dto.WorkPmiDInsPointDetailDTO;
import dream.work.pm.list.service.WorkPmListDInsPointDetailService;
import dream.work.pm.list.service.WorkPmiDInsDetailService;
import dream.work.pm.list.service.WorkPmiDInsPointDetailService;
import dream.work.pm.list.service.WorkPmiDInsPointListService;

/**
 * WorkPmiDIns Page - Detail Service implements
 * @author youngjoo38
 * @version $Id: WorkPmiDInsDetailServiceImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * @spring.bean id="workPmiDInsDetailServiceTarget"
 * @spring.txbn id="workPmiDInsDetailService"
 * @spring.property name="workPmiDInsDetailDAO" ref="workPmiDInsDetailDAO"
 * @spring.property name="workPmiDInsPointDetailDAO" ref="workPmiDInsPointDetailDAO"
 * @spring.property name="workPmiDInsPointListService" ref="workPmiDInsPointListService"
 * @spring.property name="workPmiDInsPointDetailService" ref="workPmiDInsPointDetailService"
 * @spring.property name="workPmListDInsPointDetailService" ref="workPmListDInsPointDetailService"
 */
public class WorkPmiDInsDetailServiceImpl implements WorkPmiDInsDetailService
{
    private WorkPmiDInsDetailDAO workPmiDInsDetailDAO = null;
    private WorkPmiDInsPointDetailDAO workPmiDInsPointDetailDAO = null;
    private WorkPmiDInsPointListService workPmiDInsPointListService = null;
    private WorkPmiDInsPointDetailService workPmiDInsPointDetailService = null;
    private WorkPmListDInsPointDetailService workPmListDInsPointDetailService = null;
    
	public WorkPmiDInsPointDetailService getWorkPmiDInsPointDetailService() {
		return workPmiDInsPointDetailService;
	}

	public void setWorkPmiDInsPointDetailService(WorkPmiDInsPointDetailService workPmiDInsPointDetailService) {
		this.workPmiDInsPointDetailService = workPmiDInsPointDetailService;
	}

	public WorkPmListDInsPointDetailService getWorkPmListDInsPointDetailService() {
		return workPmListDInsPointDetailService;
	}

	public void setWorkPmListDInsPointDetailService(WorkPmListDInsPointDetailService workPmListDInsPointDetailService) {
		this.workPmListDInsPointDetailService = workPmListDInsPointDetailService;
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

    public WorkPmiDInsPointDetailDAO getWorkPmiDInsPointDetailDAO() {
		return workPmiDInsPointDetailDAO;
	}

	public void setWorkPmiDInsPointDetailDAO(
			WorkPmiDInsPointDetailDAO workPmiDInsPointDetailDAO) {
		this.workPmiDInsPointDetailDAO = workPmiDInsPointDetailDAO;
	}

	public WorkPmiDInsDetailDAO getWorkPmiDInsDetailDAO() {
        return workPmiDInsDetailDAO;
    }

    public void setWorkPmiDInsDetailDAO(WorkPmiDInsDetailDAO workPmiDInsDetailDAO) {
        this.workPmiDInsDetailDAO = workPmiDInsDetailDAO;
    }
    
    public WorkPmiDInsDetailDTO findDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception
    {   
        String pmInsDListId = "";
        WorkPmiDInsDetailDTO workPmiDInsDetailDTO = new WorkPmiDInsDetailDTO();
        
        if("".equals(workPmiDInsCommonDTO.getPmInsDListId()))
        {
            String cnt = workPmiDInsDetailDAO.checkList(workPmiDInsCommonDTO);
            
            if(cnt == "")
            {
                // Create and 조회
                pmInsDListId = workPmiDInsDetailDAO.getNextSequence("SQAPMINSDLIST_ID");
                
                workPmiDInsCommonDTO.setPmInsDListId(pmInsDListId);
                workPmiDInsDetailDTO.setPmInsDListId(pmInsDListId);

                // DetailDTO에 자동입력되어야할 값들을 셋팅
                workPmiDInsDetailDTO.setPmId(workPmiDInsCommonDTO.getPopupPmId());
                workPmiDInsDetailDTO.setPmInsDListNo(workPmiDInsCommonDTO.getPopupWorkPointNo());
                
                workPmiDInsDetailDTO.setPmTypeId("DINS");
                
                // WO상태
                workPmiDInsDetailDTO.setSchedStatusId("P");
                workPmiDInsDetailDTO.setSchedStatusDesc("P");
                
                // 교대조
                workPmiDInsDetailDTO.setShiftTypeId(user.getShiftType());
                workPmiDInsDetailDTO.setShiftTypeDesc(user.getShiftTypeDesc());
                
                // 담당부서
                workPmiDInsDetailDTO.setDeptId(user.getDeptId());
                workPmiDInsDetailDTO.setDeptDesc(user.getDeptDesc());
                
                // 담당자
                workPmiDInsDetailDTO.setEmpId(user.getEmpId());
                workPmiDInsDetailDTO.setEmpDesc(user.getEmpName());
                
                // 작업 시작일자 / 작업 종료일자
                workPmiDInsDetailDTO.setStartDate(DateUtil.getDate());
                workPmiDInsDetailDTO.setEndDate(DateUtil.getDate());
                
                workPmiDInsDetailDAO.insertDetail(workPmiDInsCommonDTO, workPmiDInsDetailDTO, user);
            }
            else
            {
                workPmiDInsCommonDTO.setPmInsDListId(cnt);
            }
            
        }
        
        workPmiDInsDetailDTO = workPmiDInsDetailDAO.findDetail(workPmiDInsCommonDTO, user);
        
        return workPmiDInsDetailDTO;
    }
    
    public int insertDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user) throws Exception
    {
         return workPmiDInsDetailDAO.insertDetail(workPmiDInsCommonDTO, workPmiDInsDetailDTO, user);
    }
    
    public int updateDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user) throws Exception
    {
    	// 점검상세(헤더) 저장시 점검항목의 값이 없는 경우 기준서의 마지막 점검값으로 모두 입력함.
    	updatePointResultValue(workPmiDInsDetailDTO, user);

    	return workPmiDInsDetailDAO.updateDetail(workPmiDInsDetailDTO, user);
    }
    
    /*
     * 점검상세(헤더) 저장시 점검항목의 값이 없는 경우 기준서의 마지막 점검값으로 모두 입력함. 
     */
    public void updatePointResultValue(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user) throws Exception
    {
    	// TAPMINSDPOINT 조회
		WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
		workPmiDInsCommonDTO.setPmInsDListId(workPmiDInsDetailDTO.getPmInsDListId());
		List<Map> pminsdpointList = workPmiDInsPointListService.findList(workPmiDInsCommonDTO, user);
		
		if(pminsdpointList.size()>0) 
		{
			for(Map pointMap : pminsdpointList) 
			{
				WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO = (WorkPmiDInsPointDetailDTO) CommonUtil.makeDTO(pointMap, WorkPmiDInsPointDetailDTO.class);
				workPmiDInsCommonDTO.setPmInsDPointId(workPmiDInsPointDetailDTO.getPmInsDPointId());
				workPmiDInsPointDetailDTO = workPmiDInsPointDetailService.findDetail(workPmiDInsCommonDTO, user);
				
				if(!CommonUtil.isNullCheck(workPmiDInsPointDetailDTO.getLastResultValue())			// 기준서쪽 값이 있고 (TAPMPOINT)
						&& CommonUtil.isNullCheck(workPmiDInsPointDetailDTO.getRsltResultValue())) 	// 결과서쪽 테이블에 값이 없는 경우 (TAPMINSDPOINT)
				{
					try {
						workPmiDInsPointDetailDTO.setResultValue(workPmiDInsPointDetailDTO.getLastResultValue());
                        workPmiDInsPointDetailDTO.setResultValueDp(workPmiDInsPointDetailDTO.getLastResultValueDp());
						workPmiDInsPointDetailService.updateDetail(workPmiDInsPointDetailDTO, user);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
					
			}
		}
    }

    public String checkPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO,User user) throws Exception
    {
        String checkPoint = workPmiDInsDetailDAO.checkPoint(workPmiDInsDetailDTO,user );

        // 점검값을 모두 입력한 상태면
        // '이상' 항목이 있는지 확인
        if("0".equals(checkPoint)) {
            WorkPmiDInsPointListService workPmiDInsPointListService = (WorkPmiDInsPointListService) CommonUtil.getBean("workPmiDInsPointListService", user);
            WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
            workPmiDInsCommonDTO.setPmInsDListId(workPmiDInsDetailDTO.getPmInsDListId());
            List<Map> pointList = workPmiDInsPointListService.findList(workPmiDInsCommonDTO, user);

            for(Map pointMap:pointList) {
                if("BD".equals(String.valueOf(pointMap.get("pmPointRsltStatus"))))
                    return "1";
            }
        }

        return checkPoint;
    }

    public int completeDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user, Map auditMap) throws Exception
    {       
    	int rsltCnt = 0;
    	boolean isGood = true;

        // 확정시 TAPMINSDLIST.PM_POINT_RSLT_STATUS 값 변경
        // 점검항목중에 이상이 하나라도 있으면 BD로 갱신하고 하나도 없으면 GD로 갱신.
        List<Map> workPmiPointList = workPmiDInsPointListService.findList(workPmiDInsCommonDTO, user);

        for(Map pointMap : workPmiPointList) 
        {
            if("BD".equals(String.valueOf(pointMap.get("pmPointRsltStatus"))))
                isGood = false;
        }

        // isGood 이 false 인 경우 tapminsdlist.pm_point_rslt_status = 'BD' 로 update
        //            true 인 경우 tapminsdlist.pm_point_rslt_status = 'GD' 로 update
        if(isGood)
            workPmiDInsDetailDTO.setListPmPointRsltStatus("GD");
        else
            workPmiDInsDetailDTO.setListPmPointRsltStatus("BD");
    	
    	rsltCnt += workPmiDInsDetailDAO.completeSched(workPmiDInsDetailDTO);
    	rsltCnt += workPmiDInsDetailDAO.executePmUpdate(workPmiDInsDetailDTO);
    	rsltCnt += workPmiDInsDetailDAO.completeDetail(workPmiDInsDetailDTO);
    	
    	rsltCnt += workPmiDInsDetailDAO.completeDetailPoint(workPmiDInsDetailDTO);
    	
    	// 확정시 점검작업의 점검항목 수치값을 점검기준서의 마지막 점검항목 수치값으로 저장
    	updatePointLastValue(workPmiDInsDetailDTO, user);
    	
    	String dataChangeLogId = workPmiDInsDetailDAO.getNextSequence("SQADATACHANGELOG_ID");
    	
    	String procType = "PM";
		String procSubType = "DINS";
		
		rsltCnt += workPmiDInsDetailDAO.insertDataChangeLog(workPmiDInsDetailDTO.getPmInsDListId(), user, dataChangeLogId, "C", procType, procSubType, workPmiDInsDetailDTO.getChangeReason());
		
		List<Map<String, Object>> listDtl = workPmiDInsDetailDAO.findDataDtlMap(workPmiDInsDetailDTO.getPmInsDListId(), user);
		
		String currantPage = String.valueOf(auditMap.get("currentPageId"));
		
		for (Map<String, Object> dataMap : listDtl)
        {
			workPmiDInsCommonDTO.setPmInsDPointId(dataMap.get("PMINSDPOINTID").toString());
			WorkPmiDInsPointDetailDTO dataPointDTO = workPmiDInsPointDetailDAO.findDetail(workPmiDInsCommonDTO, user);
			 
			 String dataTitle = dataPointDTO.getCheckPoint();
			 String objectDtlId = dataPointDTO.getPmPointId();
			 
			 for (Field fields : dataPointDTO.getClass().getDeclaredFields()) {
				 fields.setAccessible(true);
		            try{
		            	
		            	String fieldId = fields.getName();
		            	String fieldValue = String.valueOf(fields.get(dataPointDTO));
		            	String dtoName = "workPmiDInsPointDetailDTO";
		            	
		            	switch(fieldId)
		            	{
			            	case "resultValue" : 
			            	case "pmPointRsltStatusDesc" :
			            		workPmiDInsDetailDAO.insertDataChangeLogDtlPoint(dataChangeLogId, dataTitle, "SUB", fieldId, fieldValue, currantPage, dtoName, objectDtlId);
		            	}
		            	
		            }catch(Exception e){
		                e.printStackTrace();
		            }
		        }        
        }// end of for
    	
        return rsltCnt;
    }

	public void updatePointLastValue(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user) throws Exception
	{
		// TAPMINSDPOINT 조회
		WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
		workPmiDInsCommonDTO.setPmInsDListId(workPmiDInsDetailDTO.getPmInsDListId());
		List<Map> pminsdpointList = workPmiDInsPointListService.findList(workPmiDInsCommonDTO, user);
		
		if(pminsdpointList.size()>0) 
		{
			for(Map pointMap : pminsdpointList) 
			{
				WorkPmiDInsPointDetailDTO workPmiDInsPointDetailDTO = (WorkPmiDInsPointDetailDTO) CommonUtil.makeDTO(pointMap, WorkPmiDInsPointDetailDTO.class);
				MaPmMstrCommonDTO maPmMstrCommonDTO = new MaPmMstrCommonDTO();
				maPmMstrCommonDTO.setPmPointId(workPmiDInsPointDetailDTO.getPmPointId());
			
				try {
					WorkPmListDInsPointDetailDTO workPmListDInsPointDetailDTO = workPmListDInsPointDetailService.findDetail(maPmMstrCommonDTO, user);
					workPmListDInsPointDetailDTO.setLastResultValue(workPmiDInsPointDetailDTO.getResultValue());
                    workPmListDInsPointDetailDTO.setLastResultValueDp(workPmiDInsPointDetailDTO.getResultValueDp());
					updatePointLastValueByOne(workPmListDInsPointDetailDTO, user);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	public void updatePointLastValueByOne(WorkPmListDInsPointDetailDTO workPmListDInsPointDetailDTO, User user) throws Exception
	{
		try {
			workPmListDInsPointDetailService.updateDetail(workPmListDInsPointDetailDTO, user);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
    
    public int cancelComplete(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user) throws Exception
    {   
        workPmiDInsDetailDTO.setSchedStatusId("S");
        
        // 확정취소시 TAPMINSDLIST.PM_POINT_RSLT_STATUS 초기화
        workPmiDInsDetailDTO.setListPmPointRsltStatus("");
            
        workPmiDInsDetailDAO.cancelCompleteSched(workPmiDInsDetailDTO, user);
        workPmiDInsDetailDAO.executePmUpdate(workPmiDInsDetailDTO);
        workPmiDInsDetailDAO.cancelCompleteDetail(workPmiDInsDetailDTO, user);
        return workPmiDInsDetailDAO.cancelCompleteDetailPoint(workPmiDInsDetailDTO, user);
        
    }

    public String checkEqLoc(WorkPmiDInsDetailDTO workPmiDInsDetailDTO,User user) throws Exception
    {
        return workPmiDInsDetailDAO.checkEqLoc(workPmiDInsDetailDTO, user);
    }

    @Override
    public String valWorkResultApprStatus(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user) throws Exception
    {
        String rtnMsg = "-1";
        
        System.out.println(workPmiDInsDetailDTO);
        
        List<ListOrderedMap> workRsultApprStatus = workPmiDInsDetailDAO.valWorkResultApprStatus(workPmiDInsDetailDTO, user);
        
        for (ListOrderedMap statusMap : workRsultApprStatus) {
            String status = (String) statusMap.get("WRKDAYRPT_STATUS"); // 가져온 상태값을 문자열로 캐스팅
            if ("R".equals(status) || "P".equals(status) || "C".equals(status)) {            
                rtnMsg = "점검결과가 결재대기(결재요청, 결재 중, 결재완료) 상태입니다. 확정취소가 불가능합니다.";
                break; // 하나라도 찾으면 반복문을 빠져나옴
            }
        }       
        
        return rtnMsg;
    }
}
