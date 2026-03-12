package dream.part.rpt.mawopthist.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.part.rpt.mawopthist.dao.MaWoPtHistDetailDAO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.dto.MaWoPtHistDetailDTO;

/**
 * 자격증관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maWoPtHistDetailDAOTarget"
 * @spring.txbn id="maWoPtHistDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoPtHistDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoPtHistDetailDAO
{
    public MaWoPtHistDetailDTO findDetail(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT                                                                                ");
        query.append("      partId                  AS partId                                               ");
        query.append("      ,(SELECT                                                                        ");
        query.append("              a.part_no                                                               ");
        query.append("        FROM  TAPARTS a                                                               ");
        query.append("        WHERE 1=1                                                                     ");
        query.getAndQuery("a.comp_no", compNo);
        query.append("        AND   a.part_id = partId                                                      ");
        query.append("      )                       AS partNo                                               ");
        query.append("      ,(SELECT                                                                        ");
        query.append("              a.description                                                           ");
        query.append("        FROM  TAPARTS a                                                               ");
        query.append("        WHERE 1=1                                                                     ");
        query.getAndQuery("a.comp_no", compNo);
        query.append("        AND   a.part_id = partId                                                      ");
        query.append("      )                       AS partDesc                                             ");
        query.append("      ,(SELECT                                                                        ");
        query.append("              a.description                                                           ");
        query.append("        FROM  TAPARTS a                                                               ");
        query.append("        WHERE 1=1                                                                     ");
        query.getAndQuery("a.comp_no", compNo);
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
        query.getAndDateQuery("x.issue_date", maWoPtHistCommonDTO.getFilterStartDate(), maWoPtHistCommonDTO.getFilterEndDate());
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
        query.getAndDateQuery("x.issue_date", maWoPtHistCommonDTO.getFilterStartDate(), maWoPtHistCommonDTO.getFilterEndDate());
        query.append("      )                                                                               ");
        query.append("WHERE 1=1                                                                             ");
        query.getAndQuery("partId", maWoPtHistCommonDTO.getPartId());
        query.append("GROUP BY partId                                                                       ");
        
        MaWoPtHistDetailDTO maWoPtHistDetailDTO = 
                (MaWoPtHistDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaWoPtHistDetailDTO()));
        
        return maWoPtHistDetailDTO;
    }
}
