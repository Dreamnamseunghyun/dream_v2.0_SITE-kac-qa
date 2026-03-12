package enhance.kac.edu.mng.tch.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.tch.dto.LovEduMngTchListDTO;
import enhance.kac.edu.mng.tch.form.LovEduMngTchListForm;

/**
 * 교관관리 팝업 Service
 * @author  hyosung
 * @version $Id: LovEduMngTchListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduMngTchListService
{

    /**
     * 교관관리
     * @author  hyosung
     * @version $Id: LovEduMngTchListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
     * @since   1.0
     * 
     * @param lovEduMngTchListDTO
     * @param loginUser
     * @param lovEduMngTchListForm
     * @return
     */
    List findList(LovEduMngTchListDTO lovEduMngTchListDTO, User loginUser, LovEduMngTchListForm lovEduMngTchListForm);
   
}