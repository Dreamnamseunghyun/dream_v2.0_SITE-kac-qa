package dream.org.wrkgrp.service;

import common.bean.User;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;
import dream.org.wrkgrp.dto.OrgWrkgrpDetailDTO;

/**
 * 작업그룹 - 상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface OrgWrkgrpDetailService
{    
    /**
     * detail find
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param wkCtrNo
     * @return
     * @throws Exception
     */
    public OrgWrkgrpDetailDTO findDetail(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user)throws Exception;
    
    /**
     * detail insert
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param orgWrkgrpDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(OrgWrkgrpDetailDTO orgWrkgrpDetailDTO) throws Exception;
    
    /**
     * detail update
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param orgWrkgrpDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(OrgWrkgrpDetailDTO orgWrkgrpDetailDTO) throws Exception;
}
