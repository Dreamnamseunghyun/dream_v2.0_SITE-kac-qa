package enhance.dymos.makpi.mayearmttr.dao.oraImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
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
public class MaYearMttrChartDAOOraImpl extends BaseJdbcDaoSupportOra implements MaYearMttrChartDAO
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
        QueryBuffer query = new QueryBuffer();
        String lang = maYearMttrChartDTO.getUserLang();
        String yyyy = maYearMttrChartDTO.getFilterWrkDate();

        query.append("SELECT * FROM 												");
        query.append("(																");
        query.append("SELECT (SELECT description									");
        query.append("			FROM TAEQLOC										");
        query.append("			WHERE comp_no = x.comp_no							");
        query.append("			AND eqloc_id = x.eqloc_id)  eqLocDesc				");
        query.append("		,(SELECT key_name FROM TALANG WHERE key_no='mttrMin' AND lang='"+lang+"') TYPE");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"01',x.mttr,0)) mon1		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"02',x.mttr,0)) mon2		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"03',x.mttr,0)) mon3		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"04',x.mttr,0)) mon4		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"05',x.mttr,0)) mon5		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"06',x.mttr,0)) mon6		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"07',x.mttr,0)) mon7		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"08',x.mttr,0)) mon8		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"09',x.mttr,0)) mon9		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"10',x.mttr,0)) mon10		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"11',x.mttr,0)) mon11		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"12',x.mttr,0)) mon12		");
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
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"01',x.mtbf,0)) mon1		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"02',x.mtbf,0)) mon2		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"03',x.mtbf,0)) mon3		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"04',x.mtbf,0)) mon4		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"05',x.mtbf,0)) mon5		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"06',x.mtbf,0)) mon6		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"07',x.mtbf,0)) mon7		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"08',x.mtbf,0)) mon8		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"09',x.mtbf,0)) mon9		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"10',x.mtbf,0)) mon10		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"11',x.mtbf,0)) mon11		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"12',x.mtbf,0)) mon12		");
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
        QueryBuffer query = new QueryBuffer();
        String yyyy = maYearMttrChartDTO.getFilterWrkDate();

        query.append("SELECT x.eqloc_id eqlocId,	(SELECT description				");
        query.append("			FROM TAEQLOC										");
        query.append("			WHERE comp_no = x.comp_no							");
        query.append("			AND eqloc_id = x.eqloc_id)  eqLocDesc				");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"01',x.mttr,0)) mon1		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"02',x.mttr,0)) mon2		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"03',x.mttr,0)) mon3		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"04',x.mttr,0)) mon4		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"05',x.mttr,0)) mon5		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"06',x.mttr,0)) mon6		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"07',x.mttr,0)) mon7		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"08',x.mttr,0)) mon8		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"09',x.mttr,0)) mon9		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"10',x.mttr,0)) mon10		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"11',x.mttr,0)) mon11		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"12',x.mttr,0)) mon12		");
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
        QueryBuffer query = new QueryBuffer();
        String yyyy = maYearMttrChartDTO.getFilterWrkDate();
        
        query.append("SELECT x.eqloc_id eqlocId,	(SELECT description				");
        query.append("			FROM TAEQLOC										");
        query.append("			WHERE comp_no = x.comp_no							");
        query.append("			AND eqloc_id = x.eqloc_id)  eqLocDesc				");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"01',x.mtbf,0)) mon1		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"02',x.mtbf,0)) mon2		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"03',x.mtbf,0)) mon3		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"04',x.mtbf,0)) mon4		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"05',x.mtbf,0)) mon5		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"06',x.mtbf,0)) mon6		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"07',x.mtbf,0)) mon7		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"08',x.mtbf,0)) mon8		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"09',x.mtbf,0)) mon9		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"10',x.mtbf,0)) mon10		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"11',x.mtbf,0)) mon11		");
        query.append("		,SUM(DECODE(x.yyyymm,'"+yyyy+"12',x.mtbf,0)) mon12		");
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
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT x.tmonth, NVL(y.mttr,0) mttr 				");
        query.append("FROM TAMONTH x,(									");
        query.append("		SELECT x.yyyymm, NVL(sum(x.mttr),0) mttr	");
        query.append("		FROM TAKPIMLOCDN x							");
        query.append("		WHERE 1=1									");
        query.getAndQuery("x.eqloc_id", maYearMttrChartDTO.getMttrEqLocId());
        query.append(this.getWhere(maYearMttrChartDTO));
        query.append("		GROUP BY x.yyyymm) y						");
        query.append("WHERE x.tmonth = y.yyyymm(+)						");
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
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT x.tmonth, NVL(y.mtbf,0) mtbf 				");
        query.append("FROM TAMONTH x,(									");
        query.append("		SELECT x.yyyymm, NVL(sum(x.mtbf),0) mtbf	");
        query.append("		FROM TAKPIMLOCDN x							");
        query.append("		WHERE 1=1									");
        query.getAndQuery("x.eqloc_id", maYearMttrChartDTO.getMtbfEqLocId());
        query.append(this.getWhere(maYearMttrChartDTO));
        query.append("		GROUP BY x.yyyymm) y						");
        query.append("WHERE x.tmonth = y.yyyymm(+)						");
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
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", maYearMttrChartDTO.getCompNo());
        query.append("AND x.yyyymm like '"+maYearMttrChartDTO.getFilterWrkDate()+"__'");
       // 공장 
        query.getPlantCdQuery("x.plant", maYearMttrChartDTO.getFilterPlantId(), maYearMttrChartDTO.getFilterPlantDesc(), maYearMttrChartDTO.getCompNo());
        return query.toString();
    }
}