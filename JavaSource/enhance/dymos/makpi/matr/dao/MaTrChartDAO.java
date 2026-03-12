package enhance.dymos.makpi.matr.dao;

import java.util.List;

import common.bean.User;
import enhance.dymos.makpi.matr.dto.MaTrChartDTO;

/**
 * 교육지표 DAO
 * @author  kim21017
 * @version $Id: MaTrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaTrChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaTrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maTrChartDTO
     * @return List
     */
    public List findList(MaTrChartDTO maTrChartDTO);
    
    /**
     * detail grid find
     * @author  kim21017
     * @version $Id: MaTrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maTrChartDTO
     * @return List
     */
    public List findDetailList(MaTrChartDTO maTrChartDTO, User user);
    
}