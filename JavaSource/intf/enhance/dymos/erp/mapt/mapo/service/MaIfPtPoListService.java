package intf.enhance.dymos.erp.mapt.mapo.service;

import java.util.List;

import intf.enhance.dymos.erp.mapt.mapo.dto.MaIfPtPoCommonDTO;

/**
 * 구매청구 Interface - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtPoListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param maIfPtPoCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaIfPtPoCommonDTO maIfPtPoCommonDTO);    
}
