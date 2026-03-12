package enhance.dymos.makpi.maiv.service;

import java.util.List;

import enhance.dymos.makpi.maiv.dto.MaIvChartDTO;

/**
 * 투자지표 service
 * @author  kim21017
 * @version $Id: MaIvChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaIvChartService
{     
    /**
     *   grid find
     * @author  kim21017
     * @version $Id: MaIvChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maIvChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaIvChartDTO maIvChartDTO);    
    
    /**
     *  detail grid find
     * @author  kim21017
     * @version $Id: MaIvChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maIvChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findDetailList(MaIvChartDTO maIvChartDTO);    
    /**
     *  chart find
     * @author  kim21017
     * @version $Id: MaIvChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maIvChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findChart(MaIvChartDTO maIvChartDTO);
}
