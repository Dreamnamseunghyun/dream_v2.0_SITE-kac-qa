package enhance.dymos.magkpi.mamt.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.dymos.magkpi.mamt.dao.MaGlMonthlyMtChartDAO;
import enhance.dymos.magkpi.mamt.dto.MaGlMonthlyMtChartDTO;
import enhance.dymos.magkpi.mamt.service.MaGlMonthlyMtChartService;

/**
 * 글로벌 월간보전지표 serviceimpl
 * @author kim21017
 * @version $Id: MaGlMonthlyMtChartServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maGlMonthlyMtChartServiceTarget"
 * @spring.txbn id="maGlMonthlyMtChartService"
 * @spring.property name="maGlMonthlyMtChartDAO" ref="maGlMonthlyMtChartDAO"
 */
public class MaGlMonthlyMtChartServiceImpl implements MaGlMonthlyMtChartService
{
    private MaGlMonthlyMtChartDAO maGlMonthlyMtChartDAO = null;

    public MaGlMonthlyMtChartDAO getMaGlMonthlyMtChartDAO() {
		return maGlMonthlyMtChartDAO;
	}

	public void setMaGlMonthlyMtChartDAO(MaGlMonthlyMtChartDAO maGlMonthlyMtChartDAO) {
		this.maGlMonthlyMtChartDAO = maGlMonthlyMtChartDAO;
	}

	public List findList(MaGlMonthlyMtChartDTO maGlMonthlyMtChartDTO, User user) throws IOException
    {      
        return maGlMonthlyMtChartDAO.findList(maGlMonthlyMtChartDTO,user);
    }
}