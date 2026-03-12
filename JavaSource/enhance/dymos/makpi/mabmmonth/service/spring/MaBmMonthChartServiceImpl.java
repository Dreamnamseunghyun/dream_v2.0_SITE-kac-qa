package enhance.dymos.makpi.mabmmonth.service.spring;

import java.util.List;

import enhance.dymos.makpi.mabmmonth.dao.MaBmMonthChartDAO;
import enhance.dymos.makpi.mabmmonth.dto.MaBmMonthChartDTO;
import enhance.dymos.makpi.mabmmonth.service.MaBmMonthChartService;

/**
 * 예방점검경향분석 serviceimpl
 * @author kim21017
 * @version $Id: MaBmMonthChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maBmMonthChartServiceTarget"
 * @spring.txbn id="maBmMonthChartService"
 * @spring.property name="maBmMonthChartDAO" ref="maBmMonthChartDAO"
 */
public class MaBmMonthChartServiceImpl implements MaBmMonthChartService
{
    private MaBmMonthChartDAO maBmMonthChartDAO = null;

    public MaBmMonthChartDAO getMaBmMonthChartDAO() {
		return maBmMonthChartDAO;
	}

	public void setMaBmMonthChartDAO(MaBmMonthChartDAO maBmMonthChartDAO) {
		this.maBmMonthChartDAO = maBmMonthChartDAO;
	}

	public List findPmList(MaBmMonthChartDTO maBmMonthChartDTO)
    {      
        return maBmMonthChartDAO.findPmList(maBmMonthChartDTO);
    }
	
	public List findPmChart(MaBmMonthChartDTO maBmMonthChartDTO)
    {      
        return maBmMonthChartDAO.findPmChart(maBmMonthChartDTO);
    }
	public List findYearChart(MaBmMonthChartDTO maBmMonthChartDTO)
    {      
        return maBmMonthChartDAO.findYearChart(maBmMonthChartDTO);
    }
}