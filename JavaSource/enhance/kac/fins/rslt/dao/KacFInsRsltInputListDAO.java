package enhance.kac.fins.rslt.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputListDTO;

/**
 * 비행검사결과입력 - 목록 dao
 * @author  gnhan
 * @version $Id: KacFInsRsltInputDAO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 */
public interface KacFInsRsltInputListDAO extends BaseJdbcDaoSupportIntf
{
    public List findList(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user);
    
    public String findTotalCount(KacFInsRsltInputListDTO kacFInsRsltInputListDTO, User user);
    
    public int deleteList(String id, String compNo);
    
    public int deleteDtlList(String id, String compNo);
}