package enhance.kac.rcm.pmtask.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;

/**
 * RCM 예방업무적용 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface RcmPmtaskPointListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param rcmPmtaskPointCommonDTO
     * @param rcmPmtaskPointListDTO
     * @param loginUser
     * @return List
     */
    public List findRcmPmtaskPointList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskPointListDTO rcmPmtaskPointListDTO, User loginUser);
    
    /**
     * 표준항목 삭제
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param id
     * @param loginUser
     * @return int
     */
    public int deleteList(String id, User loginUser);
    
    /**
     * input
     * @author  kim21017
     * @version $Id: RcmPmtaskPointListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskPointListDTO
     * @param multiKey
     * @return int
     */
    public int inputList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskPointListDTO rcmPmtaskPointListDTO, String multiKey);
}