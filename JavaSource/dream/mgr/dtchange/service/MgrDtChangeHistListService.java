package dream.mgr.dtchange.service;

import java.util.List;

import common.bean.User;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeHistListDTO;

/**
 * Audit Trail Hist Page - List Service
 * @author youngjoo38
 * @version $Id: MgrDtChangeHistListService.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 */
public interface MgrDtChangeHistListService
{
    /**
     * FIND LIST
     * @param mgrDtChangeHistListDTO
     * @param user
     * @return
     * @throws Exception
     */
    public List findList(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, MgrDtChangeHistListDTO mgrDtChangeHistListDTO, User user) throws Exception;
    
    /**
     * find Total Count
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param mgrDtChangeHistListDTO
     * @return
     */
    public String findTotalCount(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, MgrDtChangeHistListDTO mgrDtChangeHistListDTO, User user) throws Exception;
}
