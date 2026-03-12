package dream.main.dao;

import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.main.dto.MaDbListDTO;

/**
 * Dashboard - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaDbListDAO
{
    public List findDbList(MaDbListDTO maDbListDTO, Map resultMap, User user);
    public List findDbList2(MaDbListDTO maDbListDTO, Map resultMap, User user);
    public List findDbList3(MaDbListDTO maDbListDTO, Map resultMap, User user);
    public List findDbList4(MaDbListDTO maDbListDTO, Map resultMap, User user);
    public List findDbList5(MaDbListDTO maDbListDTO, Map resultMap, User user);
    public List findDbList6(MaDbListDTO maDbListDTO, Map resultMap, User user);
    
    public List findAlarmCode(User loginUser);
    public List findMainNoticeCode(User loginUser, String param1);
    public String findChargeProf(User loginUser);
}