package intf.enhance.dymos.erp.mapt.marec.service;

import java.util.List;

import intf.enhance.dymos.erp.mapt.marec.dto.MaIfPtRecCommonDTO;

/**
 * Interface - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtRecListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param maIfPtRecCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaIfPtRecCommonDTO maIfPtRecCommonDTO);    
}
