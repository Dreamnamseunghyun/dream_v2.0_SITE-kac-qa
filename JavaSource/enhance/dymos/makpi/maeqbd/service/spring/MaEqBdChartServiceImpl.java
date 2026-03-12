package enhance.dymos.makpi.maeqbd.service.spring;

import java.util.List;

import enhance.dymos.makpi.maeqbd.dao.MaEqBdChartDAO;
import enhance.dymos.makpi.maeqbd.dto.MaEqBdChartDTO;
import enhance.dymos.makpi.maeqbd.service.MaEqBdChartService;

/**
 * 설비별 BD 현황 지표 serviceimpl
 * @author kim21017
 * @version $Id: MaEqBdChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqBdChartServiceTarget"
 * @spring.txbn id="maEqBdChartService"
 * @spring.property name="maEqBdChartDAO" ref="maEqBdChartDAO"
 */
public class MaEqBdChartServiceImpl implements MaEqBdChartService
{
    private MaEqBdChartDAO maEqBdChartDAO = null;

    public MaEqBdChartDAO getMaEqBdChartDAO() {
		return maEqBdChartDAO;
	}

	public void setMaEqBdChartDAO(MaEqBdChartDAO maEqBdChartDAO) {
		this.maEqBdChartDAO = maEqBdChartDAO;
	}

	public List findList(MaEqBdChartDTO maEqBdChartDTO)
    {      
        return maEqBdChartDAO.findList(maEqBdChartDTO);
    }
}