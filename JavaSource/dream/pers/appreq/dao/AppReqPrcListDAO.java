package dream.pers.appreq.dao;

import java.util.List;

import common.bean.User;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;

/**
 * 결제요청내역 목록 dao
 * @author  kim21017
 * @version $Id: AppReqPrcListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface AppReqPrcListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AppReqPrcListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param appReqPrcCommonDTO
     * @return List
     */
    public List findApprList(AppReqPrcCommonDTO appReqPrcCommonDTO, User user);
    public String findTotalCount(AppReqPrcCommonDTO appReqPrcCommonDTO, User user);
}