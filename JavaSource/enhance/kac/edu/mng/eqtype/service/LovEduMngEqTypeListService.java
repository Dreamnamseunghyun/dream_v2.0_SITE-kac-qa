package enhance.kac.edu.mng.eqtype.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.eqtype.dto.LovEduMngEqTypeListDTO;
import enhance.kac.edu.mng.eqtype.form.LovEduMngEqTypeListForm;

/**
 * @author  hyosung
 * @version $Id: LovEduMngEqTypeListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEduMngEqTypeListService
{
    List findList(LovEduMngEqTypeListDTO lovEduMngEqTypeListDTO, User loginUser, LovEduMngEqTypeListForm lovEduMngEqTypeListForm);
}
