package enhance.dymos.makpi.mamonitoring.service.spring;

import java.io.IOException;
import java.util.List;

import dream.work.cal.womonth.dto.MaWoMonthWoCommonDTO;
import enhance.dymos.makpi.mamonitoring.dao.MaMonitoringDAO;
import enhance.dymos.makpi.mamonitoring.dto.MaMonitoringCommonDTO;
import enhance.dymos.makpi.mamonitoring.service.MaMonitoringService;

/**
 * 체코 레포트 serviceimpl
 * @author kim21017
 * @version $Id: MaMonitoringServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maMonitoringServiceTarget"
 * @spring.txbn id="maMonitoringService"
 * @spring.property name="maMonitoringDAO" ref="maMonitoringDAO"
 */
public class MaMonitoringServiceImpl implements MaMonitoringService
{
    private MaMonitoringDAO maMonitoringDAO = null;

    public MaMonitoringDAO getMaMonitoringDAO() {
		return maMonitoringDAO;
	}

	public void setMaMonitoringDAO(MaMonitoringDAO maMonitoringDAO) {
		this.maMonitoringDAO = maMonitoringDAO;
	}

	public List findPmList(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {      
        return maMonitoringDAO.findPmList(maMonitoringCommonDTO);
    }
	
	public List findPmChart(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {      
        return maMonitoringDAO.findPmChart(maMonitoringCommonDTO);
    }
	public List findYearChart(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {      
        return maMonitoringDAO.findYearChart(maMonitoringCommonDTO);
    }
	public List findDetailList(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {      
        return maMonitoringDAO.findDetailList(maMonitoringCommonDTO);
    }
	public List findList(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {      
        return maMonitoringDAO.findList(maMonitoringCommonDTO);
    }
	public List findList3(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception
    {      
        return maMonitoringDAO.findList3(maMonitoringCommonDTO);
    }
	public List findPmwList(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception
    {      
        return maMonitoringDAO.findPmwList(maMonitoringCommonDTO);
    }
	public List findMttrChart(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {      
        return maMonitoringDAO.findMttrChart(maMonitoringCommonDTO);
    }
	public List findMtbfChart(MaMonitoringCommonDTO maMonitoringCommonDTO)
    {      
        return maMonitoringDAO.findMtbfChart(maMonitoringCommonDTO);
    }
	public List findDinspChart(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception
    {      
        return maMonitoringDAO.findDinspChart(maMonitoringCommonDTO);
    }
	public List findPmwChart(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception
    {      
        return maMonitoringDAO.findPmwChart(maMonitoringCommonDTO);
    }
	public String[][] findSchedule(MaMonitoringCommonDTO maMonitoringCommonDTO) throws IOException{
		
		return maMonitoringDAO.findSchedule(maMonitoringCommonDTO);
	}

}
