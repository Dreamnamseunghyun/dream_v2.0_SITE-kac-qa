package enhance.dymos.makpi.matr.service.spring;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.matr.dao.MaTrChartDAO;
import enhance.dymos.makpi.matr.dto.MaTrChartDTO;
import enhance.dymos.makpi.matr.service.MaTrChartService;

/**
 * 교육지표 serviceimpl
 * @author kim21017
 * @version $Id: MaTrChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maTrChartServiceTarget"
 * @spring.txbn id="maTrChartService"
 * @spring.property name="maTrChartDAO" ref="maTrChartDAO"
 */
public class MaTrChartServiceImpl implements MaTrChartService
{
    private MaTrChartDAO maTrChartDAO = null;

    public MaTrChartDAO getMaTrChartDAO() {
		return maTrChartDAO;
	}

	public void setMaTrChartDAO(MaTrChartDAO maTrChartDAO) {
		this.maTrChartDAO = maTrChartDAO;
	}

	public List findList(MaTrChartDTO maTrChartDTO)
    {      
        return maTrChartDAO.findList(maTrChartDTO);
    }
	
	public List findDetailList(MaTrChartDTO maTrChartDTO, User user)
    {      
        return maTrChartDAO.findDetailList(maTrChartDTO, user);
    }
}