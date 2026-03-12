package enhance.dymos.makpi.mabmyear.service.spring;

import java.util.List;

import enhance.dymos.makpi.mabmyear.dao.MaBmYearChartDAO;
import enhance.dymos.makpi.mabmyear.dto.MaBmYearChartDTO;
import enhance.dymos.makpi.mabmyear.service.MaBmYearChartService;

/**
 * 예방점검경향분석 serviceimpl
 * @author kim21017
 * @version $Id: MaBmYearChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maBmYearChartServiceTarget"
 * @spring.txbn id="maBmYearChartService"
 * @spring.property name="maBmYearChartDAO" ref="maBmYearChartDAO"
 */
public class MaBmYearChartServiceImpl implements MaBmYearChartService
{
    private MaBmYearChartDAO maBmYearChartDAO = null;

    public MaBmYearChartDAO getMaBmYearChartDAO() {
		return maBmYearChartDAO;
	}

	public void setMaBmYearChartDAO(MaBmYearChartDAO maBmYearChartDAO) {
		this.maBmYearChartDAO = maBmYearChartDAO;
	}

	public List findPmList(MaBmYearChartDTO maBmYearChartDTO)
    {      
        return maBmYearChartDAO.findPmList(maBmYearChartDTO);
    }
	
	public List findRateList(MaBmYearChartDTO maBmYearChartDTO)
    {      
        return maBmYearChartDAO.findRateList(maBmYearChartDTO);
    }
	
	public List findPmChart(MaBmYearChartDTO maBmYearChartDTO)
    {      
        return maBmYearChartDAO.findPmChart(maBmYearChartDTO);
    }
}