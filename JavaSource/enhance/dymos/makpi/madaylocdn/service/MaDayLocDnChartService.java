package enhance.dymos.makpi.madaylocdn.service;

import java.util.List;

import enhance.dymos.makpi.madaylocdn.dto.MaDayLocDnChartDTO;

/**
 * 일일보전지표 service
 * @author  kim21017
 * @version $Id: MaDayLocDnChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaDayLocDnChartService
{     
    /**
     *  ln grid find
     * @author  kim21017
     * @version $Id: MaDayLocDnChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maDayLocDnChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findLnList(MaDayLocDnChartDTO maDayLocDnChartDTO);    
    
    /**
     *  eq grid find
     * @author  kim21017
     * @version $Id: MaDayLocDnChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maDayLocDnChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findEqList(MaDayLocDnChartDTO maDayLocDnChartDTO);    
}
