package enhance.dymos.makpi.mayearmttr.service;

import java.util.List;

import enhance.dymos.makpi.mayearmttr.dto.MaYearMttrChartDTO;

/**
 * 연간Mttr,Mtbf지표 service
 * @author  kim21017
 * @version $Id: MaYearMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaYearMttrChartService
{     
    /**
     * line grid find
     * @author  kim21017
     * @version $Id: MaYearMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maYearMttrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findLineList(MaYearMttrChartDTO maYearMttrChartDTO);    
    /**
     * mttr grid find
     * @author  kim21017
     * @version $Id: MaYearMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maYearMttrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findMttrList(MaYearMttrChartDTO maYearMttrChartDTO);    
    /**
     * mtbf grid find
     * @author  kim21017
     * @version $Id: MaYearMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maYearMttrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findMtbfList(MaYearMttrChartDTO maYearMttrChartDTO);    
    /**
     * mttr chart find
     * @author  kim21017
     * @version $Id: MaYearMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maYearMttrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findMttrChart(MaYearMttrChartDTO maYearMttrChartDTO);
    /**
     * mtbf chart find
     * @author  kim21017
     * @version $Id: MaYearMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maYearMttrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findMtbfChart(MaYearMttrChartDTO maYearMttrChartDTO);
    
}
