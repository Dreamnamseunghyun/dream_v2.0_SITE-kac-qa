package enhance.dymos.makpi.mabmdaily.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mabmdaily.dao.MaBmDailyChartDAO;
import enhance.dymos.makpi.mabmdaily.dto.MaBmDailyChartDTO;

/**
 * 일별 BD 지표 DAO
 * @author  kim21017
 * @version $Id: MaBmDailyChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maBmDailyChartDAOTarget"
 * @spring.txbn id="maBmDailyChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBmDailyChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaBmDailyChartDAO
{
    /**
     * type grid find
     * @author  kim21017
     * @version $Id: MaBmDailyChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyChartDTO
     * @return List
     */
    public List findTypeList(MaBmDailyChartDTO maBmDailyChartDTO)
    {
    	int monthdays = 0;
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT count(*) FROM TADAY WHERE 1=1		");
        query.getAndQuery("tmonth", maBmDailyChartDTO.getFilterYyyymm());
        monthdays = getJdbcTemplate().queryForInt(query.toString());
        
        String lang = maBmDailyChartDTO.getUserLang();
        String yyyymm = maBmDailyChartDTO.getFilterYyyymm();
        query = new QuerySqlBuffer();
        query.append("SELECT (SELECT description	");
        query.append("			FROM tAEQLOC a		");
        query.append("			WHERE a.comp_no = aa.comp_no	");
        query.append("			AND a.eqloc_id = aa.eqloc_id ) type");
        query.append("		,aa.type typeDesc			");
        query.append("		,aa.total total				");
        for (int i = 1; i <= monthdays; i++) {
        	String day = i+"";
			if(i<10) day = "0"+i;
			
			query.append(",aa.day"+day+"");
		}
        query.append("FROM (");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "planProductionTime");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
        query.append("		,x.comp_no,x.eqloc_id,'a' seq	");
        query.append("		,1440*(SELECT count(*)			");
        query.append("				FROM TADAY a			");
        query.append("				WHERE 1=1				");
        query.getAndQuery("a.tmonth", yyyymm);
        query.append("		) total							");
        for (int i = 1; i <= monthdays; i++) {
        	String day = i+"";
			if(i<10) day = "0"+i;
			
			query.append(",1440 day"+day+"");
		}
        query.append("FROM TAKPIDLOCDN x					");
        query.append("WHERE 1=1								");
        query.append(this.getWhere(maBmDailyChartDTO));
        query.append("GROUP BY x.comp_no,x.eqloc_id			");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "dnTimeMin");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
        query.append("		,x.comp_no,x.eqloc_id,'b' seq	");
        query.append(",ISNULL((SELECT sum(d_stoptime)			");
        query.append("		FROM TAKPIDLOCDN 				");
        query.append("		WHERE eqloc_id =x.eqloc_id		");
        query.append("		AND comp_no =x.comp_no");
        query.append("		AND wrk_date like '"+yyyymm+"__'),0) total");
        for (int i = 1; i <= monthdays; i++) {
        	String day = i+"";
			if(i<10) day = "0"+i;
			query.append(",ISNULL(SUM(CASE x.wrk_date WHEN '"+yyyymm+day+"' THEN x.d_stoptime ELSE 0 END),0) day"+day);
		}
        query.append("FROM TAKPIDLOCDN x					");
        query.append("WHERE 1=1								");
        query.append(this.getWhere(maBmDailyChartDTO));
        query.append("GROUP BY x.comp_no, x.eqloc_id		");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "bmCnt");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
        query.append("		,x.comp_no,x.eqloc_id,'c' seq	");
        query.append(",ISNULL((SELECT sum(d_stopfreq)			");
        query.append("		FROM TAKPIDLOCDN 				");
        query.append("		WHERE eqloc_id =x.eqloc_id		");
        query.append("		AND comp_no =x.comp_no");
        query.append("		AND wrk_date like '"+yyyymm+"__'),0) total");
        for (int i = 1; i <= monthdays; i++) {
        	String day = i+"";
			if(i<10) day = "0"+i;
			query.append(",ISNULL(SUM(CASE x.wrk_date WHEN '"+yyyymm+day+"' THEN x.d_stopfreq ELSE 0 END),0) day"+day);
		}
        query.append("FROM TAKPIDLOCDN x					");
        query.append("WHERE 1=1								");
        query.append(this.getWhere(maBmDailyChartDTO));
        query.append("GROUP BY x.comp_no,x.eqloc_id			");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "equipOperTime");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
        query.append("		,x.comp_no,x.eqloc_id,'d' seq	");
        query.append("		,1440*(SELECT count(*)			");
        query.append("				FROM TADAY a			");
        query.append("				WHERE 1=1				");
        query.getAndQuery("a.tmonth", yyyymm);
        query.append("				)	-					");
        query.append("		ISNULL((SELECT sum(d_stoptime)		");
        query.append("		FROM TAKPIDLOCDN 				");
        query.append("		WHERE eqloc_id =x.eqloc_id		");
        query.append("		AND comp_no =x.comp_no");
        query.append("		AND wrk_date like '"+yyyymm+"__'),0) total");
        for (int i = 1; i <= monthdays; i++) {
        	String day = i+"";
			if(i<10) day = "0"+i;
			query.append(",1440 - ISNULL(SUM(CASE x.wrk_date WHEN '"+yyyymm+day+"' THEN x.d_stoptime ELSE 0 END),0) day"+day);
		}
        query.append("FROM TAKPIDLOCDN x					");
        query.append("WHERE 1=1								");
        query.append(this.getWhere(maBmDailyChartDTO));
        query.append("GROUP BY x.comp_no,x.eqloc_id			");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "runRate");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
        query.append("		,x.comp_no,x.eqloc_id,'e' seq	");
        query.append("		,round(((1440*(SELECT count(*)	");
        query.append("				FROM TADAY a			");
        query.append("				WHERE 1=1				");
        query.getAndQuery("a.tmonth", yyyymm);
        query.append("				))	-					");
        query.append("		ISNULL((SELECT sum(d_stoptime)		");
        query.append("		FROM TAKPIDLOCDN 				");
        query.append("		WHERE eqloc_id =x.eqloc_id		");
        query.append("		AND comp_no =x.comp_no");
        query.append("		AND wrk_date like '"+yyyymm+"__'),0))	/	");
        query.append("		(1440*(SELECT count(*)			");
        query.append("				FROM TADAY a			");
        query.append("				WHERE 1=1				");
        query.getAndQuery("a.tmonth", yyyymm);
        query.append("				))	*	100,2) total	");
        for (int i = 1; i <= monthdays; i++) {
        	String day = i+"";
			if(i<10) day = "0"+i;
			query.append(",round((1440-ISNULL(sum(CASE x.wrk_date WHEN '"+yyyymm+day+"' THEN x.d_stoptime ELSE 0 END),0))/1440*100,2) day"+day);
		}
        query.append("FROM TAKPIDLOCDN x					");
        query.append("WHERE 1=1								");
        query.append(this.getWhere(maBmDailyChartDTO));
        query.append("GROUP BY x.comp_no,x.eqloc_id			");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "failureRate");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
        query.append("		,x.comp_no,x.eqloc_id,'f' seq	");
        query.append("		,round(ISNULL((SELECT sum(d_stoptime)");
        query.append("		FROM TAKPIDLOCDN 				");
        query.append("		WHERE eqloc_id =x.eqloc_id		");
        query.append("		AND comp_no =x.comp_no");
        query.append("		AND wrk_date like '"+yyyymm+"__'),0)	/	");
        query.append("		(1440*(SELECT count(*)			");
        query.append("				FROM TADAY a			");
        query.append("				WHERE 1=1				");
        query.getAndQuery("a.tmonth", yyyymm);
        query.append("				))	*	100,2) total	");
        for (int i = 1; i <= monthdays; i++) {
        	String day = i+"";
			if(i<10) day = "0"+i;
			query.append(",round(ISNULL(sum(CASE x.wrk_date WHEN '"+yyyymm+day+"' THEN x.d_stoptime ELSE 0 END),0)/1440*100,2) day"+day);
		}
        query.append("FROM TAKPIDLOCDN x					");
        query.append("WHERE 1=1								");
        query.append(this.getWhere(maBmDailyChartDTO));
        query.append("GROUP BY x.comp_no,x.eqloc_id) aa, 	");
        query.append("TAEQLOC y								");
        query.append("WHERE aa.comp_no = y.comp_no			");
        query.append("	AND aa.eqloc_id = y.eqloc_id		");
//        query.getAndQuery("y.is_lowest_lvl", "Y");
        query.getPlantCdQuery("y.plant", maBmDailyChartDTO.getFilterPlantId(), maBmDailyChartDTO.getFilterPlantDesc(), maBmDailyChartDTO.getCompNo());
        query.append("order by y.eqloc_id,aa.seq			");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaBmDailyChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaBmDailyChartDTO maBmDailyChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maBmDailyChartDTO.getCompNo());
        query.append("AND x.wrk_date like '"+maBmDailyChartDTO.getFilterYyyymm()+"__'");
       // 공장 
//        query.getPlantCdQuery("x.plant", maBmDailyChartDTO.getFilterPlantId(), maBmDailyChartDTO.getFilterPlantDesc(), maBmDailyChartDTO.getCompNo());
        
        return query.toString();
    }
}