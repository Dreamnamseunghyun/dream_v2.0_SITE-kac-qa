package enhance.kac.rpt.rins.edit.rpt.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.rpt.rins.edit.rpt.dto.LovKacRptRinsEditRptListDTO;

/**
 * 점검결과추가 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public interface LovKacRptRinsEditRptListDAO extends BaseJdbcDaoSupportIntf
{
	/**
	 * AC Find List
	 * @param lovKacRptRinsEditRptListDTO
	 * @param user
	 * @param conditionMap
	 * @return
	 */
	public List findRptRinsEditAcList(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user, Map<String, String> conditionMap);

	public String findTotalCount(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user, Map<String, String> conditionMap);

	public void mergeZpminsList(LovKacRptRinsEditRptListDTO lovKacRptRinsEditRptListDTO, User user);
}