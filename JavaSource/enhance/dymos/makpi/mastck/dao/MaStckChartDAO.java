package enhance.dymos.makpi.mastck.dao;

import java.util.List;

import enhance.dymos.makpi.mastck.dto.MaStckChartDTO;

/**
 * 재고지표 DAO
 * @author  kim21017
 * @version $Id: MaStckChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaStckChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaStckChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maStckChartDTO
     * @return List
     */
    public List findList(MaStckChartDTO maStckChartDTO);
    
    /**
     * chart find
     * @author  kim21017
     * @version $Id: MaStckChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maStckChartDTO
     * @return List
     */
    public List findChart(MaStckChartDTO maStckChartDTO);
    
}