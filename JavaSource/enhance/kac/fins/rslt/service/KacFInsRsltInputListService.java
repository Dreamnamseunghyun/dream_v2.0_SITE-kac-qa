package enhance.kac.fins.rslt.service;

import java.util.List;

import common.bean.User;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputListDTO;

/**
 * 비행검사결과입력 - 목록 service
 * @author  gnhan
 * @version $Id: KacFInsRsltInputListService.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 */
public interface KacFInsRsltInputListService
{     
    public List findList(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user);

    public String findTotalCount(KacFInsRsltInputListDTO kacFInsRsltInputListDTO,User user);
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception;
}
