package dream.pers.appreq.service;

import common.bean.User;

import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcDetailDTO;

/**
 * 결제요청내역 상세 service
 * 
 * @author kim21017
 * @version $Id: AppReqPrcDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface AppReqPrcDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: AppReqPrcDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param appReqPrcCommonDTO
     * @return
     * @throws Exception
     */
    public AppReqPrcDetailDTO findDetail(AppReqPrcCommonDTO appReqPrcCommonDTO, User user) throws Exception;
}
