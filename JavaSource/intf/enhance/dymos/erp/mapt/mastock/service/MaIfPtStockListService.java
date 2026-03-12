package intf.enhance.dymos.erp.mapt.mastock.service;

import java.util.List;

import intf.enhance.dymos.erp.mapt.mastock.dto.MaIfPtStockCommonDTO;

/**
 * 재고 Interface - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtStockListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param maIfPtStockCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaIfPtStockCommonDTO maIfPtStockCommonDTO);    
}
