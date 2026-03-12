package dream.work.pm.std.service;

import java.util.List;

import common.bean.User;
import dream.work.pm.std.dto.LovStdSpecListDTO;
import dream.work.pm.std.form.LovStdSpecListForm;

/**
 * 표준점검항목 Service
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 */
public interface LovStdSpecListService
{

	/**
	 * AC Find List
	 * @param lovStdSpecListDTO
	 * @param user
	 * @param lovStdSpecListForm
	 * @return
	 */
	List findStdSpecAcList(LovStdSpecListDTO lovStdSpecListDTO, User user, LovStdSpecListForm lovStdSpecListForm);
}