package dream.work.pm.list.service;

import java.util.List;

import common.bean.User;
import dream.work.pm.list.dto.LovStdWrkPointListDTO;
import dream.work.pm.list.form.LovStdWrkPointListForm;

/**
 * 표준점검항목 Service
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 */
public interface LovStdWrkPointListService
{

    /**
     * 표준점검항목
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param loginUser
     * @param lovStdWrkPointListDTO
     * @return
     */
	public List findStdCheckPointList(LovStdWrkPointListDTO lovStdWrkPointListDTO, User loginUser);

	/**
	 * AC Find List
	 * @param lovStdWrkPointListDTO
	 * @param user
	 * @param lovStdWrkPointListForm
	 * @return
	 */
	public List findStdCheckPointAcList(LovStdWrkPointListDTO lovStdWrkPointListDTO, User user, LovStdWrkPointListForm lovStdWrkPointListForm);
}