package dream.part.rpt.mawopthist.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.DateUtil;
import common.util.QueryBuffer;
import dream.part.rpt.mawopthist.dao.MaWoPtHistListDAO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;

/**
 * 부품사용이력 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maWoPtHistListDAOTarget"
 * @spring.txbn id="maWoPtHistListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoPtHistListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoPtHistListDAO
{
    public List findList(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser)
    { 
        QueryBuffer query = new QueryBuffer();
       
        query.append("SELECT                                                                                ");
        query.append("      ''                      AS isDelCheck                                           ");
        query.append("      ,''                     AS seqNo                                                ");
        query.append("      ,partId                 AS partId                                               ");
        query.append("      ,(SELECT                                                                        ");
        query.append("              a.part_no                                                               ");
        query.append("        FROM  TAPARTS a                                                               ");
        query.append("        WHERE 1=1                                                                     ");
        query.getAndQuery("a.comp_no", loginUser.getCompNo());
        query.append("        AND   a.part_id = partId                                                      ");
        query.append("      )                       AS partNo                                               ");
        query.append("      ,(SELECT                                                                        ");
        query.append("              a.description                                                           ");
        query.append("        FROM  TAPARTS a                                                               ");
        query.append("        WHERE 1=1                                                                     ");
        query.getAndQuery("a.comp_no", loginUser.getCompNo());
        query.append("        AND   a.part_id = partId                                                      ");
        query.append("      )                       AS partDesc                                             ");
        query.append("      ,(SELECT                                                                        ");
        query.append("              a.description                                                           ");
        query.append("        FROM  TAPARTS a                                                               ");
        query.append("        WHERE 1=1                                                                     ");
        query.getAndQuery("a.comp_no", loginUser.getCompNo());
        query.append("        AND   a.part_id = (SELECT aa.p_part_id FROM TAPARTS aa WHERE aa.part_id = partId) ");
        query.append("      )                       AS parentPart                                           ");
        query.append("      ,NVL(SUM(issueQty), 0)  AS issueQty                                             ");
        query.append("      ,NVL(SUM(totPrice), 0)  AS totPrice                                             ");
        query.append("FROM  (SELECT                                                                         ");
        query.append("             x.part_id             AS partId                                          ");
        query.append("             ,x.issue_qty          AS issueQty                                        ");
        query.append("             ,((NVL(x.issue_qty, 0) - NVL((SELECT                                     ");
        query.append("                                                 COUNT(1)                             ");
        query.append("                                           FROM  TARECPTISSLIST b                     ");
        query.append("                                           WHERE 1=1                                  ");
        query.append("                                           AND   b.comp_no = x.comp_no                ");
        query.append("                                           AND   b.ptisslist_id = x.ptisslist_id      ");
        query.append("                                         ), 0)) * NVL(y.unit_price, 0)) AS totPrice   ");
        query.append("       FROM  TAPTISSLIST x                                                            ");
        query.append("             ,TAPTSTOCK y                                                             ");
        query.append("       WHERE 1=1                                                                      ");
        query.append("       AND   x.comp_no = y.comp_no                                                    ");
        query.append("       AND   x.part_id = y.part_id                                                    ");
        query.append("       AND   x.charg = y.charg                                                        ");
        query.append("       AND   x.wcode_id = y.wcode_id                                                  ");
        query.append("       AND   x.ptiss_status = 'C'                                                     ");
        query.append(this.getPartWhere(maWoPtHistCommonDTO, loginUser));
        query.append("       UNION ALL                                                                      ");
        query.append("       SELECT                                                                         ");
        query.append("             xy.part_id            AS partId                                          ");
        query.append("             ,x.issue_qty          AS issueQty                                        ");
        query.append("             ,xy.tot_price         AS totPrice                                        ");
        query.append("       FROM  (SELECT                                                                  ");
        query.append("                    x.ptisslist_id                                                    ");
        query.append("                    ,x.part_id                                                        ");
        query.append("                    ,x.comp_no                                                        ");
        query.append("                    ,NVL(COUNT(1), 0)          AS issue_qty                           ");
        query.append("                    ,NVL(SUM(y.unit_price), 0) AS tot_price                           ");
        query.append("              FROM  (SELECT                                                           ");
        query.append("                           ts.ptisslist_id                                            ");
        query.append("                           ,ts.part_id                                                ");
        query.append("                           ,ts.serial_no                                              ");
        query.append("                           ,tsr.wcode_id                                              ");
        query.append("                           ,tsr.charg                                                 ");
        query.append("                           ,ts.comp_no                                                ");
        query.append("                     FROM  TAPTISSLIST_SERIAL ts                                      ");
        query.append("                           ,TAPTSERNR tsr                                             ");
        query.append("                     WHERE 1=1                                                        ");
        query.append("                     AND   ts.comp_no = tsr.comp_no                                   ");
        query.append("                     AND   ts.serial_no = tsr.sernr                                   ");
        query.append("                    ) x                                                               ");
        query.append("                    ,TAPTSTOCK y                                                      ");
        query.append("              WHERE 1=1                                                               ");
        query.append("              AND   x.comp_no = y.comp_no                                             ");
        query.append("              AND   x.part_id = y.part_id                                             ");
        query.append("              AND   x.charg = y.charg                                                 ");
        query.append("              AND   x.wcode_id = y.wcode_id                                           ");
        query.append("              GROUP BY x.comp_no, x.part_id, x.ptisslist_id                           ");
        query.append("             ) xy                                                                     ");
        query.append("             ,TAPTISSLIST x                                                           ");
        query.append("       WHERE 1=1                                                                      ");
        query.append("       AND   xy.comp_no = x.comp_no                                                   ");
        query.append("       AND   xy.ptisslist_id = x.ptisslist_id                                         ");
        query.append("       AND   x.ptiss_status = 'C'                                                     ");
        query.append(this.getPartWhere(maWoPtHistCommonDTO, loginUser));
        query.append("      )                                                                               ");
        query.append("WHERE 1=1                                                                             ");
        query.append("GROUP BY partId                                                                       ");
        
        query.getOrderByQuery("partId DESC", maWoPtHistCommonDTO.getOrderBy(), maWoPtHistCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maWoPtHistCommonDTO.getIsLoadMaxCount(),maWoPtHistCommonDTO.getFirstRow()));
    } 

    public String  findTotalCount(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                ");
        query.append("      SUM(COUNT(1))                                                                   ");
        query.append("FROM  (SELECT                                                                         ");
        query.append("             x.part_id             AS partId                                          ");
        query.append("             ,x.issue_qty          AS issueQty                                        ");
        query.append("             ,((NVL(x.issue_qty, 0) - NVL((SELECT                                     ");
        query.append("                                                 COUNT(1)                             ");
        query.append("                                           FROM  TARECPTISSLIST b                     ");
        query.append("                                           WHERE 1=1                                  ");
        query.append("                                           AND   b.comp_no = x.comp_no                ");
        query.append("                                           AND   b.ptisslist_id = x.ptisslist_id      ");
        query.append("                                         ), 0)) * NVL(y.unit_price, 0)) AS totPrice   ");
        query.append("       FROM  TAPTISSLIST x                                                            ");
        query.append("             ,TAPTSTOCK y                                                             ");
        query.append("       WHERE 1=1                                                                      ");
        query.append("       AND   x.comp_no = y.comp_no                                                    ");
        query.append("       AND   x.part_id = y.part_id                                                    ");
        query.append("       AND   x.charg = y.charg                                                        ");
        query.append("       AND   x.wcode_id = y.wcode_id                                                  ");
        query.append("       AND   x.ptiss_status = 'C'                                                     ");
        query.append(this.getPartWhere(maWoPtHistCommonDTO, user));
        query.append("       UNION ALL                                                                      ");
        query.append("       SELECT                                                                         ");
        query.append("             xy.part_id            AS partId                                          ");
        query.append("             ,x.issue_qty          AS issueQty                                        ");
        query.append("             ,xy.tot_price         AS totPrice                                        ");
        query.append("       FROM  (SELECT                                                                  ");
        query.append("                    x.ptisslist_id                                                    ");
        query.append("                    ,x.part_id                                                        ");
        query.append("                    ,x.comp_no                                                        ");
        query.append("                    ,NVL(COUNT(1), 0)          AS issue_qty                           ");
        query.append("                    ,NVL(SUM(y.unit_price), 0) AS tot_price                           ");
        query.append("              FROM  (SELECT                                                           ");
        query.append("                           ts.ptisslist_id                                            ");
        query.append("                           ,ts.part_id                                                ");
        query.append("                           ,ts.serial_no                                              ");
        query.append("                           ,tsr.wcode_id                                              ");
        query.append("                           ,tsr.charg                                                 ");
        query.append("                           ,ts.comp_no                                                ");
        query.append("                     FROM  TAPTISSLIST_SERIAL ts                                      ");
        query.append("                           ,TAPTSERNR tsr                                             ");
        query.append("                     WHERE 1=1                                                        ");
        query.append("                     AND   ts.comp_no = tsr.comp_no                                   ");
        query.append("                     AND   ts.serial_no = tsr.sernr                                   ");
        query.append("                    ) x                                                               ");
        query.append("                    ,TAPTSTOCK y                                                      ");
        query.append("              WHERE 1=1                                                               ");
        query.append("              AND   x.comp_no = y.comp_no                                             ");
        query.append("              AND   x.part_id = y.part_id                                             ");
        query.append("              AND   x.charg = y.charg                                                 ");
        query.append("              AND   x.wcode_id = y.wcode_id                                           ");
        query.append("              GROUP BY x.comp_no, x.part_id, x.ptisslist_id                           ");
        query.append("             ) xy                                                                     ");
        query.append("             ,TAPTISSLIST x                                                           ");
        query.append("       WHERE 1=1                                                                      ");
        query.append("       AND   xy.comp_no = x.comp_no                                                   ");
        query.append("       AND   xy.ptisslist_id = x.ptisslist_id                                         ");
        query.append("       AND   x.ptiss_status = 'C'                                                     ");
        query.append(this.getPartWhere(maWoPtHistCommonDTO, user));
        query.append("      )                                                                               ");
        query.append("WHERE 1=1                                                                             ");
        query.append("GROUP BY partId                                                                       ");

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    private String getPartWhere(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        if(maWoPtHistCommonDTO.getFilterEquipId() != null && !"".equals(maWoPtHistCommonDTO.getFilterEquipId()))
        {
            query.append("AND   x.wkor_id IN (SELECT                                    ");
            query.append("                          a.wkor_id                           ");
            query.append("                    FROM  TAWOEQUIP a                         ");
            query.append("                    WHERE 1=1                                 ");
            query.getLikeQuery("a.description", maWoPtHistCommonDTO.getFilterEquipId());
            query.append("                   )                                          ");
        }
        if(maWoPtHistCommonDTO.getFilterEquipDesc() != null && !"".equals(maWoPtHistCommonDTO.getFilterEquipDesc()))
        {
            query.append("AND   x.wkor_id IN (SELECT                                    ");
            query.append("                          a.wkor_id                           ");
            query.append("                    FROM  TAWOEQUIP a                         ");
            query.append("                    WHERE 1=1                                 ");
            query.append("                    AND   a.equip_id IN (SELECT               ");
            query.append("                                               aa.equip_id    ");
            query.append("                                         FROM  TAEQUIPMENT aa ");
            query.append("                                         WHERE 1=1            ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.getLikeQuery("aa.description", maWoPtHistCommonDTO.getFilterEquipDesc());
            query.append("                                        )                     ");
            query.append("                   )                                          ");
        }
        if(maWoPtHistCommonDTO.getFilterPartDesc() != null && !"".equals(maWoPtHistCommonDTO.getFilterPartDesc()))
        {
            query.append("AND   x.part_id IN (SELECT            ");
            query.append("                          b.part_id   ");
            query.append("                    FROM  TAPARTS b   ");
            query.append("                    WHERE 1=1         ");
            query.getAndQuery("b.comp_no", user.getCompNo());
            query.getLikeQuery("b.description", maWoPtHistCommonDTO.getFilterPartDesc());
            query.append("                   )                  ");
        }
        
        query.getAndDateQuery("x.issue_date", maWoPtHistCommonDTO.getFilterStartDate(), maWoPtHistCommonDTO.getFilterEndDate());
        
        return query.toString();
    }

    public int reqHdrPtBuy(String ptprlistId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
        
        query.append("INSERT INTO TAPTPRLIST (  ");
        query.append("    comp_no               ");
        query.append("    ,ptprlist_id          ");
        query.append("    ,ptprlist_no          ");
        query.append("    ,description          ");
        query.append("    ,ptprlist_status      ");
        query.append("    ,dept_id              ");
        query.append("    ,req_date             ");
        query.append("    ,user_id              ");
        query.append(") VALUES (                ");
        query.append("    ?                     ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append("    ,?                    ");
        query.append(")                         ");

        objects = new Object[] {
                user.getCompNo()
                ,ptprlistId
                ,ptprlistId
                ,"[" + DateUtil.getDate() + " 출고이력에서 구매요청]"
                ,"C"
                ,user.getDeptId()
                ,DateUtil.getDate()
                ,user.getUserId()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int reqDtlPtBuy(String ptprlistId, String partId, String issueQty, User user)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
        
        query.append("INSERT INTO TAPTPRITEM (                          ");
        query.append("    comp_no                                       ");
        query.append("    ,ptpritem_id                                  ");
        query.append("    ,ptprlist_id                                  ");
        query.append("    ,part_id                                      ");
        query.append("    ,description                                  ");
        query.append("    ,pt_size                                      ");
        query.append("    ,rec_qty                                      ");
        query.append("    ,currency                                     ");
        query.append(")                                                 ");
        query.append("SELECT                                            ");
        query.append("      ?                         AS comp_no        ");
        query.append("      ,sqaptpritem_id.NEXTVAL   AS ptpritem_id    ");
        query.append("      ,?                        AS ptprlist_id    ");
        query.append("      ,?                        AS part_id        ");
        query.append("      ,description              AS description    ");
        query.append("      ,pt_size                  AS pt_size        ");
        query.append("      ,?                        AS rec_qty        ");
        query.append("      ,'WON'                    AS currency       ");
        query.append("FROM  TAPARTS                                     ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   comp_no     = ?                             ");
        query.append("AND   part_id     = ?                             ");

        objects = new Object[] {
                user.getCompNo()
                ,ptprlistId
                ,partId
                ,issueQty
                ,user.getCompNo()
                ,partId
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
}
