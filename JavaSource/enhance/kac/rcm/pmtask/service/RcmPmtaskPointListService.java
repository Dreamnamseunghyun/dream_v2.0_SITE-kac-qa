package enhance.kac.rcm.pmtask.service;

import java.util.List;

import common.bean.User;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;

/**
 * RCM 예방업무적용- 목록 service
 * @author kim21017 
 * @version $Id:  $
 * @since   1.0
 */
public interface RcmPmtaskPointListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id:  $
     * @since   1.0
     * 
     * @param rcmPmtaskPointCommonDTO
     * @param rcmPmtaskPointListDTO
     * @param loginUser
     * @return 조회 결과 
     * @throws Exception
     */
    public List findRcmPmtaskPointList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskPointListDTO rcmPmtaskPointListDTO, User loginUser);    
    
    /**
     * delete List
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param deleteRows
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, User loginUser) throws Exception;
    
    /**
     *  input
     * @author  kim21017
     * @version $Id: RcmPmtaskPointListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskPointListDTO
     */
    public int inputList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskPointListDTO rcmPmtaskPointListDTO);
}
