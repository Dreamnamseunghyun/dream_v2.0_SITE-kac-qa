package enhance.dymos.makpi.mabmmonthline.service;

import java.util.List;

import enhance.dymos.makpi.mabmmonthline.dto.MaBmMonthLineChartDTO;

/**
 * 월간BD service
 * @author  kim21017
 * @version $Id: MaBmMonthLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmMonthLineChartService
{     
    /**
     *  월간BD grid find
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmMonthLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmList(MaBmMonthLineChartDTO maBmMonthLineChartDTO);
    /**
     *  월간BD chart find
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmMonthLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO);    
    /**
     *  월간BD chart find
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmMonthLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findDailyChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO);    
    /**
     *  월간BD chart find
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmMonthLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findYearChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO);   
    
    /**
     *  월간BD grid find
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmMonthLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findDetailList(MaBmMonthLineChartDTO maBmMonthLineChartDTO);
    /**
     *  월간BD grid find
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmMonthLineChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findDailyList(MaBmMonthLineChartDTO maBmMonthLineChartDTO);
}
