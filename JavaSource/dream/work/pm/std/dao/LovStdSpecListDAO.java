package dream.work.pm.std.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.pm.std.dto.LovStdSpecListDTO;

/**
 * 표준스팩 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public interface LovStdSpecListDAO
{
	/**
	 * AC Find List
	 * @param lovStdSpecListDTO
	 * @param user
	 * @param conditionMap
	 * @return
	 */
	public List findStdSpecAcList(LovStdSpecListDTO lovStdSpecListDTO, User user, Map<String, String> conditionMap);
}