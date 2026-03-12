package enhance.kac.rpt.rins.edit.rpt.service;

import java.util.List;

import common.bean.User;
import enhance.kac.rpt.rins.edit.rpt.dto.LovKacRptRinsEditRptListDTO;
import enhance.kac.rpt.rins.edit.rpt.form.LovKacRptRinsEditRptListForm;

/**
 * 점검결과추가 Service
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 *
 */
public interface LovKacRptRinsEditRptListService
{

	/**
	 * AC Find List
	 * @param lovKacRptRinsEditRptListDTO
	 * @param user
	 * @param lovKacRptRinsEditRptListForm
	 * @return
	 */
	List findRptRinsEditAcList(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user, LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm);

	String findTotalCount(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user, LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm);

	void mergeZpminsList(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user, LovKacRptRinsEditRptListForm lovKacRptRinsEditRptListForm);
}