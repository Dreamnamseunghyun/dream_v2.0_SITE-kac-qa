package intf.enhance.dymos.erp.mapt.maiss.service;

import java.util.List;

import intf.enhance.dymos.erp.mapt.maiss.dto.MaIfPtIssCommonDTO;


/**
 * 목록 service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface MaIfPtIssListService
{     
    /**
     *  grid find
     * @author  
     * @version $Id:  $
     * @param maIfPtIssCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findEmpList(MaIfPtIssCommonDTO maIfPtIssCommonDTO);      

}
