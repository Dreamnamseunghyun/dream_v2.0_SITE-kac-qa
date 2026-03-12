package enhance.dymos.magkpi.mamt.dao;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.dymos.magkpi.mamt.dto.MaGlMonthlyMtChartDTO;

/**
 * 글로벌 월간보전지표 DAO
 * @author  kim21017
 * @version $Id: MaGlMonthlyMtChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */ 
public interface MaGlMonthlyMtChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaGlMonthlyMtChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maGlMonthlyMtChartDTO
     * @return List
     * @throws IOException 
     */
    public List findList(MaGlMonthlyMtChartDTO maGlMonthlyMtChartDTO, User user) throws IOException;

}