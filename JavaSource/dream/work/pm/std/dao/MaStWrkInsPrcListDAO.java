package dream.work.pm.std.dao;

import java.util.List;

import common.bean.User;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;

/**
 * 표준항목 리스트 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaStWrkInsPrcListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maStdPointCommonDTO
     * @param maStWrkInsPrcListDTO
     * @param loginUser
     * @return List
     */
    public List findStdPointList(MaStdPointListDTO maStdPointListDTO, MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User loginUser);
    
    /**
     * 표준항목 삭제
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param id
     * @param loginUser
     * @return
     */
    public int deleteList(String id, User loginUser);
    
    public String findTotalCount(MaStdPointListDTO maStdPointListDTO, MaStWrkInsPrcListDTO maStWrkInsPrcListDTO, User loginUser);
}