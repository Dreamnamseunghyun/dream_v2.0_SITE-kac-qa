package enhance.dymos.makpi.mabmyear.service;

import java.util.List;

import enhance.dymos.makpi.mabmyear.dto.MaBmYearChartDTO;

/**
 * 예방점검경향분석 service
 * @author  kim21017
 * @version $Id: MaBmYearChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmYearChartService
{     
    /**
     *  BD Time grid find
     * @author  kim21017
     * @version $Id: MaBmYearChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmYearChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmList(MaBmYearChartDTO maBmYearChartDTO);
    
    /**
     *  BD Rate grid find
     * @author  kim21017
     * @version $Id: MaBmYearChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmYearChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findRateList(MaBmYearChartDTO maBmYearChartDTO);
    /**
     *  예방점검경향분석 chart find
     * @author  kim21017
     * @version $Id: MaBmYearChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maBmYearChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmChart(MaBmYearChartDTO maBmYearChartDTO);    
}
