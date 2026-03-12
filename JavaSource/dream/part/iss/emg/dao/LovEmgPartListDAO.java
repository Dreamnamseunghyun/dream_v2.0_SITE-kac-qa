package dream.part.iss.emg.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.part.iss.emg.dto.LovEmgPartListDTO;

/**
 * 긴급출고 팝업
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface LovEmgPartListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * 항목 검색
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovEmgPartListDTO
     * @param loginUser
     * @return
     */
    public List findEmgPartList(LovEmgPartListDTO lovEmgPartListDTO, User loginUser);

	public void inputEmgPart(LovEmgPartListDTO lovEmgPartListDTO, String wopartId, User user);
	
	public int updateEmgPart(LovEmgPartListDTO lovEmgPartListDTO, String wopartId, User user);
}