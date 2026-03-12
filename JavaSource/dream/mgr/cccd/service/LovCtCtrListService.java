package dream.mgr.cccd.service;

import java.util.List;

import common.bean.User;
import dream.mgr.cccd.dto.LovCtCtrListDTO;
import dream.mgr.cccd.form.LovCtCtrListForm;

/**
 * CP팝업 Service
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 */
public interface LovCtCtrListService
{

    /**
     * CP검색
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param LovCtCtrListDTO
     * @param loginUser
     * @return
     */
    List findCtCtrList(LovCtCtrListDTO lovCtCtrListDTO, User loginUser);

    List findCtCtrACList(LovCtCtrListDTO lovCtCtrListDTO, User user, LovCtCtrListForm lovCtCtrListForm);
}