package intf.enhance.dymos.erp.mapt.mamstr.dao;

import java.util.List;

import intf.enhance.dymos.erp.mapt.mamstr.dto.MaIfPtMstrCommonDTO;

/**
 * 자재마스터 Interface - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtMstrListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtMstrCommonDTO
     * @return List
     */
    public List findList(MaIfPtMstrCommonDTO maIfPtMstrCommonDTO);
}