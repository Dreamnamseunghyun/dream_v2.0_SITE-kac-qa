package enhance.dymos.makpi.mamonlocdn.service;

import common.bean.User;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnDetailDTO;

/**
 * 월간보전지표 - 상세 service
 * 
 * @author kim21017
 * @version $Id: MaMonLocDnDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface MaMonLocDnDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaMonLocDnDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnChartDTO
     * @param user
     * @return
     * @throws Exception
     */
    public MaMonLocDnDetailDTO findDetail(MaMonLocDnChartDTO maMonLocDnChartDTO, User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaMonLocDnDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateDetail(MaMonLocDnDetailDTO maMonLocDnDetailDTO, User user) throws Exception;
}
