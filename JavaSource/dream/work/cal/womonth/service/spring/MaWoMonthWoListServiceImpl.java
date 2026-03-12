package dream.work.cal.womonth.service.spring;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.cal.pmyear.dao.MaWoYearSchedDetailDAO;
import dream.work.cal.womonth.dao.MaWoMonthWoListDAO;
import dream.work.cal.womonth.dto.MaWoMonthWoCommonDTO;
import dream.work.cal.womonth.service.MaWoMonthWoListService;

/**
 * 월간작업일정 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: MaWoMonthWoListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoMonthWoListServiceTarget"
 * @spring.txbn id="maWoMonthWoListService"
 * @spring.property name="maWoMonthWoListDAO" ref="maWoMonthWoListDAO"
 * @spring.property name="maWoYearSchedDetailDAO" ref="maWoYearSchedDetailDAO"
 */
public class MaWoMonthWoListServiceImpl implements MaWoMonthWoListService
{
    private MaWoMonthWoListDAO maWoMonthWoListDAO = null;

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

    public MaWoMonthWoListDAO getMaWoMonthWoListDAO() {
		return maWoMonthWoListDAO;
	}

	public void setMaWoMonthWoListDAO(MaWoMonthWoListDAO maWoMonthWoListDAO) {
		this.maWoMonthWoListDAO = maWoMonthWoListDAO;
	}

	public List findSchedList(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO, User loginUser)
    {      
        return maWoMonthWoListDAO.findSchedList(maWoMonthWoCommonDTO,loginUser);
    }
	public String findTotalCount(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO, User user)
    {
        return maWoMonthWoListDAO.findTotalCount(maWoMonthWoCommonDTO, user);
    }
	public String[][] findSchedule(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO, User user) throws IOException{
		
		return maWoMonthWoListDAO.findSchedule(maWoMonthWoCommonDTO,user);
	}
	
	public int deleteSched(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoMonthWoListDAO.deleteSched(id, compNo);
                result = result + maWoMonthWoListDAO.create4wp(id, compNo);
            }
        return result;
    }
	public List getReportView(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO) {
		Map<String, Object> reportMap = null;
        List<Map<String, Object>> reportList = new ArrayList<Map<String, Object>>();
        
        String[] wkorId = maWoMonthWoCommonDTO.getSelectedWkorId().split(",");
        //맨앞은 빈칸이라 1부터
        for (int i = 1; i < wkorId.length; i++) {
        	List detailList = maWoMonthWoListDAO.findReportWoList(wkorId[i], maWoMonthWoCommonDTO);
        	reportMap = (Map)detailList.get(0);
        	
        	reportMap.put("CRAFT_LIST", maWoMonthWoListDAO.findReportWoCraftList(wkorId[i], maWoMonthWoCommonDTO));
         	reportMap.put("PART_LIST", maWoMonthWoListDAO.findReportWoPartList(wkorId[i], maWoMonthWoCommonDTO));
         	reportMap.put("POINT_LIST", maWoMonthWoListDAO.findReportWoPointList(wkorId[i], maWoMonthWoCommonDTO));
         	reportMap.put("EQ_LIST", maWoMonthWoListDAO.findReportWoEqList(wkorId[i], maWoMonthWoCommonDTO));
        	reportList.add((Map)reportMap);
		}
        
		return reportList;
	}
}

