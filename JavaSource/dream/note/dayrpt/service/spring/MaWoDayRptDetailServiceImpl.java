package dream.note.dayrpt.service.spring;

import java.util.List;
import java.util.Map;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.util.CommonUtil;
import common.util.DateUtil;
import dream.note.dayrpt.dao.MaWoDayRptDetailDAO;
import dream.note.dayrpt.dao.MaWoDayRptPmListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.note.dayrpt.service.MaWoDayRptDetailService;
import dream.pers.appreq.dto.AppReqDetailDTO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsDetailDTO;
import dream.work.pm.list.service.MaPmMstrDetailService;
import dream.work.pm.list.service.WorkPmiDInsDetailService;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiDetailDTO;
import dream.work.pmi.list.service.WorkPmiDetailService;

/**
 * 업무일지 - 상세 serviceimpl 
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoDayRptDetailServiceTarget"
 * @spring.txbn id="maWoDayRptDetailService"
 * @spring.property name="maWoDayRptDetailDAO" ref="maWoDayRptDetailDAO"
 * @spring.property name="maWoDayRptPmListDAO" ref="maWoDayRptPmListDAO"
 * @spring.property name="maPmMstrDetailService" ref="maPmMstrDetailService"
 * @spring.property name="workPmiDInsDetailService" ref="workPmiDInsDetailService"
 * @spring.property name="workPmiDetailService" ref="workPmiDetailService"
 */
public class MaWoDayRptDetailServiceImpl implements MaWoDayRptDetailService
{
    private MaWoDayRptDetailDAO maWoDayRptDetailDAO = null;
    private MaWoDayRptPmListDAO maWoDayRptPmListDAO = null;
    
    public MaWoDayRptPmListDAO getMaWoDayRptPmListDAO()
    {
        return maWoDayRptPmListDAO;
    }

    public void setMaWoDayRptPmListDAO(MaWoDayRptPmListDAO maWoDayRptPmListDAO)
    {
        this.maWoDayRptPmListDAO = maWoDayRptPmListDAO;
    }

    /** 예방작업마스터상세 */
    private MaPmMstrDetailService maPmMstrDetailService = null;
    
    /* 일상점검 */
    private WorkPmiDInsDetailService workPmiDInsDetailService = null;
    /* 정기점검 */
    private WorkPmiDetailService workPmiDetailService = null;
    
    public WorkPmiDetailService getWorkPmiDetailService()
    {
        return workPmiDetailService;
    }

    public void setWorkPmiDetailService(WorkPmiDetailService workPmiDetailService)
    {
        this.workPmiDetailService = workPmiDetailService;
    }

    public WorkPmiDInsDetailService getWorkPmiDInsDetailService()
    {
        return workPmiDInsDetailService;
    }

    public void setWorkPmiDInsDetailService(
            WorkPmiDInsDetailService workPmiDInsDetailService)
    {
        this.workPmiDInsDetailService = workPmiDInsDetailService;
    }

    public MaPmMstrDetailService getMaPmMstrDetailService() {
		return maPmMstrDetailService;
	}

	public void setMaPmMstrDetailService(MaPmMstrDetailService maPmMstrDetailService) {
		this.maPmMstrDetailService = maPmMstrDetailService;
	}

	public MaWoDayRptDetailDAO getMaWoDayRptDetailDAO() 
    {
		return maWoDayRptDetailDAO;
	}

	public void setMaWoDayRptDetailDAO(MaWoDayRptDetailDAO maWoDayRptDetailDAO) 
	{
		this.maWoDayRptDetailDAO = maWoDayRptDetailDAO;
	}

	public MaWoDayRptDetailDTO findDetail(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User loginUser)throws Exception
    {
        return maWoDayRptDetailDAO.findDetail(maWoDayRptCommonDTO, loginUser);
    }
	
	public int updateDetail(MaWoDayRptDetailDTO maWoDayRptDetailDTO, User user) throws Exception
    {   
	    int resultCnt = 0;
	    resultCnt = maWoDayRptDetailDAO.updateDetail(maWoDayRptDetailDTO, user);
        return resultCnt;
    }
	
	public int insertDetail(MaWoDayRptDetailDTO maWoDayRptDetailDTO, User user) throws Exception
	{   
		int resultCnt = 0;
		resultCnt = maWoDayRptDetailDAO.insertDetail(maWoDayRptDetailDTO, user);
		return resultCnt;
	}
	
    public int appProcess(AppReqDetailDTO appReqDetailDTO, User user)
    {
        /**
         * apprStatus : C(결재완료), D(결재반려)
         * objectId : KEY ID
         */
    	/** 
         * APPR_TYPE 점검 결재타입
         * WRKDAYRPT 	: 성능점검결재
         * WRKRDAY 		: 무선국검사
         * WRKFDAY 		: 비행검사
         * WRKFUNCDAY 	: 성능확인점검
         */
    	
    	if("C".equals(appReqDetailDTO.getApprStatus()))
    	{
    		try {
    			if("WRKFDAY".equals(appReqDetailDTO.getApprType()))
    			{
    				afterFlyinsAppComp(appReqDetailDTO.getObjectId(), user);
    			}
			} catch (Exception e) {
				e.printStackTrace();
			}
    		
    		// 점검결과 테이블에 APPR_DATE, APPR_BY, REVIEW_DATE, REVIEW_BY 입력
    		try {
    		    if("WRKDAYRPT".equals(appReqDetailDTO.getApprType()))
    		    {
    		        updatePminsdlist(appReqDetailDTO, user);
    		        updatePminslist(appReqDetailDTO, user);
    		    }
    		    else if ("WRKFUNCDAY".equals(appReqDetailDTO.getApprType())) 
    		    {
    		        updatePminslist(appReqDetailDTO, user);
    		    }
    		} catch (Exception e) {
    		    e.printStackTrace();
    		}
    	}
    	
        return maWoDayRptDetailDAO.appProcess(appReqDetailDTO, user);
    }
    
    public int withdrawProcess(AppReqDetailDTO appReqDetailDTO, User user)
    {
    	return maWoDayRptDetailDAO.withdrawProcess(appReqDetailDTO);
    }
    
    public void afterFlyinsAppComp(String objectId, User user)
    {
    	List<Map<String, Object>> resultListMap = maWoDayRptDetailDAO.findRptInfo(objectId, user.getCompNo());
    	
    	for(Map<String, Object> rMap: resultListMap)
    	{
    		String pminsId =  rMap.get("PMINSID").toString();
        	String pmId = rMap.get("PMID").toString();
        	
        	maPmMstrDetailService.updatePointRefVal(pmId, pminsId, user);
    	}
    }
    
    public void updatePminsdlist(AppReqDetailDTO appReqDetailDTO, User user) throws Exception
    {
        WorkPmiDInsCommonDTO workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
        WorkPmiDInsDetailDTO workPmiDInsDetailDTO = new WorkPmiDInsDetailDTO();
        
        List<Map<String, Object>> resultListMap = maWoDayRptDetailDAO.findDailyRptInfo(appReqDetailDTO.getObjectId(), user.getCompNo());
        
        if(!CommonUtil.isNullCheck(resultListMap)) {
            
            for(Map<String, Object> rMap: resultListMap)
            {
                String pminsId =  rMap.get("PMINSID").toString();
                String wrkdayrptType = (CommonUtil.isNullCheck(rMap.get("WRKDAYRPT_TYPE")))?"":rMap.get("WRKDAYRPT_TYPE").toString();
                
                workPmiDInsCommonDTO = new WorkPmiDInsCommonDTO();
                workPmiDInsCommonDTO.setPmInsDListId(pminsId);
                
                workPmiDInsDetailDTO = new WorkPmiDInsDetailDTO();
                workPmiDInsDetailDTO = workPmiDInsDetailService.findDetail(workPmiDInsCommonDTO, user);
                
                if ("MR".equals(wrkdayrptType)) 
                {
                    workPmiDInsDetailDTO.setReviewDate(DateUtil.getDate());
                    workPmiDInsDetailDTO.setReviewBy(user.getEmpId());
                }
                else if(!"STOPEQ".equals(wrkdayrptType)
                        && !"MP".equals(wrkdayrptType))
                {
                    workPmiDInsDetailDTO.setApprDate(DateUtil.getDate());
                    workPmiDInsDetailDTO.setApprBy(user.getEmpId());
                }
                
                workPmiDInsDetailService.updateDetail(workPmiDInsDetailDTO, user);
            }
        }
    }
    
    public void updatePminslist(AppReqDetailDTO appReqDetailDTO, User user) throws Exception
    {
        WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
        WorkPmiDetailDTO workPmiDetailDTO = new WorkPmiDetailDTO();
        
        List<Map<String, Object>> resultListMap = maWoDayRptDetailDAO.findRptInfo(appReqDetailDTO.getObjectId(), user.getCompNo());
        
        if(!CommonUtil.isNullCheck(resultListMap)) {
            
            for(Map<String, Object> rMap: resultListMap)
            {
                String pminsId =  rMap.get("PMINSID").toString();
                String wrkdayrptType = (CommonUtil.isNullCheck(rMap.get("WRKDAYRPT_TYPE")))?"":rMap.get("WRKDAYRPT_TYPE").toString();
                
                workPmiCommonDTO = new WorkPmiCommonDTO();
                workPmiCommonDTO.setPminslistId(pminsId);
                
                workPmiDetailDTO = new WorkPmiDetailDTO();
                workPmiDetailDTO = workPmiDetailService.findDetail(workPmiCommonDTO, user);
                
                if ("MR".equals(wrkdayrptType)) 
                {
                    workPmiDetailDTO.setReviewDate(DateUtil.getDate());
                    workPmiDetailDTO.setReviewBy(user.getEmpId());
                }
                else
                {
                    workPmiDetailDTO.setApprDate(DateUtil.getDate());
                    workPmiDetailDTO.setApprBy(user.getEmpId());
                }
                
                workPmiDetailService.updateDetail(workPmiDetailDTO, user);
            }
        }
    }

    public String chkPmListCnt(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) throws Exception {
        return maWoDayRptPmListDAO.findTotalCount(maWoDayRptCommonDTO, user);
    }
    
    public String chkPmListComplete(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) throws Exception {
        return maWoDayRptPmListDAO.findPmCompleteCount(maWoDayRptCommonDTO, user);
    }

    @Override
    public String valCheckBd(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) throws Exception
    {
        String rtnMsg = "-1";

        List<ListOrderedMap> findList = maWoDayRptPmListDAO.findList(maWoDayRptCommonDTO, user);
        
        for (ListOrderedMap map : findList) {
            String pmPointRsltStatus = (String) map.get("pmPointRsltStatus");

            if ("BD".equals(pmPointRsltStatus)) {
                rtnMsg = "이상인 점검결과가 존재합니다. 그래도 결재하시겠습니까?";
                break;
            }
        }
        
        return rtnMsg;
    }
}
