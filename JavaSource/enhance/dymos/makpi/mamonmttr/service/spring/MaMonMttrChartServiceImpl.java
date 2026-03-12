package enhance.dymos.makpi.mamonmttr.service.spring;

import java.util.List;

import enhance.dymos.makpi.mamonmttr.dao.MaMonMttrChartDAO;
import enhance.dymos.makpi.mamonmttr.dto.MaMonMttrChartDTO;
import enhance.dymos.makpi.mamonmttr.service.MaMonMttrChartService;

/**
 * 월간Mttr,Mtbf지표 serviceimpl
 * @author kim21017
 * @version $Id: MaMonMttrChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maMonMttrChartServiceTarget"
 * @spring.txbn id="maMonMttrChartService"
 * @spring.property name="maMonMttrChartDAO" ref="maMonMttrChartDAO"
 */
public class MaMonMttrChartServiceImpl implements MaMonMttrChartService
{
    private MaMonMttrChartDAO maMonMttrChartDAO = null;

    public MaMonMttrChartDAO getMaMonMttrChartDAO() {
		return maMonMttrChartDAO;
	}

	public void setMaMonMttrChartDAO(MaMonMttrChartDAO maMonMttrChartDAO) {
		this.maMonMttrChartDAO = maMonMttrChartDAO;
	}

	public List findList(MaMonMttrChartDTO maMonMttrChartDTO)
    {      
        return maMonMttrChartDAO.findList(maMonMttrChartDTO);
    }
	public List findMttrChart(MaMonMttrChartDTO maMonMttrChartDTO)
    {      
        return maMonMttrChartDAO.findMttrChart(maMonMttrChartDTO);
    }
	public List findMtbfChart(MaMonMttrChartDTO maMonMttrChartDTO)
    {      
        return maMonMttrChartDAO.findMtbfChart(maMonMttrChartDTO);
    }
}