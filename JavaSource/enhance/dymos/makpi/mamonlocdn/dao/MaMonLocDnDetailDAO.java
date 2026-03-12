package enhance.dymos.makpi.mamonlocdn.dao;

import common.bean.User;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnDetailDTO;

/**
 * 월간보전지표 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaMonLocDnDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface MaMonLocDnDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaMonLocDnDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnChartDTO
     * @param user
     * @return
     */
    public MaMonLocDnDetailDTO findDetail(MaMonLocDnChartDTO maMonLocDnChartDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaMonLocDnDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnDetailDTO
     * @param user
     * @return
     */
    public int updateDetail(MaMonLocDnDetailDTO maMonLocDnDetailDTO, User user);
}