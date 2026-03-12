package dream.pers.priv.pgm.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.pers.priv.pgm.dao.MaGrdUsrColListDAO;
import dream.pers.priv.pgm.dto.MaGrdUsrCommonDTO;
import dream.pers.priv.pgm.dto.MaGrdUsrDetailDTO;

/**
 * 칼럼 목록 dao
 * @author  jung7126
 * @version $Id: MaGrdUsrColListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maGrdUsrColListDAOTarget"
 * @spring.txbn id="maGrdUsrColListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaGrdUsrColListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaGrdUsrColListDAO
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaGrdUsrColListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @param maGrdUsrCommonDTO 
     * @since   1.0
     * 
     * @param page_id
     * @param user 
     * @return List
     */
    public List findColList(MaGrdUsrDetailDTO maGrdUsrDetailDTO, MaGrdUsrCommonDTO maGrdUsrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                ");
        query.append("        '1' AS seqNo,                                                 ");
        query.append("        z.column_id AS colId,                                         ");
        query.append("       (SELECT a.key_name                                             ");
        query.append("        FROM   TALANG a                                               ");
        query.append("        WHERE  a.key_type = z.key_type                                ");
        query.append("          AND  a.lang = '"+user.getLangId()+"'                        ");
        query.append("          AND  a.key_no = z.key_no) columnDesc,                       ");
        query.append("        z.width,                                                      ");
        query.append("        z.ord_no AS ordNo,                                            ");
        query.append("        CASE z.hidden WHEN 'true' THEN 'Y' ELSE 'N' END hidden,       ");
        query.append("        '' AS usrPgGridColId,                                         ");
        query.append("        z.pggridcol_id AS pggridColId                                 ");
        query.append("FROM   TAPGGRID x ,TAPGGRIDCOL z                                      ");
        query.append("WHERE  x.pggrid_id = z.pggrid_id                                      ");
        query.append("  AND  z.system_col = 'N'                                             ");
        query.getAndQuery("x.pggrid_id", maGrdUsrDetailDTO.getPgGridId());
        query.append("ORDER BY z.ord_no                                                 ");

        return getJdbcTemplate().queryForList(query.toString());
    }

    public List findUserColList(MaGrdUsrDetailDTO maGrdUsrDetailDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                        ");
        query.append("        '1' AS seqNo,                                                  ");
        query.append("        z.column_id AS colId,                                         ");
        query.append("       (SELECT a.key_name                                             ");
        query.append("        FROM   TALANG a                                               ");
        query.append("        WHERE  a.key_type = z.key_type                                ");
        query.append("          AND  a.lang = '"+user.getLangId()+"'                        ");
        query.append("          AND  a.key_no = z.key_no) columnDesc,                       ");
        query.append("        z.width,                                                      ");
        query.append("        z.ord_no AS ordNo,                                            ");
        query.append("        CASE z.hidden WHEN 'true' THEN 'Y' ELSE 'N' END hidden,       ");
        query.append("        z.usrpggridcol_id AS usrPgGridColId,                          ");
        query.append("        z.pggridcol_id AS pggridColId                                 ");
        query.append("FROM   TAUSRPGGRID x ,(SELECT                                              ");
        query.append("                              x.pggridcol_id,                              ");
        query.append("                              x.pggrid_id,                                 ");
        query.append("                              x.column_id,                                 ");
        query.append("                              ISNULL(y.ord_no, x.ord_no) ord_no,           ");
        query.append("                              ISNULL(y.key_no, x.key_no) key_no,           ");
        query.append("                              ISNULL(y.width , x.width) width,             ");
        query.append("                              x.TYPE,                                      ");
        query.append("                              ISNULL(y.align, x.align) align,              ");
        query.append("                              x.SORT,                                      ");
        query.append("                              ISNULL(y.hidden, x.hidden) hidden,           ");
        query.append("                              ISNULL(y.key_type, x.key_type) key_type,     ");
        query.append("                              x.system_col,                                ");
        query.append("                              y.usrpggridcol_id,                           ");
        query.append("                              y.usrpggrid_id                               ");
        query.append("                        FROM  TAPGGRIDCOL x LEFT OUTER JOIN (SELECT * FROM TAUSRPGGRIDCOL  		");
		query.append("                                              WHERE usrpggrid_id IN (      						");
		query.append("                                                    SELECT usrpggrid_id FROM TAUSRPGGRID          ");
		query.append("                                                    WHERE (comp_no   =  '"+user.getCompNo()+"'    ");
        query.append("                                                    AND user_id = '"+user.getUserId()+"' )        ");
		query.append("                                                    OR usrpggrid_id is null)) y                   ");
        query.append("                      	ON  x.pggridcol_id = y.pggridcol_id              ");
        query.append("                       WHERE  x.system_col = 'N'                           ");
        query.append("                      ) z                                                  ");
        query.append("WHERE  x.pggrid_id = z.pggrid_id                                           ");
        query.append("  AND  x.user_id   = '"+user.getUserId()+"'                                ");
        query.append("  AND  x.comp_no   =  '"+user.getCompNo()+"'                               ");
        query.getAndQuery("x.usrpggrid_id", maGrdUsrDetailDTO.getUsrPgGridId());
        query.append("ORDER BY ISNULL(ord_no, '99999999')                                                            ");

        return getJdbcTemplate().queryForList(query.toString());
    }

}