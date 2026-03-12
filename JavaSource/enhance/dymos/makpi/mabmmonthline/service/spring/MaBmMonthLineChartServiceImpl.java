package enhance.dymos.makpi.mabmmonthline.service.spring;

import java.util.List;

import enhance.dymos.makpi.mabmmonthline.dao.MaBmMonthLineChartDAO;
import enhance.dymos.makpi.mabmmonthline.dto.MaBmMonthLineChartDTO;
import enhance.dymos.makpi.mabmmonthline.service.MaBmMonthLineChartService;

/**
 * 예방점검경향분석 serviceimpl
 * @author kim21017
 * @version $Id: MaBmMonthLineChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maBmMonthLineChartServiceTarget"
 * @spring.txbn id="maBmMonthLineChartService"
 * @spring.property name="maBmMonthLineChartDAO" ref="maBmMonthLineChartDAO"
 */
public class MaBmMonthLineChartServiceImpl implements MaBmMonthLineChartService
{
    private MaBmMonthLineChartDAO maBmMonthLineChartDAO = null;

    public MaBmMonthLineChartDAO getMaBmMonthLineChartDAO() {
		return maBmMonthLineChartDAO;
	}

	public void setMaBmMonthLineChartDAO(MaBmMonthLineChartDAO maBmMonthLineChartDAO) {
		this.maBmMonthLineChartDAO = maBmMonthLineChartDAO;
	}

	public List findPmList(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {      
        return maBmMonthLineChartDAO.findPmList(maBmMonthLineChartDTO);
    }
	
	public List findPmChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {      
        return maBmMonthLineChartDAO.findPmChart(maBmMonthLineChartDTO);
    }
	public List findDailyChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {      
        return maBmMonthLineChartDAO.findDailyChart(maBmMonthLineChartDTO);
    }
	public List findYearChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {      
        return maBmMonthLineChartDAO.findYearChart(maBmMonthLineChartDTO);
    }
	public List findDetailList(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {      
        return maBmMonthLineChartDAO.findDetailList(maBmMonthLineChartDTO);
    }
	public List findDailyList(MaBmMonthLineChartDTO maBmMonthLineChartDTO)
    {      
        return maBmMonthLineChartDAO.findDailyList(maBmMonthLineChartDTO);
    }
}