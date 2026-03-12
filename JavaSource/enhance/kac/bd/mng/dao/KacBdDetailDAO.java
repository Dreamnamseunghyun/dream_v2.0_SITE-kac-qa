package enhance.kac.bd.mng.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;


/**
 * 장애보고 - 상세 dao
 * 
 * @author ssong
 * @version $Id: PartIssWoItemDetailDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 */
public interface KacBdDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public KacBdDetailDTO findDetail(KacBdCommonDTO kacBdCommonDTO, User user);
    
    public int insertDetail(KacBdDetailDTO kacBdDetailDTO, User loginUser);
    
    public int updateDetail(KacBdDetailDTO kacBdDetailDTO);
    
    public int bdStatusUpdate(KacBdDetailDTO kacBdDetailDTO);
    public int bdStatusCancel(KacBdDetailDTO kacBdDetailDTO);
}