package enhance.kac.fins.rslt.service;

import java.util.List;
import java.util.Map;

import common.bean.User;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltListDTO;

/**
 * 비행검사결과 - 목록 service
 * @author  gnahn
 * @version $Id: KacFInsRsltListService.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 */
public interface KacFInsRsltListService
{     
    public List findList(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user);

    public String findTotalCount(KacFInsRsltCommonDTO kacFInsRsltCommonDTO,User user);
    
    public void saveList(List<Map> gridList, User user) throws Exception;
    
    public int updateDetail(KacFInsRsltListDTO kacFInsRsltListDTO, User user) throws Exception;
}
