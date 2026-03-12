package dream.invt.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.invt.list.dao.InvtPhaseListDAO;
import dream.invt.list.dto.InvtCommonDTO;

/**
 * 목록 dao
 * @author  kim21017
 * @version $Id: InvtPhaseListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="invtPhaseListDAOTarget"
 * @spring.txbn id="invtPhaseListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtPhaseListDAOSqlImpl extends BaseJdbcDaoSupportSql implements InvtPhaseListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: InvtPhaseListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtCommonDTO
     * @param invtPhaseListDTO
     * @return List
     */
    public List findList(InvtCommonDTO invtCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = invtCommonDTO.getCompNo();
        
        query.append("SELECT                                            ");
        query.append("       '' seqNo                                   ");
        query.append("       ,'' isDelCheck                             ");
        query.append("       ,ord_no ordNo                              ");
        query.append("       ,dbo.SFACODE_TO_DESC(invt_proc_ltype,'INVT_PROC_LTYPE','SYS','','"+user.getLangId()+"') invtProcLtypeDesc  ");
        query.append("       ,dbo.SFACODE_TO_DESC(invt_proc_stype,'INVT_PROC_STYPE','SYS','','"+user.getLangId()+"') invtProcStypeDesc  ");
//        query.append("       ,'' contents ");
        query.append("       ,ref_depart refDepart  ");
        query.append("       ,ref_doc refDoc    ");
        query.append("       ,dbo.SFACODE_TO_DESC(invtphase_status,'INVTPHASE_STATUS','SYS','','"+user.getLangId()+"') invtphaseStatusDesc  ");
        query.append("       ,start_date startDate  ");
        query.append("       ,end_date endDate  ");
        query.append("       ,actual_amt actualAmt  ");
        query.append("       ,remark    ");
        query.append("       ,invtphase_id invtphaseId  ");
        query.append("       ,invtlist_id invtlistId    ");
        query.append("       ,invtprcph_id invtprcphId  ");
        query.append("       ,invt_doc_no invtDocNo  ");
        query.append("FROM   TAINVTPHASE    ");
        query.append("WHERE  1 = 1  ");
        query.append(this.getWhere(invtCommonDTO, user));
        query.append("  order by ord_no     ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: InvtPhaseListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteList(String deleteRow)
    {
        QueryBuffer query = new QueryBuffer();

        String question_id=deleteRow;
        
        query.append("DELETE FROM TAINVTPHASE                   ");
        query.append("WHERE invtphase_id    = '"+question_id+"' ");
        
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(InvtCommonDTO invtCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        if (!"".equals(invtCommonDTO.getInvtphaseId()))
        {
            query.getAndQuery("invtphase_id", invtCommonDTO.getInvtphaseId());
            return query.toString();
        }
        query.getAndNumKeyQuery("invtlist_id", invtCommonDTO.getInvtlistId());
        
        return query.toString();
    }

}