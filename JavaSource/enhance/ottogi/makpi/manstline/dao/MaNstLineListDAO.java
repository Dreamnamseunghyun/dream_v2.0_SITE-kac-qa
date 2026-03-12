package enhance.ottogi.makpi.manstline.dao;


import java.util.List;

import enhance.ottogi.makpi.manstline.dto.MaNstLineListDTO;

/**
 * 무정지현황 DAO
 * @author  kim21017
 * @version $Id: MaNstLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaNstLineListDAO
{
    /**
     * wo grid find
     * @author  kim21017
     * @version $Id: MaNstLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @return List
     */
    public List findGoalList(MaNstLineListDTO maNstLineListDTO);
    
    /**
     * pm grid find
     * @author  kim21017
     * @version $Id: MaNstLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @return List
     */
    public List findSumList(MaNstLineListDTO maNstLineListDTO);
    /**
     * pt grid find
     * @author  kim21017
     * @version $Id: MaNstLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstLineListDTO
     * @return List
     */
    public List findDayList(MaNstLineListDTO maNstLineListDTO);
}