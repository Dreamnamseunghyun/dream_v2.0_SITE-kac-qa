package enhance.dymos.makpi.mabmdailyline.service.spring;

import java.util.List;

import enhance.dymos.makpi.mabmdailyline.dao.MaBmDailyLineChartDAO;
import enhance.dymos.makpi.mabmdailyline.dto.MaBmDailyLineChartDTO;
import enhance.dymos.makpi.mabmdailyline.service.MaBmDailyLineChartService;

/**
 * 일별BD지표(라인별) serviceimpl
 * @author kim21017
 * @version $Id: MaBmDailyLineChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maBmDailyLineChartServiceTarget"
 * @spring.txbn id="maBmDailyLineChartService"
 * @spring.property name="maBmDailyLineChartDAO" ref="maBmDailyLineChartDAO"
 */
public class MaBmDailyLineChartServiceImpl implements MaBmDailyLineChartService
{
    private MaBmDailyLineChartDAO maBmDailyLineChartDAO = null;

    public MaBmDailyLineChartDAO getMaBmDailyLineChartDAO() {
		return maBmDailyLineChartDAO;
	}

	public void setMaBmDailyLineChartDAO(MaBmDailyLineChartDAO maBmDailyLineChartDAO) {
		this.maBmDailyLineChartDAO = maBmDailyLineChartDAO;
	}

	public List findLineList(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {
        return maBmDailyLineChartDAO.findLineList(maBmDailyLineChartDTO);
    }
	public List findTypeList(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {
        return maBmDailyLineChartDAO.findTypeList(maBmDailyLineChartDTO);
    }
	public List findTopList(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {
        return maBmDailyLineChartDAO.findTopList(maBmDailyLineChartDTO);
    }
	public List findTopChart(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {
        return maBmDailyLineChartDAO.findTopChart(maBmDailyLineChartDTO);
    }
}