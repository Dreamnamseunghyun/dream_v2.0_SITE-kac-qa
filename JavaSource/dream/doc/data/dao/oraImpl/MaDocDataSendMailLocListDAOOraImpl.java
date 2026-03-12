package dream.doc.data.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.doc.data.dao.MaDocDataSendMailLocListDAO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 메일발송현장 - 목록 daoImpl(ORACLE)
 * 
 * @author  nhkim8548
 * @version $Id: MaDocDataSendMailLocListDAOOraImpl.java, v1.0 2018/09/29 14:56:27 nhkim8548 Exp $
 * @since   1.0
 * @spring.bean id="maDocDataSendMailLocListDAOTarget"
 * @spring.txbn id="maDocDataSendMailLocListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDocDataSendMailLocListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaDocDataSendMailLocListDAO
{
    /**
     * grid find
     * @author  nhkim8548 
     * @version Id: MaDocDataSendMailLocListDAOOraImpl.java, v1.0 2018/09/29 14:40:27 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocListDTO
     * @param   user
     * @return  List
     */
    public List findList(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user)
    { 
        QueryBuffer query = new QueryBuffer();

        query.append(" SELECT                                                     ");
        query.append("        ''                                 AS SEQNO         ");
        query.append("      , ''                                 AS ISDELCHECK    ");
        query.append("      , x.doccntrmail_id                   AS DOCCNTRMAILID ");
        query.append("      , x.doccntr_id                       AS DOCCNTRID     ");
        query.append("      , x.eqloc_id                         AS EQLOCID       ");
        query.append("      , ( SELECT                                            ");
        query.append("                 a.full_desc                                ");
        query.append("            FROM TAEQLOC a                                  ");
        query.append("           WHERE a.comp_no = x.comp_no                      ");
        query.append("             AND a.eqloc_id = x.eqloc_id ) AS EQLOCDESC     ");
        query.append("   FROM TADOCCNTRMAIL  x                                    ");
        query.append("  WHERE 1 = 1                                               ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.doccntr_id", maDocDataSendMailLocListDTO.getDocCntrId());
        query.getAndQuery("x.doccntrmail_id", maDocDataSendMailLocListDTO.getDocCntrMailId());
        query.getOrderByQuery("x.doccntrmail_id DESC", maDocDataSendMailLocListDTO.getOrderBy(), maDocDataSendMailLocListDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maDocDataSendMailLocListDTO.getIsLoadMaxCount(), maDocDataSendMailLocListDTO.getFirstRow()));
    } 
    /**
     * grid total count
     * @author  nhkim8548 
     * @version Id: MaDocDataSendMailLocListDAOOraImpl.java, v1.0 2018/09/29 14:40:27 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocListDTO
     * @param   user
     * @return  List
     */
    public String  findTotalCount(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT                                      ");
        query.append("        COUNT(1)                             ");
        query.append("   FROM TADOCCNTRMAIL x                      ");
        query.append("  WHERE 1 = 1                                ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.doccntr_id", maDocDataSendMailLocListDTO.getDocCntrId());
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        
        return QueryBuffer.listToString(resultList);
    }
    /**
     * delete
     * @author  nhkim8548
     * @version Id: MaDocDataSendMailLocListDAOOraImpl.java, v1.0 2018/09/29 14:40:27 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   deleteRow
     * @param   user
     * @return
     */
    public int delete(String deleteRow, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" DELETE TADOCCNTRMAIL      ");
        query.append("  WHERE comp_no        = ? ");
        query.append("    AND doccntrmail_id = ? ");      
        
        Object[] objects = new Object[] {   
        		 user.getCompNo()
        	   , deleteRow
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}