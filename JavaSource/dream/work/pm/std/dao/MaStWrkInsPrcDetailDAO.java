package dream.work.pm.std.dao;

import common.bean.User;
import dream.work.pm.std.dto.MaStWrkInsPrcDetailDTO;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;

/**
 * 표준항목 리스트 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 */
public interface MaStWrkInsPrcDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param maStdPointCommonDTO
     * @param loginUser
     * @return
     */
    public MaStWrkInsPrcDetailDTO findDetail( MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User loginUser);

    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStWrkInsPrcDetailDTO
     * @return
     */
    public int insertDetail(MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO, User loginUser);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStWrkInsPrcDetailDTO
     * @return
     */
    public int updateDetail(MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO, User loginUser);
}