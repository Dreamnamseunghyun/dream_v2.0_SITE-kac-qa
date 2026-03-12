package enhance.dymos.makpi.mamonmttr.service;

import java.util.List;

import enhance.dymos.makpi.mamonmttr.dto.MaMonMttrChartDTO;

/**
 * 월간Mttr,Mtbf지표 service
 * @author  kim21017
 * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaMonMttrChartService
{     
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonMttrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaMonMttrChartDTO maMonMttrChartDTO);    
    /**
     * mttr chart find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonMttrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findMttrChart(MaMonMttrChartDTO maMonMttrChartDTO);
    /**
     * mtbf chart find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonMttrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findMtbfChart(MaMonMttrChartDTO maMonMttrChartDTO);
    
}
