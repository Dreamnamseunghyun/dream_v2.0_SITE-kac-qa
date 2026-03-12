package intf.enhance.dymos.erp.mapt.mapo.dao;

import java.util.List;

import intf.enhance.dymos.erp.mapt.mapo.dto.MaIfPtPoCommonDTO;

/**
 * 구매청구 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtPoListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtPoCommonDTO
     * @return List
     */
    public List findList(MaIfPtPoCommonDTO maIfPtPoCommonDTO);
}