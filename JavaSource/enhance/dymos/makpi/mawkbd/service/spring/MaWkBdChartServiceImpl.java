package enhance.dymos.makpi.mawkbd.service.spring;

import java.util.List;

import enhance.dymos.makpi.mawkbd.dao.MaWkBdChartDAO;
import enhance.dymos.makpi.mawkbd.dto.MaWkBdChartDTO;
import enhance.dymos.makpi.mawkbd.service.MaWkBdChartService;

/**
 * 설비별 BD 현황 지표 serviceimpl
 * @author kim21017
 * @version $Id: MaWkBdChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWkBdChartServiceTarget"
 * @spring.txbn id="maWkBdChartService"
 * @spring.property name="maWkBdChartDAO" ref="maWkBdChartDAO"
 */
public class MaWkBdChartServiceImpl implements MaWkBdChartService
{
    private MaWkBdChartDAO maWkBdChartDAO = null;

    public MaWkBdChartDAO getMaWkBdChartDAO() {
		return maWkBdChartDAO;
	}

	public void setMaWkBdChartDAO(MaWkBdChartDAO maWkBdChartDAO) {
		this.maWkBdChartDAO = maWkBdChartDAO;
	}

	public List findList(MaWkBdChartDTO maWkBdChartDTO)
    {      
        return maWkBdChartDAO.findList(maWkBdChartDTO);
    }

    public List findChartList(MaWkBdChartDTO maWkBdChartDTO)
    {
        return maWkBdChartDAO.findChartList(maWkBdChartDTO);
    }
}