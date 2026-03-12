package enhance.kac.work.rpt.rinseditrpt.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import dream.pers.appreq.dto.AppReqDetailDTO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiPointDetailDTO;
import dream.work.pmi.list.service.WorkPmiPointDetailService;
import enhance.kac.rpt.rins.edit.insreseditins.dto.InsResEditInsListDTO;
import enhance.kac.rpt.rins.edit.kacrptrinsedit.dto.RptRinsEditDTO;
import enhance.kac.work.rpt.rinseditrpt.dao.KacRptRinsEditRptDAO;
import enhance.kac.work.rpt.rinseditrpt.dto.KacRptRinsEditRptDTO;
import enhance.kac.work.rpt.rinseditrpt.service.KacRptRinsEditRptService;


/**
 * 점검결과수정결재
 * @author  kane9529
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacRptRinsEditRptServiceTarget"
 * @spring.txbn id="kacRptRinsEditRptService"
 * @spring.property name="kacRptRinsEditRptDAO" ref="kacRptRinsEditRptDAO"
 */
public class KacRptRinsEditRptServiceImpl implements KacRptRinsEditRptService
{
    private KacRptRinsEditRptDAO kacRptRinsEditRptDAO = null;

    public KacRptRinsEditRptDAO getKacRptRinsEditRptDAO() {
		return kacRptRinsEditRptDAO;
	}

	public void setKacRptRinsEditRptDAO(KacRptRinsEditRptDAO kacRptRinsEditRptDAO)
	{
		this.kacRptRinsEditRptDAO = kacRptRinsEditRptDAO;
	}
	
	@Override
	public List findList(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user)
    {      
        return kacRptRinsEditRptDAO.find(kacRptRinsEditRptDTO, user);
    }
	
	@Override
	public String findTotalCount(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception 
	{
		return kacRptRinsEditRptDAO.findTotalCount(kacRptRinsEditRptDTO, user);
	}
	
	@Override
    public int deleteList( String[] deleteRows, User user) throws Exception
    {
        int result = 0;

        if(!CommonUtil.isNullCheck(deleteRows))
        {
        	for(String id : deleteRows)
        	{
        		result = result + kacRptRinsEditRptDAO.delete(id, user);
        	}
        }
        return result;
    }
	
	@Override
    public int insert(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception
    {
        return kacRptRinsEditRptDAO.insert(kacRptRinsEditRptDTO, user);
    }
	
	@Override
    public int update(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception
    {
         return kacRptRinsEditRptDAO.update(kacRptRinsEditRptDTO, user);
    }

	@Override
	public String validCheck(KacRptRinsEditRptDTO kacRptRinsEditRptDTO, User user) throws Exception
	{
		List<Map> list = this.findList(kacRptRinsEditRptDTO, user); 
		
		return String.valueOf(list.size());
	}

	@Override
	public void appProcess(AppReqDetailDTO appReqDetailDTO,User user)  
	{

		String apprStatus = appReqDetailDTO.getApprStatus();
		
		if("C".equals(apprStatus))
		{
			kacRptRinsEditRptDAO.complete(appReqDetailDTO);
			
			String objectId = appReqDetailDTO.getObjectId();
			
			List<Map> pminsList = kacRptRinsEditRptDAO.findPminsList(objectId,user);
			
			for(Map pmins : pminsList) 
			{
				RptRinsEditDTO rptRinsEditDTO = (RptRinsEditDTO) CommonUtil.makeDTO(pmins,RptRinsEditDTO.class);
				try 
				{
					this.updatePointResultValue(rptRinsEditDTO, user);
				} 
				catch (Exception e1) 
				{
					e1.printStackTrace();
				}
			}
		}
		
		else if("D".equals(apprStatus))
		{
			kacRptRinsEditRptDAO.complete(appReqDetailDTO);
		}
		else if( "".equals(apprStatus))
		{
			appReqDetailDTO.setApprStatus("W");
		}
		
		kacRptRinsEditRptDAO.setStatus(appReqDetailDTO);
	}
	
	public void updatePointResultValue(RptRinsEditDTO rptRinsEditDTO, User user) throws Exception
    {
		boolean isPmInsResultBD = false;
		
		// 점검항목
		List<Map<String,Object>> pminsPointList = kacRptRinsEditRptDAO.findPminsPoint(rptRinsEditDTO.getZpminslistId(),user);
		for(Map<String,Object> pminspoint: pminsPointList)
		{
	        InsResEditInsListDTO insResEditInsListDTO = (InsResEditInsListDTO) CommonUtil.makeDTO(pminspoint,InsResEditInsListDTO.class);
	        // 하나라도 BD인 경우 점검결과서  BD 상태체크
		    if( "BD".equals(insResEditInsListDTO.getInsResultId()) ){
		        isPmInsResultBD = true;
		    }
		    
		    this.updatePminspointAndNgPoint(insResEditInsListDTO, user);
		}
		
		// 점검항목에 따른 최종 점검결과서 상태 set
		rptRinsEditDTO.setPmPointRsltStatus(isPmInsResultBD ? "BD" : "GD");
		// 점검결과서 update
        kacRptRinsEditRptDAO.updatePminsList(rptRinsEditDTO, user);
    }

    private void updatePminspointAndNgPoint(InsResEditInsListDTO insResEditInsListDTO, User user) throws Exception{
        
        WorkPmiCommonDTO workPmiCommonDTO = new WorkPmiCommonDTO();
        WorkPmiPointDetailDTO workPmiPointDetailDTO = new WorkPmiPointDetailDTO();
        WorkPmiPointDetailService workPmiPointDetailService = (WorkPmiPointDetailService) CommonUtil.getBean("workPmiPointDetailService");
        
        // 점검항목 찾기
        String pminslistId = insResEditInsListDTO.getPminslistId();
        String pmInsPointId = insResEditInsListDTO.getPminsPointId();
        String pmPointId = insResEditInsListDTO.getPmpointId();
        workPmiPointDetailDTO = workPmiPointDetailService.findDetail(pminslistId, pmInsPointId, pmPointId, user);
        
        // 필수값
        workPmiCommonDTO.setCompNo(user.getCompNo());
        workPmiCommonDTO.setPminslistId(insResEditInsListDTO.getPminslistId());
        
        // 수정가능한 값
        // TAPMINSPOINT update
        // result_value, pm_point_rslt_status, pm_point_rep_status
        workPmiPointDetailDTO.setResultValue(insResEditInsListDTO.getInsValue());
        workPmiPointDetailDTO.setPmPointRsltStatus(insResEditInsListDTO.getInsResultId());
        
        // 점검항목 update, 이상점검이력 update
        workPmiPointDetailService.updateDetail(workPmiPointDetailDTO, workPmiCommonDTO);
    } 
	
}