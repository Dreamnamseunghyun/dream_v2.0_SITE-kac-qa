package dream.org.wrkgrp.dao;

import java.util.List;

import common.bean.User;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;

/**
 * 작업그룹 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface OrgWrkgrpListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param orgWrkgrpCommonDTO
     * @return List
     */
    public List findWkCtrList(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user);
    
    /**
     * 삭제
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param wrkgroupId
     * @return
     */
    public int deleteWkCtr(String compNo, String wrkgroupId);
    
    public String findTotalCount(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user);
}