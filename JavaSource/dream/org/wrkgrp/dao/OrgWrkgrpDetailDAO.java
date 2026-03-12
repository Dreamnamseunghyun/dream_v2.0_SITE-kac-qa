package dream.org.wrkgrp.dao;

import common.bean.User;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;
import dream.org.wrkgrp.dto.OrgWrkgrpDetailDTO;

/**
 * 작업그룹 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface OrgWrkgrpDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param wrkgroupId
     * @return
     */
    public OrgWrkgrpDetailDTO findDetail(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user);
    
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param orgWrkgrpDetailDTO
     * @return
     */
    public int insertDetail(OrgWrkgrpDetailDTO orgWrkgrpDetailDTO);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param orgWrkgrpDetailDTO
     * @return
     */
    public int updateDetail(OrgWrkgrpDetailDTO orgWrkgrpDetailDTO);
}