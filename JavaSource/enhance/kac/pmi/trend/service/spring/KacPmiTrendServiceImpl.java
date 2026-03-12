package enhance.kac.pmi.trend.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.pmi.trend.dao.KacPmiTrendDAO;
import enhance.kac.pmi.trend.dto.KacPmiTrendDTO;
import enhance.kac.pmi.trend.service.KacPmiTrendService;


/**
 * 최근3개년점검결과추이 - serviceimpl
 * @author nhkim8548
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacPmiTrendServiceTarget"
 * @spring.txbn id="kacPmiTrendService"
 * @spring.property name="kacPmiTrendDAO" ref="kacPmiTrendDAO"
 */
public class KacPmiTrendServiceImpl implements KacPmiTrendService
{
    private KacPmiTrendDAO kacPmiTrendDAO = null;

    public KacPmiTrendDAO getKacPmiTrendDAO() {
		return kacPmiTrendDAO;
	}

	public void setKacPmiTrendDAO(KacPmiTrendDAO kacPmiTrendDAO) {
		this.kacPmiTrendDAO = kacPmiTrendDAO;
	}
	
	public List findPmiTrendChart(KacPmiTrendDTO kacPmiTrendDTO, User user)
    {      
	    return kacPmiTrendDAO.findPmiTrendChart(kacPmiTrendDTO, user);
    }
	
	public List findLineXAxis(KacPmiTrendDTO kacPmiTrendDTO, User user)
    {      
        return kacPmiTrendDAO.findLineXAxis(kacPmiTrendDTO, user);
    }
}