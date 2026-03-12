package enhance.kac.fins.rslt.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltListDTO;

/**
 * 비행검사결과 - 목록 dao
 * @author  gnhan
 * @version $Id: KacFInsRsltInputDAO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 */
public interface KacFInsRsltListDAO extends BaseJdbcDaoSupportIntf
{
    public List findList(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user);
    
    public String findTotalCount(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user);
    
    public int updateDetail(KacFInsRsltListDTO kacFInsRsltListDTO, User user);
}