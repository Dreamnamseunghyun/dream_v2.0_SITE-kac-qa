package enhance.dymos.makpi.mabmmonth.service;

import java.util.List;

import enhance.dymos.makpi.mabmmonth.dto.MaBmMonthChartDTO;

/**
 * 월간BD service
 * @author  kim21017
 * @version $Id: MaBmMonthChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmMonthChartService
{     
    /**
     *  월간BD grid find
     * @author  kim21017
     * @version $Id: MaBmMonthChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmMonthChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmList(MaBmMonthChartDTO maBmMonthChartDTO);
    /**
     *  월간BD chart find
     * @author  kim21017
     * @version $Id: MaBmMonthChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmMonthChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmChart(MaBmMonthChartDTO maBmMonthChartDTO);    
    /**
     *  월간BD chart find
     * @author  kim21017
     * @version $Id: MaBmMonthChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmMonthChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findYearChart(MaBmMonthChartDTO maBmMonthChartDTO);   
}
