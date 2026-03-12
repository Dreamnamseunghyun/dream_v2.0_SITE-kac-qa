package dream.mgr.dtchange.dao;

import java.util.List;

import common.bean.User;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeHistListDTO;

/**
 * MgrDtChangeHist Page - List DAO
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 *
 */
public interface MgrDtChangeHistListDAO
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
     * DELETE LIST
     * @param mgrDtChangeHistListDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String findTotalCount(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, MgrDtChangeHistListDTO mgrDtChangeHistListDTO, User user) throws Exception;
}
