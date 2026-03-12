package enhance.kac.edu.user.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.user.dto.LovEhrdEduUserListDTO;
import enhance.kac.edu.user.form.LovEhrdEduUserListForm;

/**
 * LOV EHRD Edu User Service
 * @author  hyosung
 * @version $Id: LovEhrdEduUserListService.java,v 1.2 2014/01/28 07:49:27 hyosung Exp $
 * @since   1.0
 *
 */
public interface LovEhrdEduUserListService
{
    List findList(LovEhrdEduUserListDTO lovEhrdEduUserListDTO, User loginUser, LovEhrdEduUserListForm lovEhrdEduUserListForm);
}
