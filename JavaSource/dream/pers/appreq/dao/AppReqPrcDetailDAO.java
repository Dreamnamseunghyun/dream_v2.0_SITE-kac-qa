package dream.pers.appreq.dao;

import common.bean.User;

import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcDetailDTO;

/**
 * 결제요청내역 상세 dao
 * 
 * @author kim21017
 * @version $Id: AppReqPrcDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface AppReqPrcDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AppReqPrcDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param appReqPrcCommonDTO
     * @return
     */
    public AppReqPrcDetailDTO findDetail(AppReqPrcCommonDTO appReqPrcCommonDTO, User user);
}