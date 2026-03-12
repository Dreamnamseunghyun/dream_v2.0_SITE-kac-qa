package intf.enhance.dymos.erp.mapt.marec.dao;

import java.util.List;

import intf.enhance.dymos.erp.mapt.marec.dto.MaIfPtRecCommonDTO;

/**
 * 구매청구 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtRecListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtRecCommonDTO
     * @return List
     */
    public List findList(MaIfPtRecCommonDTO maIfPtRecCommonDTO);
}