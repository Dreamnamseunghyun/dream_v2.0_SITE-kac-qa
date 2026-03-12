package enhance.dymos.makpi.maeqbd.service;

import java.util.List;

import enhance.dymos.makpi.maeqbd.dto.MaEqBdChartDTO;

/**
 * 설비별 BD 현황 지표 service
 * @author  kim21017
 * @version $Id: MaEqBdChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqBdChartService
{     
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqBdChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maEqBdChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaEqBdChartDTO maEqBdChartDTO);    
    
}
