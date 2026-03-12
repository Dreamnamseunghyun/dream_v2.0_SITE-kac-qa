package enhance.dymos.makpi.mamonitoring.dao;

import java.util.List;

import enhance.dymos.makpi.mamonitoring.dto.MaMonitoringCommonDTO;


/**
 * 체코 레포트 DAO
 * @author  kim21017
 * @version $Id: MaMonitoringDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaMonitoringDAO
{
	/**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findPmList(MaMonitoringCommonDTO maMonitoringCommonDTO);
    
    /**
     * 월간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findPmChart(MaMonitoringCommonDTO maMonitoringCommonDTO);

    
    /**
     * 연간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findYearChart(MaMonitoringCommonDTO maMonitoringCommonDTO);
    
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findDetailList(MaMonitoringCommonDTO maMonitoringCommonDTO);
    
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findList(MaMonitoringCommonDTO maMonitoringCommonDTO);
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     * @throws Exception 
     */
    public List findList3(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception;
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     * @throws Exception 
     */
    public List findPmwList(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception;
    /**
     * mttr  find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findMttrChart(MaMonitoringCommonDTO maMonitoringCommonDTO);
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     */
    public List findMtbfChart(MaMonitoringCommonDTO maMonitoringCommonDTO);
    
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     * @throws Exception 
     */
    public List findDinspChart(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception;
    
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonitoringCommonDTO
     * @return List
     * @throws Exception 
     */
    public List findPmwChart(MaMonitoringCommonDTO maMonitoringCommonDTO) throws Exception;
    
    
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthWoCommonDTO
     * @return List
     */
    public String[][] findSchedule(MaMonitoringCommonDTO maMonitoringCommonDTO);

}