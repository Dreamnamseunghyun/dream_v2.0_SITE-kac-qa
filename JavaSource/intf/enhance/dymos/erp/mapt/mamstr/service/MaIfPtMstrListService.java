package intf.enhance.dymos.erp.mapt.mamstr.service;

import java.util.List;

import intf.enhance.dymos.erp.mapt.mamstr.dto.MaIfPtMstrCommonDTO;

/**
 * 자재마스터 Interface - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaIfPtMstrListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param maIfPtMstrCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaIfPtMstrCommonDTO maIfPtMstrCommonDTO);    
}
