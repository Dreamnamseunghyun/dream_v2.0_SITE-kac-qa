package enhance.dymos.makpi.matr.service;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.matr.dto.MaTrChartDTO;

/**
 * 교육지표 service
 * @author  kim21017
 * @version $Id: MaTrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaTrChartService
{     
    /**
     *   grid find
     * @author  kim21017
     * @version $Id: MaTrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maTrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaTrChartDTO maTrChartDTO);    
    
    /**
     *  detail grid find
     * @author  kim21017
     * @version $Id: MaTrChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maTrChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findDetailList(MaTrChartDTO maTrChartDTO,User user);    
}
