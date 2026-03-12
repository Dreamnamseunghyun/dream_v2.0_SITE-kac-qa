package intf.enhance.dymos.erp.mapt.mastock.dao;

import java.util.List;

import intf.enhance.dymos.erp.mapt.mastock.dto.MaIfPtStockCommonDTO;

/**
 * 재고 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtStockListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtStockCommonDTO
     * @return List
     */
    public List findList(MaIfPtStockCommonDTO maIfPtStockCommonDTO);
}