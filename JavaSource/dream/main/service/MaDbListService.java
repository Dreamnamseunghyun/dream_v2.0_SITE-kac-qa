package dream.main.service;

import java.util.List;

import common.bean.User;
import dream.main.dto.MaDbListDTO;

/**
 * Dashboard - 목록 service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface MaDbListService
{         
    public List findDbList(MaDbListDTO maDbListDTO, User user);
    public List findDbList2(MaDbListDTO maDbListDTO, User user);
    public List findDbList3(MaDbListDTO maDbListDTO, User user);
    public List findDbList4(MaDbListDTO maDbListDTO, User user);
    public List findDbList5(MaDbListDTO maDbListDTO, User user);
    public List findDbList6(MaDbListDTO maDbListDTO, User user);
}
