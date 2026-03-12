package intf.enhance.dymos.mes.mamesstop.dao;

import java.util.List;

import intf.enhance.dymos.mes.mamesstop.dto.MaIfMesStopCommonDTO;

/**
 * MES정지시간 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfMesStopListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfMesStopCommonDTO
     * @return List
     */
    public List findList(MaIfMesStopCommonDTO maIfMesStopCommonDTO);
}