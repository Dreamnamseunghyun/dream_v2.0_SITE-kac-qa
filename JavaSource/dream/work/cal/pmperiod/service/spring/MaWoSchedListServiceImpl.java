package dream.work.cal.pmperiod.service.spring;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.cal.pmperiod.dao.MaWoSchedListDAO;
import dream.work.cal.pmperiod.dto.MaWoSchedCommonDTO;
import dream.work.cal.pmperiod.service.MaWoSchedListService;
import dream.work.cal.pmyear.dao.MaWoYearSchedDetailDAO;
import dream.work.cal.pmyear.dto.MaWoYearSchedDetailDTO;

/**
 * 예방작업일정(기간) - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaWoSchedListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoSchedListServiceTarget"
 * @spring.txbn id="maWoSchedListService"
 * @spring.property name="maWoSchedListDAO" ref="maWoSchedListDAO"
 * @spring.property name="maWoYearSchedDetailDAO" ref="maWoYearSchedDetailDAO"
 */
public class MaWoSchedListServiceImpl implements MaWoSchedListService
{
    private MaWoSchedListDAO maWoSchedListDAO = null;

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

    public MaWoSchedListDAO getMaWoSchedListDAO() {
		return maWoSchedListDAO;
	}

	public void setMaWoSchedListDAO(MaWoSchedListDAO maWoSchedListDAO) {
		this.maWoSchedListDAO = maWoSchedListDAO;
	}

	public List findSchedList(MaWoSchedCommonDTO maWoSchedCommonDTO, User user)
    {      
        return maWoSchedListDAO.findSchedList(maWoSchedCommonDTO, user);
    }
	public String findTotalCount(MaWoSchedCommonDTO maWoSchedCommonDTO, User user)
    {
        return maWoSchedListDAO.findTotalCount(maWoSchedCommonDTO, user);
    }
	
	public int deleteSched(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                // Work Order가 작성중인 상태만 삭제가 가능함.
            	if (maWoSchedListDAO.canDeleteWorkOrder(id, compNo)){
                	result = result + maWoSchedListDAO.deleteSched(id, compNo);
                }
            }
        return result;
    }
	



    public void updateSchedule(List gridList, User user)
    {
        MaWoYearSchedDetailDTO maWoYearSchedDetailDTO = new MaWoYearSchedDetailDTO();
        
        for(Object obj : gridList)
        {
            Map rowMap = (Map)obj;
            String scheDate     = ((String)rowMap.get("SCHEDDATE")).substring(0, 10);
            String pmSchedId    = (String)rowMap.get("PMSCHEDID");
            String compNo       = user.getCompNo();

            if(scheDate == "") continue;
            
            maWoYearSchedDetailDTO.setSchedDate(scheDate);
            maWoYearSchedDetailDTO.setPmSchedId(pmSchedId);
            maWoYearSchedDetailDTO.setCompNo(compNo);
            
            maWoYearSchedDetailDAO.updateDetail(maWoYearSchedDetailDTO);
        }
        
    }
}

