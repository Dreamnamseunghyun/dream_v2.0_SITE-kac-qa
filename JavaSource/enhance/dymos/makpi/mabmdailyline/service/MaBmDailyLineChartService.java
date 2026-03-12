package enhance.dymos.makpi.mabmdailyline.service;

import java.util.List;

import enhance.dymos.makpi.mabmdailyline.dto.MaBmDailyLineChartDTO;

/**
 * 일별BD지표(라인별) service
 * @author  kim21017
 * @version $Id: MaBmDailyLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmDailyLineChartService
{     
    /**
     * line grid find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmDailyLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findLineList(MaBmDailyLineChartDTO maBmDailyLineChartDTO);    
    /**
     * type grid find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmDailyLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findTypeList(MaBmDailyLineChartDTO maBmDailyLineChartDTO);    
    /**
     * top3 grid find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmDailyLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findTopList(MaBmDailyLineChartDTO maBmDailyLineChartDTO);    
    /**
     * top3 chart find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmDailyLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findTopChart(MaBmDailyLineChartDTO maBmDailyLineChartDTO);
}
