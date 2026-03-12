package dream.work.cal.pmmonth.service.spring;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import dream.work.cal.pmmonth.dao.MaWoMonthSchedListDAO;
import dream.work.cal.pmmonth.dto.MaWoMonthSchedCommonDTO;
import dream.work.cal.pmmonth.service.MaWoMonthSchedListService;
import dream.work.cal.pmyear.dao.MaWoYearSchedDetailDAO;
import dream.work.cal.pmyear.dto.MaWoYearSchedDetailDTO;

/**
 * 월간예방일정 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaWoMonthSchedListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoMonthSchedListServiceTarget"
 * @spring.txbn id="maWoMonthSchedListService"
 * @spring.property name="maWoMonthSchedListDAO" ref="maWoMonthSchedListDAO"
 * @spring.property name="maWoYearSchedDetailDAO" ref="maWoYearSchedDetailDAO"
 */
public class MaWoMonthSchedListServiceImpl implements MaWoMonthSchedListService
{
    private MaWoMonthSchedListDAO maWoMonthSchedListDAO = null;

    private MaWoYearSchedDetailDAO maWoYearSchedDetailDAO = null;

    
    public MaWoYearSchedDetailDAO getMaWoYearSchedDetailDAO()
    {
        return maWoYearSchedDetailDAO;
    }

    public void setMaWoYearSchedDetailDAO(
            MaWoYearSchedDetailDAO maWoYearSchedDetailDAO)
    {
        this.maWoYearSchedDetailDAO = maWoYearSchedDetailDAO;
    }

    public MaWoMonthSchedListDAO getMaWoMonthSchedListDAO() {
		return maWoMonthSchedListDAO;
	}

	public void setMaWoMonthSchedListDAO(MaWoMonthSchedListDAO maWoMonthSchedListDAO) {
		this.maWoMonthSchedListDAO = maWoMonthSchedListDAO;
	}

	public List findSchedList(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, User user)
    {      
        return maWoMonthSchedListDAO.findSchedList(maWoMonthSchedCommonDTO,user);
    }
	public String findTotalCount(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, User user)
    {
        return maWoMonthSchedListDAO.findTotalCount(maWoMonthSchedCommonDTO, user);
    }
	public String[][] findSchedule(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, User user) throws IOException{
		
		return maWoMonthSchedListDAO.findSchedule(maWoMonthSchedCommonDTO, user);
	}
	
	public int deleteSched(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoMonthSchedListDAO.deleteSched(id, compNo);
            }
        return result;
    }
	
	public void monthlyScheduled(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO,User user) throws Exception{

//		int result = 0;
		
		String[] nextSchedList = maWoMonthSchedListDAO.nextSchedList(maWoMonthSchedCommonDTO, user);
		
		if(nextSchedList!=null&&nextSchedList.length>0){
			for(String id:nextSchedList){
				maWoMonthSchedListDAO.SP_PM_MAKE_WO_BYONE(user.getCompNo(), user.getUserNo(),id);
//				//W/O 생성
//				result +=maWoMonthSchedListDAO.createWorkOrder(maWoMonthSchedCommonDTO,id);
//				//PM스케쥴 상태 변경
//				result +=maWoMonthSchedListDAO.updatePmSchedStatus(maWoMonthSchedCommonDTO,id);
//				//W/O 부품,작업자,점검포인트 생성
//				result +=maWoMonthSchedListDAO.createWoPart(maWoMonthSchedCommonDTO, id);
//				result +=maWoMonthSchedListDAO.createWoCraft(maWoMonthSchedCommonDTO, id);
//				result +=maWoMonthSchedListDAO.createWoPoint(maWoMonthSchedCommonDTO, id);
//				//PM마스터 lastschdate 변경 
//				result += maWoMonthSchedListDAO.updateLastSchDate( maWoMonthSchedCommonDTO,id);
			}
		}
//		return result;
    }
	
	public void dailyScheduled(String[] fixRows, MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO,User user) throws Exception{
		
//		int result = 0;
        
        if(!fixRows.equals(null))
            for(String id : fixRows)
            {
            	String pmSchedStatus = maWoMonthSchedListDAO.pmSchedStatus(id, maWoMonthSchedCommonDTO.getCompNo());
            	if("P".equals(pmSchedStatus)){
            		maWoMonthSchedListDAO.SP_PM_MAKE_WO_BYONE(user.getCompNo(), user.getUserNo(),id);
            		
//            	//W/O 생성
//                result = result + maWoMonthSchedListDAO.createWorkOrder(maWoMonthSchedCommonDTO,id);
//                //PM스케쥴 상태 변경
//                result = result + maWoMonthSchedListDAO.updatePmSchedStatus(maWoMonthSchedCommonDTO,id);
//                //W/O 부품,작업자,점검포인트 생성
//                result = result + maWoMonthSchedListDAO.createWoPart(maWoMonthSchedCommonDTO, id);
//                result = result + maWoMonthSchedListDAO.createWoCraft(maWoMonthSchedCommonDTO, id);
//                result = result + maWoMonthSchedListDAO.createWoPoint(maWoMonthSchedCommonDTO, id);
//                //PM마스터 lastschdate 변경 
//                result = result + maWoMonthSchedListDAO.updateLastSchDate( maWoMonthSchedCommonDTO,id);
            	}
            }
//        return result;
    }


    public void updateSchedule(List gridList, User user)
    {
        MaWoYearSchedDetailDTO maWoYearSchedDetailDTO = new MaWoYearSchedDetailDTO();
        
        for(Object obj : gridList)
        {
            Map rowMap = (Map)obj;
            String scheDate     = ((String)rowMap.get("SCHEDDATE"));
            String pmSchedId    = (String)rowMap.get("PMSCHEDID");
            String compNo       = user.getCompNo();

            if(scheDate == "") continue;
            
            if(scheDate.indexOf("-") == -1)scheDate = CommonUtil.convertDate(scheDate);
            
            maWoYearSchedDetailDTO.setSchedDate(scheDate);
            maWoYearSchedDetailDTO.setPmSchedId(pmSchedId);
            maWoYearSchedDetailDTO.setCompNo(compNo);
            
            maWoYearSchedDetailDAO.updateDetail(maWoYearSchedDetailDTO);
        }
        
    }
    
}

