package enhance.dymos.makpi.mamonlocdn.dao;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.mamonlocdn.dto.MaMonLocDnChartDTO;

/**
 * 월간보전지표 DAO
 * @author  kim21017
 * @version $Id: MaMonLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaMonLocDnChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonLocDnChartDTO
     * @return List
     */
    public List findList(MaMonLocDnChartDTO maMonLocDnChartDTO, User user);

}