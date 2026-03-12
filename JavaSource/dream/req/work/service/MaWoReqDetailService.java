package dream.req.work.service;

import common.bean.User;
import dream.req.work.dto.MaWoReqCommonDTO;
import dream.req.work.dto.MaWoReqDetailDTO;

/**
 * 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface MaWoReqDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecListId
     * @return
     * @throws Exception
     */
    public MaWoReqDetailDTO findDetail(MaWoReqCommonDTO maWoReqCommonDTO, User loginUser)throws Exception;
   
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaWoReqDetailDTO maWoReqDetailDTO, User user) throws Exception;
    public int insertDetail(MaWoReqDetailDTO maWoReqDetailDTO, User user) throws Exception;


    public int updateStatus(MaWoReqDetailDTO maWoReqDetailDTO, User user) throws Exception;
    
    
}
