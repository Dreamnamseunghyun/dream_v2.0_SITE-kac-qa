package intf.enhance.dymos.erp.mapt.maiss.dao;

import java.util.List;

import intf.enhance.dymos.erp.mapt.maiss.dto.MaIfPtIssCommonDTO;

/**
 * 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtIssListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maIfPtIssCommonDTO
     * @return List
     */
    public List findEmpList(MaIfPtIssCommonDTO maIfPtIssCommonDTO);
}