package enhance.dymos.makpi.mabmdaily.service.spring;

import java.util.List;

import enhance.dymos.makpi.mabmdaily.dao.MaBmDailyChartDAO;
import enhance.dymos.makpi.mabmdaily.dto.MaBmDailyChartDTO;
import enhance.dymos.makpi.mabmdaily.service.MaBmDailyChartService;

/**
 * 일별 BD 지표 serviceimpl
 * @author kim21017
 * @version $Id: MaBmDailyChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maBmDailyChartServiceTarget"
 * @spring.txbn id="maBmDailyChartService"
 * @spring.property name="maBmDailyChartDAO" ref="maBmDailyChartDAO"
 */
public class MaBmDailyChartServiceImpl implements MaBmDailyChartService
{
    private MaBmDailyChartDAO maBmDailyChartDAO = null;

    public MaBmDailyChartDAO getMaBmDailyChartDAO() {
		return maBmDailyChartDAO;
	}

	public void setMaBmDailyChartDAO(MaBmDailyChartDAO maBmDailyChartDAO) {
		this.maBmDailyChartDAO = maBmDailyChartDAO;
	}
	public List findTypeList(MaBmDailyChartDTO maBmDailyChartDTO)
    {
        return maBmDailyChartDAO.findTypeList(maBmDailyChartDTO);
    }
}