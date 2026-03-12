package intf.enhance.dymos.mes.mamesstop.service;

import java.util.List;

import intf.enhance.dymos.mes.mamesstop.dto.MaIfMesStopCommonDTO;

/**
 * MES정지시간 Interface - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfMesStopListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param maIfMesStopCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaIfMesStopCommonDTO maIfMesStopCommonDTO);    
}
