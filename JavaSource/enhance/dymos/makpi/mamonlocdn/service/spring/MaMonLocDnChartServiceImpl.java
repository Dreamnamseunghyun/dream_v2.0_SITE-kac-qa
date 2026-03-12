package enhance.dymos.makpi.mamonlocdn.service.spring;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.mamonlocdn.dao.MaMonLocDnChartDAO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;
import enhance.dymos.makpi.mamonlocdn.service.MaMonLocDnChartService;

/**
 * 월간보전지표 serviceimpl
 * @author kim21017
 * @version $Id: MaMonLocDnChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maMonLocDnChartServiceTarget"
 * @spring.txbn id="maMonLocDnChartService"
 * @spring.property name="maMonLocDnChartDAO" ref="maMonLocDnChartDAO"
 */
public class MaMonLocDnChartServiceImpl implements MaMonLocDnChartService
{
    private MaMonLocDnChartDAO maMonLocDnChartDAO = null;

    public MaMonLocDnChartDAO getMaMonLocDnChartDAO() {
		return maMonLocDnChartDAO;
	}

	public void setMaMonLocDnChartDAO(MaMonLocDnChartDAO maMonLocDnChartDAO) {
		this.maMonLocDnChartDAO = maMonLocDnChartDAO;
	}

	public List findList(MaMonLocDnChartDTO maMonLocDnChartDTO, User user)
    {      
        return maMonLocDnChartDAO.findList(maMonLocDnChartDTO,user);
    }
}