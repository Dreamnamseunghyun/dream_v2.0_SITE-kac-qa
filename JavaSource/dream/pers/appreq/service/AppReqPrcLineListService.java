package dream.pers.appreq.service;

import java.util.List;

import common.bean.User;

import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcLineListDTO;


/**
 * 결재요청목록 결재선 목록
 * @author  kim21017
 * @version $Id: AppReqPrcLineListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface AppReqPrcLineListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: AppReqPrcLineListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param appReqPrcCommonDTO
     * @param appReqPrcLineListDTO
     * @throws Exception
     */
    public List findList(AppReqPrcCommonDTO appReqPrcCommonDTO, AppReqPrcLineListDTO appReqPrcLineListDTO, User user);

}
