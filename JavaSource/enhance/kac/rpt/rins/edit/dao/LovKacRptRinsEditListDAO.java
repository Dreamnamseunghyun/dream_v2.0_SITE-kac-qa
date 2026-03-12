package enhance.kac.rpt.rins.edit.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.rpt.rins.edit.dto.LovKacRptRinsEditListDTO;

/**
 * 점검결과추가 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public interface LovKacRptRinsEditListDAO extends BaseJdbcDaoSupportIntf
{
	/**
	 * AC Find List
	 * @param lovKacRptRinsEditListDTO
	 * @param user
	 * @param conditionMap
	 * @return
	 */
	public List findRptRinsEditAcList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user, Map<String, String> conditionMap);

	public String findTotalCount(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user, Map<String, String> conditionMap);

	public List findPmPointId(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user);
	
	public List findPminsList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user);
	
	public void insertPminsList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user);
	
	public void insertPminsPointList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user);
}