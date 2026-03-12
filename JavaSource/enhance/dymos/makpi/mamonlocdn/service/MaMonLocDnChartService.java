package enhance.dymos.makpi.mamonlocdn.service;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;

/**
 * 월간보전지표 service
 * @author  kim21017
 * @version $Id: MaMonLocDnChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaMonLocDnChartService
{     
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonLocDnChartService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maMonLocDnChartDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaMonLocDnChartDTO maMonLocDnChartDTO,User user);    
}
