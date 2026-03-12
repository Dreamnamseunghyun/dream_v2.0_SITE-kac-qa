package enhance.dymos.makpi.mayearmttr.service.spring;

import java.util.List;

import enhance.dymos.makpi.mayearmttr.dao.MaYearMttrChartDAO;
import enhance.dymos.makpi.mayearmttr.dto.MaYearMttrChartDTO;
import enhance.dymos.makpi.mayearmttr.service.MaYearMttrChartService;

/**
 * 연간Mttr,Mtbf지표 serviceimpl
 * @author kim21017
 * @version $Id: MaYearMttrChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maYearMttrChartServiceTarget"
 * @spring.txbn id="maYearMttrChartService"
 * @spring.property name="maYearMttrChartDAO" ref="maYearMttrChartDAO"
 */
public class MaYearMttrChartServiceImpl implements MaYearMttrChartService
{
    private MaYearMttrChartDAO maYearMttrChartDAO = null;

    public MaYearMttrChartDAO getMaYearMttrChartDAO() {
		return maYearMttrChartDAO;
	}

	public void setMaYearMttrChartDAO(MaYearMttrChartDAO maYearMttrChartDAO) {
		this.maYearMttrChartDAO = maYearMttrChartDAO;
	}

	public List findLineList(MaYearMttrChartDTO maYearMttrChartDTO)
    {      
        return maYearMttrChartDAO.findLineList(maYearMttrChartDTO);
    }
	public List findMttrList(MaYearMttrChartDTO maYearMttrChartDTO)
    {      
        return maYearMttrChartDAO.findMttrList(maYearMttrChartDTO);
    }
	public List findMtbfList(MaYearMttrChartDTO maYearMttrChartDTO)
    {      
        return maYearMttrChartDAO.findMtbfList(maYearMttrChartDTO);
    }
	public List findMttrChart(MaYearMttrChartDTO maYearMttrChartDTO)
    {      
        return maYearMttrChartDAO.findMttrChart(maYearMttrChartDTO);
    }
	public List findMtbfChart(MaYearMttrChartDTO maYearMttrChartDTO)
    {      
        return maYearMttrChartDAO.findMtbfChart(maYearMttrChartDTO);
    }
}