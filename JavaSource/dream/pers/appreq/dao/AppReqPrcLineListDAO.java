package dream.pers.appreq.dao;

import java.util.List;

import common.bean.User;

import dream.pers.appreq.dto.AppReqPrcCommonDTO;
import dream.pers.appreq.dto.AppReqPrcLineListDTO;

/**
 * 결재요청목록 결재선 목록 dao
 * @author  kim21017
 * @version $Id: AppReqPrcLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface AppReqPrcLineListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AppReqPrcLineListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param appReqPrcCommonDTO
     * @param appReqPrcLineListDTO
     * @return List
     */
    public List findList(AppReqPrcCommonDTO appReqPrcCommonDTO, AppReqPrcLineListDTO appReqPrcLineListDTO, User user);
}