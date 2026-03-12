package enhance.dymos.makpi.mabmdaily.service;

import java.util.List;

import enhance.dymos.makpi.mabmdaily.dto.MaBmDailyChartDTO;

/**
 * 일별 BD 지표 service
 * @author  kim21017
 * @version $Id: MaBmDailyChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmDailyChartService
{     
    /**
     * type grid find
     * @author  kim21017
     * @version $Id: MaBmDailyChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmDailyChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findTypeList(MaBmDailyChartDTO maBmDailyChartDTO);    
}
