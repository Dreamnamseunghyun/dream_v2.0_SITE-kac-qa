package dream.pers.appreq.service;

import java.util.List;

import common.bean.User;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;

/**
 * 결제요청내역 목록 service
 * @author  kim21017
 * @version $Id: AppReqPrcListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface AppReqPrcListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: AppReqPrcListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param appReqPrcCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findApprList(AppReqPrcCommonDTO appReqPrcCommonDTO, User user);    
    public String findTotalCount(AppReqPrcCommonDTO appReqPrcCommonDTO, User user);   
}
