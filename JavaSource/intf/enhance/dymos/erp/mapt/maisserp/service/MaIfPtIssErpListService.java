package intf.enhance.dymos.erp.mapt.maisserp.service;

import java.util.List;

import intf.enhance.dymos.erp.mapt.maisserp.dto.MaIfPtIssErpCommonDTO;

/**
 * 자재출고처리내역 Interface - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtIssErpListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param maIfPtIssErpCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaIfPtIssErpCommonDTO maIfPtIssErpCommonDTO);    
}
