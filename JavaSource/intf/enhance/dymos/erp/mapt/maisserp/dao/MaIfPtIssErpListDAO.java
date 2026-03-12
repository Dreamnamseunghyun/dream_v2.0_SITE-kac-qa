package intf.enhance.dymos.erp.mapt.maisserp.dao;

import java.util.List;

import intf.enhance.dymos.erp.mapt.maisserp.dto.MaIfPtIssErpCommonDTO;

/**
 * 자재출고처리내역 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtIssErpListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtIssErpCommonDTO
     * @return List
     */
    public List findList(MaIfPtIssErpCommonDTO maIfPtIssErpCommonDTO);
}