package enhance.kac.fins.rslt.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.fins.rslt.dto.KacFInsRsltCommonDTO;
import enhance.kac.fins.rslt.dto.KacFInsRsltInputDetailDTO;

/**
 * 비행검사결과입력 - 상세 dao
 * @author  gnhan
 * @version $Id: KacFInsRsltInputDetailDAO.java,v 1.0 2024/12/04 09:26:18 gnhan Exp $
 * @since   1.0
 */
public interface KacFInsRsltInputDetailDAO extends BaseJdbcDaoSupportIntf
{
    public KacFInsRsltInputDetailDTO findDetail(KacFInsRsltCommonDTO kacFInsRsltCommonDTO, User user);
    
    public int insertDetail(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user);
    
    public int insertFlyinsType(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user);
    
    public int updateDetail(KacFInsRsltInputDetailDTO kacFInsRsltInputDetailDTO, User user);
}