package enhance.kac.edu.mng.prof.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.prof.dto.LovEduMngProfListDTO;
import enhance.kac.edu.mng.prof.form.LovEduMngProfListForm;

/**
 * 교수관리 팝업 Service
 * @author  hyosung
 * @version $Id: LovEduMngProfListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduMngProfListService
{
    List findList(LovEduMngProfListDTO lovEduMngProfListDTO, User loginUser, LovEduMngProfListForm lovEduMngProfListForm);
}
