package dream.part.rpt.mawopthist.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.rpt.mawopthist.dao.MaWoPtHistDateListDAO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;

/**
 * 부품사용이력 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maWoPtHistDateListDAOTarget"
 * @spring.txbn id="maWoPtHistDateListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoPtHistDateListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoPtHistDateListDAO
{
    public List findList(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser)
    { 
        QueryBuffer query = new QueryBuffer();
       
        query.append("SELECT                                                                                ");
        query.append("      ''                      AS isDelCheck                                           ");
        query.append("      ,''                     AS seqNo                                                ");
        query.append("      ,partId                 AS partId                                               ");
        query.append("      ,issueDate              AS issueDate                                            ");
        query.append("      ,(SELECT                                                                        ");
        query.append("              aa.description                                                          ");
        query.append("        FROM  TAWORKORDER aa                                                          ");
        query.append("        WHERE 1=1                                                                     ");
        query.getAndQuery("aa.comp_no", loginUser.getCompNo());
        query.append("        AND   aa.wkor_id = wkorId                                                     ");
        query.append("      )                       AS wkorDesc                                             ");
        query.append("      ,(SELECT                                                                        ");
        query.append("              (SELECT                                                                 ");
        query.append("                     bb.full_desc                                                     ");
        query.append("               FROM  TAEQLOC bb                                                       ");
        query.append("               WHERE 1=1                                                              ");
        query.getAndQuery("bb.comp_no", loginUser.getCompNo());
        query.append("               AND   bb.eqloc_id = aa.eqloc_id                                        ");
        query.append("              ) AS eqlocDesc                                                          ");
        query.append("        FROM  TAWORKORDER aa                                                          ");
        query.append("        WHERE 1=1                                                                     ");
        query.getAndQuery("aa.comp_no", loginUser.getCompNo());
        query.append("        AND   aa.wkor_id = wkorId                                                     ");
        query.append("      )                       AS eqlocDesc                                            ");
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
        query.append("      ,NVL(issueQty, 0)       AS issueQty                                             ");
        query.append("      ,NVL(totPrice, 0)       AS totPrice                                             ");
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
        query.append("             ,x.wkor_id            AS wkorId                                          ");
        query.append("             ,x.issue_date         AS issueDate                                       ");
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
        query.append("             ,x.wkor_id            AS wkorId                                          ");
        query.append("             ,x.issue_date         AS issueDate                                       ");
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
        query.getAndQuery("partId", maWoPtHistCommonDTO.getPartId());
        
        query.getOrderByQuery("issueDate DESC", maWoPtHistCommonDTO.getOrderBy(), maWoPtHistCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maWoPtHistCommonDTO.getIsLoadMaxCount(),maWoPtHistCommonDTO.getFirstRow()));
    } 

    public String  findTotalCount(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                ");
        query.append("      COUNT(1)                                                                        ");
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
        query.append("             ,x.wkor_id            AS wkorId                                          ");
        query.append("             ,x.issue_date         AS issueDate                                       ");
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
        query.append("             ,x.wkor_id            AS wkorId                                          ");
        query.append("             ,x.issue_date         AS issueDate                                       ");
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
        query.getAndQuery("partId", maWoPtHistCommonDTO.getPartId());
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    private String getPartWhere(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        if(maWoPtHistCommonDTO.getEquipId() != null && !"".equals(maWoPtHistCommonDTO.getEquipId()))
        {
            query.append("AND   x.wkor_id IN (SELECT                                    ");
            query.append("                          a.wkor_id                           ");
            query.append("                    FROM  TAWOEQUIP a                         ");
            query.append("                    WHERE 1=1                                 ");
            query.getLikeQuery("a.description", maWoPtHistCommonDTO.getEquipId());
            query.append("                   )                                          ");
        }
        if(maWoPtHistCommonDTO.getEquipDesc() != null && !"".equals(maWoPtHistCommonDTO.getEquipDesc()))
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
            query.getLikeQuery("aa.description", maWoPtHistCommonDTO.getEquipDesc());
            query.append("                                        )                     ");
            query.append("                   )                                          ");
        }
        
        query.getAndDateQuery("x.issue_date", maWoPtHistCommonDTO.getStartDate(), maWoPtHistCommonDTO.getEndDate());
        
        return query.toString();
    }
}
