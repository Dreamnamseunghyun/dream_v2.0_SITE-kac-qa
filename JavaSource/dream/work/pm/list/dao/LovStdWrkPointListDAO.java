package dream.work.pm.list.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.pm.list.dto.LovStdWrkPointListDTO;
import dream.work.pm.list.form.LovStdWrkPointListForm;

/**
 * 표준점검항목 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 */
public interface LovStdWrkPointListDAO
{
    /**
     * 검색
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovStdWrkPointListDTO
     * @param loginUser
     * @return
     */
    public List findStdCheckPointList(LovStdWrkPointListDTO lovStdWrkPointListDTO, User loginUser);

	/**
	 * AC Find List
	 * @param lovStdWrkPointListDTO
	 * @param user
	 * @param conditionMap
	 * @return
	 */
	public List findStdCheckPointAcList(LovStdWrkPointListDTO lovStdWrkPointListDTO, User user, Map<String, String> conditionMap);
}