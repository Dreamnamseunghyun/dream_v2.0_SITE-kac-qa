package dream.work.cal.pmyear.service.spring;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.util.CommonUtil;
import dream.work.cal.pmyear.dao.MaWoYearSchedDetailDAO;
import dream.work.cal.pmyear.dao.MaWoYearSchedListDAO;
import dream.work.cal.pmyear.dto.MaWoYearSchedCommonDTO;
import dream.work.cal.pmyear.dto.MaWoYearSchedDetailDTO;
import dream.work.cal.pmyear.service.MaWoYearSchedListService;

/**
 * 연간작업일정 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaWoYearSchedListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoYearSchedListServiceTarget"
 * @spring.txbn id="maWoYearSchedListService"
 * @spring.property name="maWoYearSchedListDAO" ref="maWoYearSchedListDAO"
 * @spring.property name="maWoYearSchedDetailDAO" ref="maWoYearSchedDetailDAO"
 */
public class MaWoYearSchedListServiceImpl implements MaWoYearSchedListService
{
    private MaWoYearSchedListDAO maWoYearSchedListDAO = null;
    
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

    public MaWoYearSchedListDAO getMaWoYearSchedListDAO() {
		return maWoYearSchedListDAO;
	}

	public void setMaWoYearSchedListDAO(MaWoYearSchedListDAO maWoYearSchedListDAO) {
		this.maWoYearSchedListDAO = maWoYearSchedListDAO;
	}

	public List findSchedList(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user)
    {      
        return maWoYearSchedListDAO.findSchedList(maWoYearSchedCommonDTO,user);
    }
	public String[][] findSchedule(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user) throws IOException{
		
		return maWoYearSchedListDAO.findSchedule(maWoYearSchedCommonDTO,user);
	}
	
	public int deleteSched(String[] deleteRows,String compNo) throws Exception{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoYearSchedListDAO.deleteSched(id,compNo);
            }
        return result;
    }

    public void updateSchedule(List gridList, User user)
    {
        MaWoYearSchedDetailDTO maWoYearSchedDetailDTO = new MaWoYearSchedDetailDTO();
        
        for(Object obj : gridList)
        {
            Map rowMap = (Map)obj;
            String scheDate     = (String)rowMap.get("SCHEDDATE");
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

    @Override
    public String findTotalCount(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user)
    {
        return maWoYearSchedListDAO.findTotalCount(maWoYearSchedCommonDTO,user);
    }

	@Override
	public List findSchedule2(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user) {
		return maWoYearSchedListDAO.findSchedule2(maWoYearSchedCommonDTO,user);
	}
}

