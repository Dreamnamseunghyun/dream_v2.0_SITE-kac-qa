package enhance.kac.rpt.rins.edit.service;

import java.util.List;

import common.bean.User;
import enhance.kac.rpt.rins.edit.dto.LovKacRptRinsEditListDTO;
import enhance.kac.rpt.rins.edit.form.LovKacRptRinsEditListForm;

/**
 * 점검결과추가 Service
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 */
public interface LovKacRptRinsEditListService
{

	/**
	 * AC Find List
	 * @param lovKacRptRinsEditListDTO
	 * @param user
	 * @param lovKacRptRinsEditListForm
	 * @return
	 */
	List findRptRinsEditAcList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user, LovKacRptRinsEditListForm lovKacRptRinsEditListForm);

	String findTotalCount(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user, LovKacRptRinsEditListForm lovKacRptRinsEditListForm);

	void insertPminsList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user, LovKacRptRinsEditListForm lovKacRptRinsEditListForm);
}