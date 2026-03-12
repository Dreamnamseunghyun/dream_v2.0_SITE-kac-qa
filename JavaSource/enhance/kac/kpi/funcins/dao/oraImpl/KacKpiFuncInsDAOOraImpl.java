package enhance.kac.kpi.funcins.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.kpi.funcins.dao.KacKpiFuncInsDAO;
import enhance.kac.kpi.funcins.dto.KacKpiFuncInsDTO;

/**
 * 성능확인점검실적 DAO
 * @author  ghlee
 * @version $Id$
 * @since   1.0
 * @spring.bean id="kacKpiFuncInsDAOTarget"
 * @spring.txbn id="kacKpiFuncInsDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacKpiFuncInsDAOOraImpl extends BaseJdbcDaoSupportOra implements KacKpiFuncInsDAO
{

	public List findList(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        String[] dateArr = kacKpiFuncInsDTO.getDateArrStr().split(",");
        
        String fromDate = "".equals(kacKpiFuncInsDTO.getFilterFromDate())?"":kacKpiFuncInsDTO.getFilterFromDate()+"01";
        String toDate = "".equals(kacKpiFuncInsDTO.getFilterToDate())?"":kacKpiFuncInsDTO.getFilterToDate()+"31";
        
        query.append("WITH INSDATA AS(      ");
        query.append("SELECT                ");
        query.append("                     A.eqloc_id               ");
        query.append("                    ,substr(A.plan_date, 1, 6) AS insMonth                ");
        query.append("                    ,NVL(SUM(1), 0) AS planCnt                                ");
        query.append("                    ,NVL(SUM(DECODE(A.pmsched_status, 'C', 1, 0)), 0) AS compCnt              ");
        query.append("            FROM (                ");
        query.append("                    SELECT                ");
        query.append("                                z.eqloc_id                ");
        query.append("                                ,x.pmsched_status             ");
        query.append("                                ,x.plan_date              ");
        query.append("                    FROM   TAPMINSSCHED x                 ");
        query.append("                            INNER JOIN TAPMLST y                  ");
        query.append("                                ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                ");
        query.append("                            INNER JOIN TAEQUIPMENT z              ");
        query.append("                                ON x.comp_no = z.comp_no AND x.equip_id = z.equip_id              ");
        query.append("                    WHERE 1=1                                                                                 ");
        query.append("                    AND     x.comp_no = 100                                                           ");
        query.append("                    AND     NVL(y.ordinary_insp,'N') = 'N'                ");
        query.append("                    AND     NVL(x.is_eins,'N') != 'Y'             ");
        query.append("                    AND     NVL(y.work_kind, 'N') = 'FUNCINS' -- 성능확인점검       ");
        query.getAndDateQuery("x.plan_date", fromDate, toDate);
        query.append("                  ) A             ");
        query.append("            WHERE 1=1             ");
        query.append("            GROUP BY A.eqloc_id               ");
        query.append("                            ,substr(A.plan_date, 1, 6)                ");
        query.append(")     ");
        query.append("SELECT        ");
        query.append("    eqlocId       ");
        query.append("    ,fullDesc     ");
        for(int a=0; a<dateArr.length; a++) {
            query.append("    ,sum(decode(insMonth,'"+dateArr[a].replaceAll("-", "")+"',planCnt,0)) AS \""+dateArr[a]+"_planCnt\"       ");
            query.append("    ,sum(decode(insMonth,'"+dateArr[a].replaceAll("-", "")+"',compCnt,0)) AS \""+dateArr[a]+"_compCnt\"       ");
        }
        query.append("FROM (        ");
        query.append("    SELECT        ");
        query.append("        x.eqloc_id AS eqlocId     ");
        query.append("        ,x.p_eqloc_id AS pEqlocId     ");
        query.append("        ,x.description AS eqlocDesc       ");
        query.append("        ,x.full_desc AS fullDesc      ");
        query.append("        ,y.tmonth AS insMonth       ");
        query.append("        ,(SELECT NVL(SUM(planCnt),0)FROM INSDATA        ");
        query.append("          WHERE eqloc_id IN (SELECT eqloc_id                                  ");
        query.append("                             FROM TAEQLOC                                  ");
        query.append("                             WHERE comp_no = x.comp_no                 ");
        query.append("                             START WITH eqloc_id = x.eqloc_id                    ");
        query.append("                             CONNECT BY PRIOR eqloc_id = p_eqloc_id            ");
        query.append("                            )                                                 ");
        query.append("          AND insMonth = y.tmonth) AS planCnt          ");
        query.append("        ,(SELECT NVL(SUM(compCnt),0) FROM INSDATA        ");
        query.append("          WHERE eqloc_id IN (SELECT eqloc_id                                  ");
        query.append("                             FROM TAEQLOC                                  ");
        query.append("                             WHERE comp_no = x.comp_no                 ");
        query.append("                             START WITH eqloc_id = x.eqloc_id                    ");
        query.append("                             CONNECT BY PRIOR eqloc_id = p_eqloc_id            ");
        query.append("                            )                                                 ");
        query.append("          AND insMonth = y.tmonth) AS compCnt          ");
        query.append("    FROM (        ");
        query.append("                SELECT        ");
        query.append("                    x.comp_no     ");
        query.append("                    ,x.eqloc_id       ");
        query.append("                    ,x.p_eqloc_id     ");
        query.append("                    ,x.description        ");
        query.append("                    ,x.full_desc          ");
        query.append("                FROM TAEQLOC x        ");
        query.append("                WHERE  1 = 1                                      ");
        query.append(this.getWhere(kacKpiFuncInsDTO, user));
        query.append("            )  x      ");
        query.append("            LEFT OUTER JOIN TAMONTH y      ");
        query.append("            ON 1 = 1        ");
        query.getAndDateQuery("y.tmonth", kacKpiFuncInsDTO.getFilterFromDate(), kacKpiFuncInsDTO.getFilterToDate());
        query.append(") a       ");
        query.append("GROUP BY a.eqlocId, a.fullDesc        ");
        query.getOrderByQuery("a.fullDesc", kacKpiFuncInsDTO.getOrderBy(), kacKpiFuncInsDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString(kacKpiFuncInsDTO.getIsLoadMaxCount(), kacKpiFuncInsDTO.getFirstRow()));
    }
    
    /**
     * Filter 조건
     * @author  euna0207
     * @version $Id$
     * @since   1.0
     * 
     * @param kacKpiFuncInsDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.append("AND x.eqloc_lvl_type = 'L'    ");
        query.getEqLocLevelQuery("x.eqloc_id", kacKpiFuncInsDTO.getFilterEqLocId(), kacKpiFuncInsDTO.getFilterEqLocDesc(), user.getCompNo());

        return query.toString();
    }

	public String findTotalCount(KacKpiFuncInsDTO kacKpiFuncInsDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
		
        query.append("SELECT											");
		query.append("     COUNT(1)										");
		query.append("FROM   TAEQLOC x  		 		 			    ");
        query.append("WHERE  1 = 1		 		 		 		 		");
        query.append(this.getWhere(kacKpiFuncInsDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}