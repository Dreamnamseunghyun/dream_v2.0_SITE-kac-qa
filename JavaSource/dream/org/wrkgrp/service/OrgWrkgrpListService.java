package dream.org.wrkgrp.service;

import java.util.List;

import common.bean.User;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;

/**
 * 작업그룹 - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface OrgWrkgrpListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param orgWrkgrpCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findWkCtrList(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO,User user);    
   
    /**
     * delete List
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param deleteRows
     * @return
     * @throws Exception
     */
    public int deleteList(String compNo, String[] deleteRows) throws Exception;
    
    public String findTotalCount(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO,User user);
}
