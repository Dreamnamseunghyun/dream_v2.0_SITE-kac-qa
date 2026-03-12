package dream.doc.data.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import dream.doc.data.dao.MaDocDataSendMailLocDetailDAO;
import dream.doc.data.dto.MaDocDataSendMailLocDetailDTO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 일반자료실 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maDocDataSendMailLocDetailDAOTarget"
 * @spring.txbn id="maDocDataSendMailLocDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDocDataSendMailLocDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaDocDataSendMailLocDetailDAO
{

    @Override
    public MaDocDataSendMailLocDetailDTO findDetail(
            MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public int insertDetail(
            MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int updateDetail(
            MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }
    
}