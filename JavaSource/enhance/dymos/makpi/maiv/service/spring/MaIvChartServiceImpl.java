package enhance.dymos.makpi.maiv.service.spring;

import java.util.List;

import enhance.dymos.makpi.maiv.dao.MaIvChartDAO;
import enhance.dymos.makpi.maiv.dto.MaIvChartDTO;
import enhance.dymos.makpi.maiv.service.MaIvChartService;

/**
 * 투자지표 serviceimpl
 * @author kim21017
 * @version $Id: MaIvChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maIvChartServiceTarget"
 * @spring.txbn id="maIvChartService"
 * @spring.property name="maIvChartDAO" ref="maIvChartDAO"
 */
public class MaIvChartServiceImpl implements MaIvChartService
{
    private MaIvChartDAO maIvChartDAO = null;

    public MaIvChartDAO getMaIvChartDAO() {
		return maIvChartDAO;
	}

	public void setMaIvChartDAO(MaIvChartDAO maIvChartDAO) {
		this.maIvChartDAO = maIvChartDAO;
	}

	public List findList(MaIvChartDTO maIvChartDTO)
    {      
        return maIvChartDAO.findList(maIvChartDTO);
    }
	
	public List findDetailList(MaIvChartDTO maIvChartDTO)
    {      
        return maIvChartDAO.findDetailList(maIvChartDTO);
    }
	
	public List findChart(MaIvChartDTO maIvChartDTO)
    {      
        return maIvChartDAO.findChart(maIvChartDTO);
    }
}