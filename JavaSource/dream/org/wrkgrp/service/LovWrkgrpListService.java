package dream.org.wrkgrp.service;

import java.util.List;

import common.bean.User;
import dream.org.wrkgrp.dto.LovWrkgrpListDTO;
import dream.org.wrkgrp.form.LovWrkgrpListForm;

/**
 * 전문분야 대상자 LOV Service
 * @author  hyosung
 * @version $Id: LovWrkgrpListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovWrkgrpListService
{

    /**
     * 전문분야 대상자검색
     * @author  hyosung
     * @version $Id: LovWrkgrpListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
     * @since   1.0
     * 
     * @param lovWrkgrpListDTO
     * @param loginUser
     * @param lovWrkgrpListForm
     * @return
     */
    List findWrkgrpList(LovWrkgrpListDTO lovWrkgrpListDTO, User loginUser, LovWrkgrpListForm lovWrkgrpListForm);
    
    public String findTotalCount(LovWrkgrpListDTO lovWrkgrpListDTO,User user,LovWrkgrpListForm lovWrkgrpListForm);
}