package dream.work.pm.std.dao;

import common.bean.User;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdPointHdrDetailDTO;

/**
 * 표준항목 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 */
public interface MaStdPointHdrDetailDAO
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
    public MaStdPointHdrDetailDTO findDetail(MaStdPointCommonDTO maStdPointCommonDTO, User loginUser);

    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointHdrDetailDTO
     * @return
     */
    public int insertDetail(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO, User loginUser);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointHdrDetailDTO
     * @return
     */
    public int updateDetail(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO, User loginUser);

    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointHdrDetailDTO
     * @return
     */
    public int confirmDetail(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO);
    
    public String findStWrkId(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO,User loginUser);
    
    public String findStWrkIdCount(MaStdPointHdrDetailDTO maStdPointHdrDetailDTO,User loginUser);
}