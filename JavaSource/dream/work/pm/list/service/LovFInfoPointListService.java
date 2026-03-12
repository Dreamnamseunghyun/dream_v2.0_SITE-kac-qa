package dream.work.pm.list.service;

import java.util.List;

import common.bean.User;
import dream.work.pm.list.dto.LovFInfoPointListDTO;
import dream.work.pm.list.form.LovFInfoPointListForm;

/**
 * 기술성능기록부 점검항목 Service
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 */
public interface LovFInfoPointListService
{

    /**
     * 표준점검항목
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param loginUser
     * @param lovFInfoPointListDTO
     * @return
     */
	public List findStdCheckPointList(LovFInfoPointListDTO lovFInfoPointListDTO, User loginUser);

	/**
	 * AC Find List
	 * @param lovFInfoPointListDTO
	 * @param user
	 * @param lovFInfoPointListForm
	 * @return
	 */
	public List findStdCheckPointAcList(LovFInfoPointListDTO lovFInfoPointListDTO, User user, LovFInfoPointListForm lovFInfoPointListForm);
}