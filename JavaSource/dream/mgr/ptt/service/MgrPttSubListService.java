package dream.mgr.ptt.service;

import java.util.List;

import common.bean.User;
import dream.mgr.ptt.form.MgrPttSubListForm;

/**
 * 파티션관리 파티션테이블 목록
 * @author  kim21017
 * @version $Id: MgrPttSubListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MgrPttSubListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MgrPttSubListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param mgrPttCommonDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(MgrPttSubListForm mgrPttSubListForm, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: MgrPttSubListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkListForm
     * @param loginUser
     * @throws Exception
     */
    public int deleteList(MgrPttSubListForm mgrPttSubListForm, User loginUser) throws Exception;

}
