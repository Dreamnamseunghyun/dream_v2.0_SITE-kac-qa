package dream.work.pm.std.service;

import common.bean.User;
import dream.work.pm.std.dto.MaStWrkInsPrcDetailDTO;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;

/**
 * 표준항목 리스트 - 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface MaStWrkInsPrcDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maStdPointCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public MaStWrkInsPrcDetailDTO findDetail(MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User loginUser)throws Exception;
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maStWrkInsPrcDetailDTO
     * @param maStdPointCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maStWrkInsPrcDetailDTO
     * @param maStdPointCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int updateDetail(MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO, User loginUser) throws Exception;
}
