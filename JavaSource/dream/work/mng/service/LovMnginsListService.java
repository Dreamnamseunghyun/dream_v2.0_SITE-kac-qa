package dream.work.mng.service;

import java.util.List;

import common.bean.User;
import dream.work.mng.dto.LovMnginsListDTO;
import dream.work.mng.form.LovMnginsListForm;

/**
 * 관리검사 대상자 LOV Service
 * @author  hyosung
 * @version $Id: LovMnginsListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovMnginsListService
{

    /**
     * 관리검사 대상자검색
     * @author  hyosung
     * @version $Id: LovMnginsListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
     * @since   1.0
     * 
     * @param lovMnginsListDTO
     * @param loginUser
     * @param lovMnginsListForm
     * @return
     */
    List findWrkgrpList(LovMnginsListDTO lovMnginsListDTO, User loginUser, LovMnginsListForm lovMnginsListForm);
}