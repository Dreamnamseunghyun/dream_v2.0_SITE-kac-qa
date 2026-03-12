package enhance.dymos.makpi.mastck.service;

import java.util.List;

import enhance.dymos.makpi.mastck.dto.MaStckChartDTO;

/**
 * 재고지표 service
 * @author  kim21017
 * @version $Id: MaStckChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaStckChartService
{     
    /**
     *   grid find
     * @author  kim21017
     * @version $Id: MaStckChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maStckChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaStckChartDTO maStckChartDTO);    
    
    /**
     *  chart find
     * @author  kim21017
     * @version $Id: MaStckChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maStckChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findChart(MaStckChartDTO maStckChartDTO);
}
