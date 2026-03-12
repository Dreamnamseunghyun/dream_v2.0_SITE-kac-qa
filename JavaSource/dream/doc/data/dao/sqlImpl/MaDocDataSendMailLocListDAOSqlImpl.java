package dream.doc.data.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import dream.doc.data.dao.MaDocDataSendMailLocListDAO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 메일발송현장 - 목록 daoImpl(MSSQL)
 * @author  nhkim8548
 * @version Id: MaDocDataSendMailLocListDAOSqlImpl.java, v1.0 2018/09/29 14:40:27 nhkim8548 Exp $
 * @since   1.0
 * @spring.bean id="maDocDataSendMailLocListDAOTarget"
 * @spring.txbn id="maDocDataSendMailLocListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDocDataSendMailLocListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaDocDataSendMailLocListDAO
{
    public List findList(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user)
    {
        return null;
    }

    public String findTotalCount(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user)
    {
        return null;
    }

    public int delete(String deleteRow, User user)
    {
        return 0;
    }
}