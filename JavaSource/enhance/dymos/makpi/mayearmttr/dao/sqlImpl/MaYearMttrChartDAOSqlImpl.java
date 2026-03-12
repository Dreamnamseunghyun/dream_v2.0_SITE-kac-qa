package enhance.dymos.makpi.mayearmttr.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mayearmttr.dao.MaYearMttrChartDAO;
import enhance.dymos.makpi.mayearmttr.dto.MaYearMttrChartDTO;

/**
 * 연간Mttr,Mtbf지표 DAO
 * @author  kim21017
 * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maYearMttrChartDAOTarget"
 * @spring.txbn id="maYearMttrChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaYearMttrChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaYearMttrChartDAO
{
    /**
     * line grid find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findLineList(MaYearMttrChartDTO maYearMttrChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = maYearMttrChartDTO.getUserLang();
        String yyyy = maYearMttrChartDTO.getFilterWrkDate();

        query.append("SELECT * FROM 												");
        query.append("(																");
        query.append("SELECT (SELECT description									");
        query.append("			FROM TAEQLOC										");
        query.append("			WHERE comp_no = x.comp_no							");
        query.append("			AND eqloc_id = x.eqloc_id)  eqLocDesc				");
        query.append("		,(SELECT key_name FROM TALANG WHERE key_no='mttrMin' AND lang='"+lang+"') TYPE");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"01' THEN x.mttr ELSE 0 END) mon1		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"02' THEN x.mttr ELSE 0 END) mon2		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"03' THEN x.mttr ELSE 0 END) mon3		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"04' THEN x.mttr ELSE 0 END) mon4		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"05' THEN x.mttr ELSE 0 END) mon5		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"06' THEN x.mttr ELSE 0 END) mon6		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"07' THEN x.mttr ELSE 0 END) mon7		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"08' THEN x.mttr ELSE 0 END) mon8		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"09' THEN x.mttr ELSE 0 END) mon9		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"10' THEN x.mttr ELSE 0 END) mon10		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"11' THEN x.mttr ELSE 0 END) mon11		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"12' THEN x.mttr ELSE 0 END) mon12		");
        query.append("	FROM TAKPIMLOCDN x											");
        query.append("	WHERE 1=1													");
        query.append(this.getWhere(maYearMttrChartDTO));
        query.append("	GROUP BY x.comp_no,x.eqloc_id								");
        query.append("UNION ALL														");
        query.append("SELECT (SELECT description									");
        query.append("			FROM TAEQLOC										");
        query.append("			WHERE comp_no = x.comp_no							");
        query.append("			AND eqloc_id = x.eqloc_id)  eqLocDesc				");
        query.append("		,(SELECT key_name FROM TALANG WHERE key_no='mtbfMin' AND lang='"+lang+"') TYPE");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"01' THEN x.mtbf ELSE 0 END) mon1		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"02' THEN x.mtbf ELSE 0 END) mon2		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"03' THEN x.mtbf ELSE 0 END) mon3		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"04' THEN x.mtbf ELSE 0 END) mon4		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"05' THEN x.mtbf ELSE 0 END) mon5		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"06' THEN x.mtbf ELSE 0 END) mon6		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"07' THEN x.mtbf ELSE 0 END) mon7		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"08' THEN x.mtbf ELSE 0 END) mon8		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"09' THEN x.mtbf ELSE 0 END) mon9		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"10' THEN x.mtbf ELSE 0 END) mon10		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"11' THEN x.mtbf ELSE 0 END) mon11		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"12' THEN x.mtbf ELSE 0 END) mon12		");
        query.append("	FROM TAKPIMLOCDN x											");
        query.append("	WHERE 1=1													");
        query.append(this.getWhere(maYearMttrChartDTO));
        query.append("	GROUP BY x.comp_no,x.eqloc_id								");
        query.append(") aa															");
        query.append("ORDER BY eqLocDesc, TYPE desc									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * mttr grid find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findMttrList(MaYearMttrChartDTO maYearMttrChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String yyyy = maYearMttrChartDTO.getFilterWrkDate();

        query.append("SELECT x.eqloc_id eqlocId,	(SELECT description				");
        query.append("			FROM TAEQLOC										");
        query.append("			WHERE comp_no = x.comp_no							");
        query.append("			AND eqloc_id = x.eqloc_id)  eqLocDesc				");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"01' THEN x.mttr ELSE 0 END) mon1		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"02' THEN x.mttr ELSE 0 END) mon2		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"03' THEN x.mttr ELSE 0 END) mon3		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"04' THEN x.mttr ELSE 0 END) mon4		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"05' THEN x.mttr ELSE 0 END) mon5		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"06' THEN x.mttr ELSE 0 END) mon6		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"07' THEN x.mttr ELSE 0 END) mon7		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"08' THEN x.mttr ELSE 0 END) mon8		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"09' THEN x.mttr ELSE 0 END) mon9		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"10' THEN x.mttr ELSE 0 END) mon10		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"11' THEN x.mttr ELSE 0 END) mon11		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"12' THEN x.mttr ELSE 0 END) mon12		");
        query.append("	FROM TAKPIMLOCDN x											");
        query.append("	WHERE 1=1													");
        query.append(this.getWhere(maYearMttrChartDTO));
        query.append("	GROUP BY x.comp_no,x.eqloc_id								");
        query.append("	ORDER BY x.eqloc_id											");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * mtbf grid find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findMtbfList(MaYearMttrChartDTO maYearMttrChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String yyyy = maYearMttrChartDTO.getFilterWrkDate();
        
        query.append("SELECT x.eqloc_id eqlocId,	(SELECT description				");
        query.append("			FROM TAEQLOC										");
        query.append("			WHERE comp_no = x.comp_no							");
        query.append("			AND eqloc_id = x.eqloc_id)  eqLocDesc				");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"01' THEN x.mtbf ELSE 0 END) mon1		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"02' THEN x.mtbf ELSE 0 END) mon2		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"03' THEN x.mtbf ELSE 0 END) mon3		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"04' THEN x.mtbf ELSE 0 END) mon4		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"05' THEN x.mtbf ELSE 0 END) mon5		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"06' THEN x.mtbf ELSE 0 END) mon6		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"07' THEN x.mtbf ELSE 0 END) mon7		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"08' THEN x.mtbf ELSE 0 END) mon8		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"09' THEN x.mtbf ELSE 0 END) mon9		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"10' THEN x.mtbf ELSE 0 END) mon10		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"11' THEN x.mtbf ELSE 0 END) mon11		");
        query.append("		,SUM(CASE x.yyyymm WHEN '"+yyyy+"12' THEN x.mtbf ELSE 0 END) mon12		");
        query.append("	FROM TAKPIMLOCDN x											");
        query.append("	WHERE 1=1													");
        query.append(this.getWhere(maYearMttrChartDTO));
        query.append("	GROUP BY x.comp_no,x.eqloc_id								");
        query.append("	ORDER BY x.eqloc_id											");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * mttr  find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findMttrChart(MaYearMttrChartDTO maYearMttrChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT x.tmonth, ISNULL(y.mttr,0) mttr 			");
        query.append("FROM TAMONTH x LEFT OUTER JOIN (					");
        query.append("		SELECT x.yyyymm, ISNULL(sum(x.mttr),0) mttr	");
        query.append("		FROM TAKPIMLOCDN x							");
        query.append("		WHERE 1=1									");
        query.getAndQuery("x.eqloc_id", maYearMttrChartDTO.getMttrEqLocId());
        query.append(this.getWhere(maYearMttrChartDTO));
        query.append("		GROUP BY x.yyyymm) y						");
        query.append("	ON x.tmonth = y.yyyymm							");
        query.append("WHERE 1=1						");
        query.getAndQuery("x.tyyyy", maYearMttrChartDTO.getFilterWrkDate());
        query.append("ORDER BY x.tmonth									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findMtbfChart(MaYearMttrChartDTO maYearMttrChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT x.tmonth, ISNULL(y.mtbf,0) mtbf 			");
        query.append("FROM TAMONTH x LEFT OUTER JOIN (					");
        query.append("		SELECT x.yyyymm, ISNULL(sum(x.mtbf),0) mtbf	");
        query.append("		FROM TAKPIMLOCDN x							");
        query.append("		WHERE 1=1									");
        query.getAndQuery("x.eqloc_id", maYearMttrChartDTO.getMtbfEqLocId());
        query.append(this.getWhere(maYearMttrChartDTO));
        query.append("		GROUP BY x.yyyymm) y						");
        query.append("	ON x.tmonth = y.yyyymm							");
        query.append("WHERE 1=1											");
        query.getAndQuery("x.tyyyy", maYearMttrChartDTO.getFilterWrkDate());
        query.append("ORDER BY x.tmonth									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaYearMttrChartDTO maYearMttrChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maYearMttrChartDTO.getCompNo());
        query.append("AND x.yyyymm like '"+maYearMttrChartDTO.getFilterWrkDate()+"__'");
       // 공장 
        query.getPlantCdQuery("x.plant", maYearMttrChartDTO.getFilterPlantId(), maYearMttrChartDTO.getFilterPlantDesc(), maYearMttrChartDTO.getCompNo());
        return query.toString();
    }
}