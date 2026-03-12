package enhance.dymos.makpi.mamonitoring.service;

import java.io.IOException;
import java.util.List;

import dream.work.cal.womonth.dto.MaWoMonthWoCommonDTO;
import enhance.dymos.makpi.mamonitoring.dto.MaMonitoringCommonDTO;

/**
 * 체코 레포트 service
 * @author  kim21017
 * @version $Id: MaMonitoringService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaMonitoringService
{     

	/**
     *  월간BD grid find
     * @author  kim21017
     * @version $Id: MaBmMonthChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmList(MaMonitoringCommonDTO maMonitoringCommonDTO);
    /**
     *  월간BD chart find
     * @author  kim21017
     * @version $Id: MaBmMonthChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmChart(MaMonitoringCommonDTO maMonitoringCommonDTO);    
    /**
     *  월간BD chart find
     * @author  kim21017
     * @version $Id: MaBmMonthChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findYearChart(MaMonitoringCommonDTO maMonitoringCommonDTO);  
    /**
     *  월간BD chart find
     * @author  kim21017
     * @version $Id: MaBmMonthChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findDetailList(MaMonitoringCommonDTO maMonitoringCommonDTO); 
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaMonitoringCommonDTO maMonitoringCommonDTO);    
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList3(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception;  
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmwList(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception;  
    /**
     * mttr chart find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findMttrChart(MaMonitoringCommonDTO maMonitoringCommonDTO);
    /**
     * mtbf chart find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findMtbfChart(MaMonitoringCommonDTO maMonitoringCommonDTO);
    /**
     * mtbf chart find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findDinspChart(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception;
    
    /**
     * mtbf chart find
     * @author  kim21017
     * @version $Id: MaMonMttrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonitoringCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmwChart(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception;
    
    /**
     *  find schedule
     * @author  kim21017
     * @version $Id: MaWoMonthWoListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maWoMonthWoCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public String[][] findSchedule(MaMonitoringCommonDTO maMonitoringCommonDTO) throws IOException;
}
