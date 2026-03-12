package intf.enhance.dymos.mes.mamesrun.service;

import java.util.List;

import intf.enhance.dymos.mes.mamesrun.dto.MaIfMesRunCommonDTO;

/**
 * MES가동시간 Interface - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfMesRunListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param maIfMesRunCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaIfMesRunCommonDTO maIfMesRunCommonDTO);    
}
