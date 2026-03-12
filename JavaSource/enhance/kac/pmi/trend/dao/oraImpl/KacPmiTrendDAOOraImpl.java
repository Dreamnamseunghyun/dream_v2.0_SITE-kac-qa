package enhance.kac.pmi.trend.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.pmi.trend.dao.KacPmiTrendDAO;
import enhance.kac.pmi.trend.dto.KacPmiTrendDTO;

/**
 * 최근3개년점검결과추이 - DAO
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacPmiTrendDAOTarget"
 * @spring.txbn id="kacPmiTrendDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacPmiTrendDAOOraImpl extends BaseJdbcDaoSupportOra implements KacPmiTrendDAO
{
    public List findPmiTrendChart(KacPmiTrendDTO kacPmiTrendDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                    ");
        query.append("       x.pm_point_id                                      AS pmPointId    ");
        query.append("     , x.pm_id                                            AS pmId         ");
        query.append("     , x.check_point                                      AS checkPoint   ");
        query.append("      ,TO_CHAR(TO_DATE(y.wkor_date,'yyyymmdd'),'mm/dd')   AS wkorDate     ");
        query.append("     , z.result_value                                     AS resultvalue  ");
        query.append("  FROM TAPMPOINT x INNER JOIN TAPMINSLIST y                               ");
        query.append("                      ON x.comp_no = y.comp_no                            ");
        query.append("                     AND x.pm_id = y.pm_id                                ");
        query.append("                   INNER JOIN TAPMINSPOINT z                              ");
        query.append("                      ON x.comp_no = z.comp_no                            ");
        query.append("                     AND x.pm_point_id = z.pm_point_id                    ");
        query.append("                     AND y.pminslist_id = z.pminslist_id                  ");
        query.append("                   INNER JOIN TAPMEQUIP j                                 ");
        query.append("                      ON x.comp_no = j.comp_no                            ");
        query.append("                     AND x.pm_id = j.pm_id                                ");
        query.append("  WHERE 1 = 1                                                             ");
        query.append(getWhere(kacPmiTrendDTO, user));
                
        return getJdbcTemplate().queryForList(query.toString(kacPmiTrendDTO.getIsLoadMaxCount(), kacPmiTrendDTO.getFirstRow()));
    }
    
    private String getWhere(KacPmiTrendDTO kacPmiTrendDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("y.is_deleted", "N");
        
        query.getAndQuery("y.pmsched_status", "C");
        
        // Filter - 설비 ID, DESC
        query.getCodeLikeQuery("j.equip_id", "(SELECT a.description FROM TAEQUIPMENT a WHERE a.comp_no = x.comp_no AND a.equip_id = j.equip_id)", 
                kacPmiTrendDTO.getFilterEquipId(), kacPmiTrendDTO.getFilterEquipDesc());
        
        // Filter - 작업일자
        query.getAndDateQuery("y.wkor_date", kacPmiTrendDTO.getFilterFromDate(), kacPmiTrendDTO.getFilterToDate());
        
        // Filter - 성능확인점검작업
        query.append("  AND EXISTS (SELECT 1                        ");
        query.append("                FROM TAPMLST a                ");
        query.append("               WHERE a.comp_no = x.comp_no    ");
        query.append("                 AND a.pm_id = x.pm_id        ");
        query.getAndQuery("a.work_kind", "FUNCINS");
        query.append("              )                               ");
        
        // 설비 삭제 여부("N")
        query.append("  AND EXISTS (SELECT 1                        ");
        query.append("                FROM TAEQUIPMENT a            ");
        query.append("               WHERE a.comp_no = j.comp_no    ");
        query.append("                 AND a.equip_id = j.equip_id  ");
        query.getAndQuery("a.is_deleted", "N");
        query.append("              )                               ");
        
        // Filter - 점검형태(수치)
        query.getAndQuery("x.check_type", "VAL");
        
        return query.toString();
    }    
    
    public String findTotalCount(KacPmiTrendDTO kacPmiTrendDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("  FROM TAPMPOINT x INNER JOIN TAPMINSLIST y               ");
        query.append("                      ON x.comp_no = y.comp_no            ");
        query.append("                     AND x.pm_id = y.pm_id                ");
        query.append("                   INNER JOIN TAPMINSPOINT z              ");
        query.append("                      ON x.comp_no = z.comp_no            ");
        query.append("                     AND x.pm_point_id = z.pm_point_id    ");
        query.append("                     AND y.pminslist_id = z.pminslist_id  ");
        query.append("                   INNER JOIN TAPMEQUIP j                 ");
        query.append("                      ON x.comp_no = j.comp_no            ");
        query.append("                     AND x.pm_id = j.pm_id                ");
        query.append("  WHERE 1 = 1                                             ");
        query.append(getWhere(kacPmiTrendDTO, user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    @Override
    public List findLineXAxis(KacPmiTrendDTO kacPmiTrendDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                    ");
        query.append("       TO_CHAR(TO_DATE(x.wkor_date,'yyyymmdd'),'yyyy/mm/dd')   AS wkorDate");
        query.append("  FROM TAPMINSLIST x INNER JOIN TAPMEQUIP y                               ");
        query.append("                        ON x.comp_no = y.comp_no                          ");
        query.append("                       AND x.pm_id = y.pm_id                              ");
        query.append(" WHERE 1 = 1                                                              ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getCodeLikeQuery("y.equip_id", "(SELECT a.description FROM TAEQUIPMENT a WHERE a.comp_no = y.comp_no AND a.equip_id = y.equip_id)", 
                kacPmiTrendDTO.getFilterEquipId(), kacPmiTrendDTO.getFilterEquipDesc());
        query.getAndDateQuery("x.wkor_date", kacPmiTrendDTO.getFilterFromDate(), kacPmiTrendDTO.getFilterToDate());
        query.append("  AND EXISTS (SELECT 1                                                    ");
        query.append("                FROM TAPMLST a                                            ");
        query.append("               WHERE a.comp_no = x.comp_no                                ");
        query.append("                 AND a.pm_id = x.pm_id                                    ");
        query.getAndQuery("a.work_kind", "FUNCINS");
        query.append("              )                                                           ");
        query.append("  AND EXISTS (SELECT 1                                                    ");
        query.append("                FROM TAEQUIPMENT a                                        ");
        query.append("               WHERE a.comp_no = x.comp_no                                ");
        query.append("                 AND a.equip_id = y.equip_id                              ");
        query.getAndQuery("a.is_deleted", "N");
        query.append("              )                                                           ");
        query.getAndQuery("x.pmsched_status", "C");
        query.getAndQuery("x.is_deleted", "N");
        query.append(" GROUP BY x.wkor_date    ");
        query.append(" ORDER BY x.wkor_date  ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}