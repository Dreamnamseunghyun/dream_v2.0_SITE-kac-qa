package enhance.dymos.magkpi.mamt.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.dymos.magkpi.mamt.dto.MaGlMonthlyMtChartDTO;

/**
 * 글로벌 월간보전지표 service
 * @author  kim21017
 * @version $Id: MaGlMonthlyMtChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaGlMonthlyMtChartService
{     
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaGlMonthlyMtChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maGlMonthlyMtChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws IOException 
     * @throws Exception
     */
    public List findList(MaGlMonthlyMtChartDTO maGlMonthlyMtChartDTO,User user) throws IOException;    
}
