package enhance.dymos.makpi.mabmdailyline.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mabmdailyline.dao.MaBmDailyLineChartDAO;
import enhance.dymos.makpi.mabmdailyline.dto.MaBmDailyLineChartDTO;

/**
 * 일별BD지표(라인별) DAO
 * @author  kim21017
 * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maBmDailyLineChartDAOTarget"
 * @spring.txbn id="maBmDailyLineChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBmDailyLineChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaBmDailyLineChartDAO
{
    /**
     * line grid find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return List
     */
    public List findLineList(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT x.eqloc_id eqLocId							");
        query.append("		,(SELECT description 						");
        query.append("			FROM TAEQLOC a							");
        query.append("			WHERE a.comp_no = x.comp_no				");
        query.append("			AND a.eqloc_id = x.eqloc_id) eqlocDesc	");
        query.append("		,x.ma_stoptime	dnTime						");
        query.append("		,x.ma_bd_rate failureRate					");
        query.append("		,x.mttr	mttr								");
        query.append("		,x.mtbf mtbf								");
        query.append("FROM TAKPIMLOCDN	x								");
        query.append("WHERE 1=1											");
        query.append(this.getWhere(maBmDailyLineChartDTO));
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * type grid find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return List
     */
    public List findTypeList(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {
    	int monthdays = 0;
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT count(*) FROM TADAY WHERE 1=1		");
        query.getAndQuery("tmonth", maBmDailyLineChartDTO.getFilterYyyymm());
        monthdays = getJdbcTemplate().queryForInt(query.toString());
        
        String lang = maBmDailyLineChartDTO.getUserLang();
        String yyyymm = maBmDailyLineChartDTO.getFilterYyyymm();
        query = new QuerySqlBuffer();
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "planProductionTime");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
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
        query.append(this.getWhere2(maBmDailyLineChartDTO));
        query.append("GROUP BY x.eqloc_id					");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "dnTimeMin");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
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
        query.append(this.getWhere2(maBmDailyLineChartDTO));
        query.append("GROUP BY x.comp_no, x.eqloc_id		");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "bmCnt");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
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
        query.append(this.getWhere2(maBmDailyLineChartDTO));
        query.append("GROUP BY x.comp_no,x.eqloc_id			");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "equipOperTime");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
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
        query.append(this.getWhere2(maBmDailyLineChartDTO));
        query.append("GROUP BY x.comp_no,x.eqloc_id			");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "runRate");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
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
        query.append(this.getWhere2(maBmDailyLineChartDTO));
        query.append("GROUP BY x.comp_no,x.eqloc_id			");
        query.append("UNION ALL								");
        query.append("SELECT (SELECT key_name				");
        query.append("			FROM TALANG	a				");
        query.append("			WHERE 1=1					");
        query.getAndQuery("a.key_type", "LABEL");
        query.getAndQuery("a.key_no", "failureRate");
        query.getAndQuery("a.lang", lang);
        query.append("		) type							");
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
        query.append(this.getWhere2(maBmDailyLineChartDTO));
        query.append("GROUP BY x.comp_no,x.eqloc_id			");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * top3 grid find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return List
     */
    public List findTopList(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String yyyymm = maBmDailyLineChartDTO.getFilterYyyymm();
        String compNo = maBmDailyLineChartDTO.getCompNo();
        String lang   = maBmDailyLineChartDTO.getUserLang();
        
        query.append("SELECT TOP 3 '' seqNo											");
        query.append(",x.wkor_date creDate											");
        query.append(",STUFF((SELECT ',' + b.description							");
        query.append("	FROM TAWOEQUIP a, TAEQUIPMENT b  							");
        query.append("	WHERE a.comp_no = b.comp_no 								");
        query.append("	AND a.equip_id = b.equip_id									");
        query.append("	AND a.wkor_id = x.wkor_id									");
        query.append("	AND a.comp_no = x.comp_no									");
        query.append("	FOR XML PATH('')), 1, 1, '')					AS equipDesc");
        query.append(",x.time														");
        query.append(",x.caCd														");
        query.append(",x.moCd														");
        query.append(",x.reCd														");
        query.append("	,dbo.SFAIDTODESC(x.dept_id,'','DEPT','"+compNo+"') manageDept	");
        query.append("FROM (SELECT (SELECT 											");
        query.append("       			(SELECT b.key_name							");
        query.append("            			FROM TALANG b							");
        query.append("            			WHERE  b.lang = '"+lang+"'				");
        query.append("            			AND aa.key_type = b.key_type			");
        query.append("            			AND aa.key_no = b.key_no)	description	");
        query.append("				   FROM TAFAILURE aa							");
        query.append("					WHERE aa.failure_id = y.ca_cd				");
        query.getAndQuery("aa.comp_no", compNo);
        query.getAndQuery("aa.fail_type", "CA");
        query.append("				) caCd											");
        query.append("		,(SELECT  (SELECT b.key_name							");
        query.append("            			FROM TALANG b							");
        query.append("            			WHERE  b.lang = '"+lang+"'				");
        query.append("            			AND aa.key_type = b.key_type			");
        query.append("            			AND aa.key_no = b.key_no)	description	");
        query.append("				   FROM TAFAILURE aa							");
        query.append("					WHERE aa.failure_id = y.mo_cd				");
        query.getAndQuery("aa.comp_no", compNo);
        query.getAndQuery("aa.fail_type", "MO");
        query.append("				) moCd											");
        query.append("		,(SELECT  (SELECT b.key_name							");
        query.append("            			FROM talang b							");
        query.append("            			WHERE  b.lang = '"+lang+"'				");
        query.append("            			AND aa.key_type = b.key_type			");
        query.append("            			AND aa.key_no = b.key_no)	description	");
        query.append("				   FROM TAFAILURE aa							");
        query.append("					WHERE aa.failure_id = y.re_cd				");
        query.getAndQuery("aa.comp_no", compNo);
        query.getAndQuery("aa.fail_type", "RE");
        query.append("				) reCd											");
        query.append("		, lndn_work_time time									");
        query.append("		,x.wkor_date wkor_date									");
        query.append("		,x.wkor_id wkor_id										");
        query.append("		,x.dept_id	dept_id										");
        query.append("		,x.comp_no	comp_no										");
        query.append("		FROM TAWORKORDER x, TAWOFAIL y							");
        query.append("		WHERE x.comp_no = y.comp_no								");
        query.append("		AND x.wkor_id = y.wkor_id								");
        query.getAndQuery("x.wo_type", "BM");
        query.getAndQuery("x.eqloc_id", maBmDailyLineChartDTO.getEqLocId());
        query.getAndQuery("SUBSTRING(x.wkor_date,1,6)", yyyymm);
        query.append("		order by ISNULL(y.lndn_work_time,0) desc				");
        query.append(")	x															");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * top3  find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return List
     */
    public List findTopChart(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        String yyyymm = maBmDailyLineChartDTO.getFilterYyyymm();
        String compNo = maBmDailyLineChartDTO.getCompNo();
        String lang   = maBmDailyLineChartDTO.getUserLang();
        
        query.append("SELECT TOP 3 * 												");
        query.append("FROM (SELECT ( SELECT (SELECT b.key_name						");
        query.append("            			FROM talang b							");
        query.append("            			WHERE  b.lang = '"+lang+"'				");
        query.append("            			AND aa.key_type = b.key_type			");
        query.append("            			AND aa.key_no = b.key_no)	description	");
        query.append("				   FROM TAFAILURE aa							");
        query.append("					WHERE aa.failure_id = y.ca_cd				");
        query.getAndQuery("aa.comp_no", compNo);
        query.getAndQuery("aa.fail_type", "CA");
        query.append("				) caCd											");
        query.append("			, lndn_work_time time								");
        query.append("		FROM TAWORKORDER x, TAWOFAIL y							");
        query.append("		WHERE x.comp_no = y.comp_no								");
        query.append("		AND x.wkor_id = y.wkor_id								");
        query.getAndQuery("x.wo_type", "BM");
        query.getAndQuery("x.eqloc_id", maBmDailyLineChartDTO.getEqLocId());
        query.getAndQuery("SUBSTRING(x.wkor_date,1,6)", yyyymm);
        query.append("		order by ISNULL(y.lndn_work_time,0) desc				");
        query.append(")																");
        query.append("union all														");
        query.append("SELECT 'Others' caCd, 										");
        query.append("		ISNULL(SUM(CASE 										");
        query.append("					   ROW_NUMBER() OVER (ORDER BY ISNULL(y.lndn_work_time,0))	");
        query.append("				   	WHEN 1 THEN 0 WHEN 2 THEN 0 WHEN 3 THEN 0	");
        query.append("				   	ELSE time END),0)							");
        query.append("FROM (SELECT lndn_work_time time								");
        query.append("		FROM TAWORKORDER x, TAWOFAIL y							");
        query.append("		WHERE x.comp_no = y.comp_no								");
        query.append("		AND x.wkor_id = y.wkor_id								");
        query.getAndQuery("x.wo_type", "BM");
        query.getAndQuery("x.eqloc_id", maBmDailyLineChartDTO.getEqLocId());
        query.getAndQuery("SUBSTRING(x.wkor_date,1,6)", yyyymm);
        query.append("		order by ISNULL(y.lndn_work_time,0) desc					");
        query.append(")																");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maBmDailyLineChartDTO.getCompNo());
        query.append("AND x.yyyymm like '"+maBmDailyLineChartDTO.getFilterYyyymm()+"'");
       // 공장 
        query.getPlantCdQuery("x.plant", maBmDailyLineChartDTO.getFilterPlantId(), maBmDailyLineChartDTO.getFilterPlantDesc(), maBmDailyLineChartDTO.getCompNo());
        return query.toString();
    }
    /**
     * Filter 조건2
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere2(MaBmDailyLineChartDTO maBmDailyLineChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maBmDailyLineChartDTO.getCompNo());
        query.append("AND x.wrk_date like '"+maBmDailyLineChartDTO.getFilterYyyymm()+"__'");
       // 공장 
        query.getPlantCdQuery("x.plant", maBmDailyLineChartDTO.getFilterPlantId(), maBmDailyLineChartDTO.getFilterPlantDesc(), maBmDailyLineChartDTO.getCompNo());
        //위치
        query.getAndQuery("x.eqloc_id", maBmDailyLineChartDTO.getEqLocId());
        
        return query.toString();
    }
}