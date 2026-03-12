package dream.invt.prc.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.invt.prc.dao.InvtPrcTpItemListDAO;
import dream.invt.prc.dto.InvtPrcTpItemListDTO;
import dream.invt.prc.dto.InvtPrcTpCommonDTO;

/**
 * 구매절차 Item dao
 * @author  hyosung
 * @version $Id: InvtPrcTpItemListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
 * @since   1.0
 * @spring.bean id="invtPrcTpItemListDAOTarget"
 * @spring.txbn id="invtPrcTpItemListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtPrcTpItemListDAOSqlImpl extends BaseJdbcDaoSupportOra implements InvtPrcTpItemListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id: InvtPrcTpItemListDAO.java,v 1.0 2015/12/02 09:14:12 hyosung Exp $
     * @since   1.0
     * 
     * @param invtPrcTpCommonDTO
     * @param invtPrcTpItemListDTO
     * @return List
     */
    public List findItemList(InvtPrcTpCommonDTO invtPrcTpCommonDTO, InvtPrcTpItemListDTO invtPrcTpItemListDTO,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = invtPrcTpCommonDTO.getCompNo();
        
        query.append("SELECT                                                                                                                   ");
        query.append("         ''                                                                             seqNo                            ");
        query.append("        ,''                                                                             isDelCheck                       ");
        query.append("        ,a.comp_no                                                                      compNo                           ");
        query.append("        ,a.invtprcph_id                                                                 invtprcphId                      ");
        query.append("        ,a.invtprctp_id                                                                 invtprctpId                      ");
        query.append("        ,SFACODE_TO_DESC(a.invt_proc_ltype,'INVT_PROC_LTYPE','SYS','"+compNo+"','"+user.getLangId()+"')   lType          ");
        query.append("        ,SFACODE_TO_DESC(a.invt_proc_stype,'INVT_PROC_STYPE','SYS','"+compNo+"','"+user.getLangId()+"')   sType          ");
        query.append("        ,a.ref_depart                                                                   refDept                          ");
        query.append("        ,a.ref_doc                                                                      refDoc                           ");
        query.append("        ,a.ord_no                                                                       ordNo                            ");
        query.append("        ,a.is_use                                                                       isUse                            ");
        query.append("        ,a.remark                                                                       remark                           ");
        query.append("        ,a.doc_prefix                                                                  docPrefix                           ");
        query.append("FROM TAINVTPRCPH a                                                                                                       ");
        query.append("WHERE 1=1                                                                                                                ");
        query.append("      AND a.comp_no = '"+compNo+"'			     		                                       	                       ");
        query.append(this.getWhere(invtPrcTpCommonDTO,invtPrcTpItemListDTO));                                                              
        query.append("ORDER BY a.ord_no	        								                                                               ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    private String getWhere(InvtPrcTpCommonDTO invtPrcTpCommonDTO, InvtPrcTpItemListDTO invtPrcTpItemListDTO)
    {
        QueryBuffer query = new QueryBuffer();
        /**조건 추가*/
        query.getAndQuery("a.invtprctp_id", invtPrcTpCommonDTO.getInvtPrcTpId());
        /**reload 할 때       */
        query.getAndQuery("a.invtprcph_id", invtPrcTpItemListDTO.getInvtPrcPhId());
        return query.toString();
    }
    
    /**
     * delete
     * @author hyosung
     * @version $Id: InvtPrcTpItemListDAO.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteItemList(String deleteRow,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	String invtprcph_id=deleteRow;
    	
    	query.append("DELETE FROM TAINVTPRCPH						    ");
    	query.append("WHERE invtprcph_id   = '"+invtprcph_id+"'	        ");
    	query.append("      AND comp_no   = '"+user.getCompNo()+"'      ");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
}