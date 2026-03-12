package enhance.dymos.makpi.maiv.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.maiv.dao.MaIvChartDAO;
import enhance.dymos.makpi.maiv.dto.MaIvChartDTO;

/**
 * 투자지표 DAO
 * @author  kim21017
 * @version $Id: MaIvChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maIvChartDAOTarget"
 * @spring.txbn id="maIvChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaIvChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaIvChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaIvChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maIvChartDTO
     * @return List
     */
    public List findList(MaIvChartDTO maIvChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String yyyy=maIvChartDTO.getFilterWrkDate().substring(0,4);
        String lang = maIvChartDTO.getUserLang();
        query.append("SELECT x.eqloc_id lineId,x.plant plant, x.description LINE, y.keyName GUBUN		");
        for (int i = 1; i <= 12; i++) {
        	String mm = "";
        	if(i<10) mm = "0"+i;
        	else mm = i+"";
        	
        	query.append(",ISNULL((SELECT CASE y.keyNo 						");
        	query.append("				  	WHEN 'target' THEN CONVERT(MONEY, a.pvalue) 	");
        	query.append("					WHEN 'result' THEN CONVERT(MONEY, a.avalue) END	");
            query.append("			 FROM TAMTLNPOINT a						");
            query.append("			WHERE 1=1								");
            query.append("			  AND   MTLNPOINT = 'INVEST'			");
            query.append(this.getWhere(maIvChartDTO));
            query.getAndQuery("a.yyyymm", yyyy+mm);
            query.append("			  AND a.eqloc_id = x.eqloc_id)			");
            query.append("		,0) mon"+i);
		}
        
        query.append("FROM TAEQLOC x, (select key_name keyName		");
        query.append(",key_no keyNo									");
        query.append("FROM TALANG 									");
        query.append("WHERE key_no in ('target','result')			");
        query.append("AND lang = '"+lang+"') y						");
        query.append("where 1=1										");
        query.append("     and x.is_use = 'Y'							");
        query.append("     and x.is_kpi = 'Y'							");
        query.getAndQuery("x.comp_no", maIvChartDTO.getCompNo());
        query.getAndQuery(" x.plant", maIvChartDTO.getFilterPlantId());
        query.append("order by x.eqloc_id, y.keyNo   				");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * detail grid find
     * @author  kim21017
     * @version $Id: MaIvChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maIvChartDTO
     * @return List
     */
    public List findDetailList(MaIvChartDTO maIvChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maIvChartDTO.getCompNo();
        
        query.append("SELECT																		");
        query.append("		STUFF((SELECT ',' + (SELECT x.description FROM TAEQLOC x WHERE x.comp_no=tw.comp_no AND x.eqloc_id = te.eqloc_id)								");
        query.append("			FROM TAWOEQUIP tw, TAEQUIPMENT te									");
        query.append("			WHERE tw.comp_no = te.comp_no										");
        query.append("				AND tw.equip_id = te.equip_id									");
        query.append("				AND tw.wkor_id = a.wkor_id										");
        query.append("				AND tw.comp_no = a.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '')	 					AS line,		");
        query.getDate("a.wkor_date", "woDate,");
        query.append("		a.description woDesc,													");
        query.append("		CONVERT(MONEY, a.tot_amt) woAmount,										");
        query.append("		a.perform remark														");
        query.append("FROM TAWORKORDER a, TAPMLST b													");
        query.append("WHERE a.comp_no = b.comp_no													");
        query.append("AND   a.pm_id = b.pm_id														");
        query.getAndQuery("a.comp_no", compNo);
        query.getAndQuery("a.wo_type", "IV");
        query.append("AND a.wkor_date like '"+maIvChartDTO.getFilterWrkDate()+"__'					");
        query.append("AND a.wkor_id IN (															");
        query.append("		SELECT wkor_id															");
        query.append("		FROM tAWOEQUIP															");
        query.append("		WHERE comp_no = '"+compNo+"' AND equip_id IN (select equip_id FROM tAEQUIPMENT						");
        query.append("			WHERE comp_no = '"+compNo+"' AND eqloc_id in (select eqloc_id FROM TAEQLOC						");
        query.append("				WHERE comp_no = '"+compNo+"'																");
        query.getPlantCdQuery("plant", maIvChartDTO.getFilterPlantId(), maIvChartDTO.getFilterPlantDesc(), maIvChartDTO.getCompNo());
        query.append(")))																			");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * chart find
     * @author  kim21017
     * @version $Id: MaIvChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maIvChartDTO
     * @return List
     */
    public List findChart(MaIvChartDTO maIvChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maIvChartDTO.getCompNo();
        String eqlocId = maIvChartDTO.getClickedLineId();
        String plant = maIvChartDTO.getClickedPlantId();
        String yyyy=maIvChartDTO.getFilterWrkDate().substring(0,4);
        
        query.append("SELECT x.tmonth yyyymm							");
        query.append("		,ISNULL((SELECT PVALUE FROM TAMTLNPOINT		");
        query.append("			WHERE yyyymm = x.tmonth					");
        query.getAndQuery("MTLNPOINT", "INVEST");
        query.getAndQuery("eqloc_id", eqlocId);
        query.getAndQuery("comp_no", compNo);
        query.getAndQuery("plant", plant);
        query.append("			),0) pvalue								");
        query.append("		,ISNULL((SELECT AVALUE FROM TAMTLNPOINT		");
        query.append("			WHERE yyyymm = x.tmonth					");
        query.getAndQuery("eqloc_id", eqlocId);
        query.getAndQuery("MTLNPOINT", "INVEST");
        query.getAndQuery("comp_no", compNo);
        query.getAndQuery("plant", plant);
        query.append("			),0) avalue								");
        query.append("FROM TAMONTH x									");
        query.append("WHERE 1=1											");
        query.getAndQuery("x.tyyyy", yyyy);
        query.append("ORDER BY x.tmonth									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건1
     * @author  kim21017
     * @version $Id: MaIvChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maIvChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaIvChartDTO maIvChartDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("a.comp_no", maIvChartDTO.getCompNo());
       // 공장 
        query.getPlantCdQuery("a.plant", maIvChartDTO.getFilterPlantId(), maIvChartDTO.getFilterPlantDesc(), maIvChartDTO.getCompNo());
        return query.toString();
    }
}