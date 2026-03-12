package enhance.dymos.makpi.mastck.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mastck.dao.MaStckChartDAO;
import enhance.dymos.makpi.mastck.dto.MaStckChartDTO;

/**
 * 재고지표 DAO
 * @author  kim21017
 * @version $Id: MaStckChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maStckChartDAOTarget"
 * @spring.txbn id="maStckChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaStckChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaStckChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaStckChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maStckChartDTO
     * @return List
     */
    public List findList(MaStckChartDTO maStckChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maStckChartDTO.getCompNo();
        String yyyy=maStckChartDTO.getFilterWrkDate().substring(0,4);
        String lang = maStckChartDTO.getUserLang();
        query.append("SELECT y.keyName type														");
        for (int i = 1; i <= 12; i++) {
        	String mm = "";
        	if(i<10) mm = "0"+i;
        	else mm = i+"";
        	
        	query.append(",CONVERT(MONEY, ISNULL( CASE y.keyNo									");
        	query.append("	WHEN 'stockTarget' THEN (SELECT SUM(stock_plan_amt)					");
            query.append("							   FROM TAPTMSTOCKPLAN x					");
            query.append("							  WHERE 1=1									");
            query.getAndQuery("comp_no", compNo);
            query.getAndQuery("yyyymm", yyyy+mm);
            query.getPlantCdQuery("plant", maStckChartDTO.getFilterPlantId(), maStckChartDTO.getFilterPlantDesc(),  maStckChartDTO.getCompNo());
        	query.getCodeLikeQuery("wcode_id", "(SELECT a.wname FROM  TAWAREHOUSE a WHERE a.wcode_id = x.wcode_id AND a.comp_no='"+compNo+"')", 
        			maStckChartDTO.getFilterWcodeId(), maStckChartDTO.getFilterWcodeDesc());
        	query.append(")																		");
        	query.append("	WHEN 'stockAmount' THEN (SELECT SUM(issue_tot_price)				");
        	query.append("							   FROM TAPTMONTHLYSTOCK  x					");
        	query.append("							  WHERE 1=1									");
        	query.getAndQuery("comp_no", compNo);
            query.getAndQuery("yyyymm", yyyy+mm);
        	query.append("AND wcode_id IN (SELECT wcode_id FROM TAWAREHOUSE WHERE 1=1			");
        	query.getAndQuery("comp_no", compNo);
            query.getPlantCdQuery("plant", maStckChartDTO.getFilterPlantId(), maStckChartDTO.getFilterPlantDesc(),maStckChartDTO.getCompNo());
        	query.append(")																		");
        	query.getCodeLikeQuery("wcode_id", "(SELECT a.wname FROM  TAWAREHOUSE a WHERE a.wcode_id = x.wcode_id AND a.comp_no='"+compNo+"')", 
        			maStckChartDTO.getFilterWcodeId(), maStckChartDTO.getFilterWcodeDesc());
        	query.append(")																		");
        	query.append("	WHEN 'totalStockAmount' THEN (SELECT SUM(result_tot_price)			");
        	query.append("									FROM TAPTMONTHLYSTOCK  x			");
        	query.append("								   WHERE 1=1							");
        	query.getAndQuery("comp_no", compNo);
            query.getAndQuery("yyyymm", yyyy+mm);
        	query.append("AND wcode_id IN (SELECT wcode_id FROM TAWAREHOUSE WHERE 1=1			");
        	query.getAndQuery("comp_no", compNo);
            query.getPlantCdQuery("plant", maStckChartDTO.getFilterPlantId(), maStckChartDTO.getFilterPlantDesc(), maStckChartDTO.getCompNo());
        	query.append(")																		");
        	query.getCodeLikeQuery("wcode_id", "(SELECT a.wname FROM  TAWAREHOUSE a WHERE a.wcode_id = x.wcode_id AND a.comp_no='"+compNo+"')", 
        			maStckChartDTO.getFilterWcodeId(), maStckChartDTO.getFilterWcodeDesc());
        	query.append(") ELSE '0' END, 0)) mon"+i);
		}
        query.append("FROM (SELECT key_name keyName     										");
        query.append(",key_no keyNo																");
        query.append("FROM TALANG 																");
        query.append("WHERE key_no in ('stockTarget','stockAmount','totalStockAmount')			");
        query.append("AND lang = '"+lang+"' ORDER BY lang_id ) y								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    /**
     * chart find
     * @author  kim21017
     * @version $Id: MaStckChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maStckChartDTO
     * @return List
     */
    public List findChart(MaStckChartDTO maStckChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maStckChartDTO.getCompNo();
        String yyyy=maStckChartDTO.getFilterWrkDate().substring(0,4);
        
        query.append("SELECT x.tmonth yyyymm												");
        query.append("		,(SELECT SUM(stock_plan_amt)									");
        query.append("		FROM TAPTMSTOCKPLAN a											");
        query.append("WHERE a.yyyymm = x.tmonth												");
        query.getAndQuery("comp_no", compNo);
        query.getPlantCdQuery("plant", maStckChartDTO.getFilterPlantId(), maStckChartDTO.getFilterPlantDesc(), maStckChartDTO.getCompNo());
    	query.getCodeLikeQuery("wcode_id", "(SELECT a.wname FROM  TAWAREHOUSE a WHERE a.wcode_id = x.wcode_id AND a.comp_no='"+compNo+"')", 
    			maStckChartDTO.getFilterWcodeId(), maStckChartDTO.getFilterWcodeDesc());
    	query.append(")								planAmt									");
        query.append(",(SELECT SUM(issue_tot_price)											");
    	query.append("	FROM TAPTMONTHLYSTOCK  b											");
    	query.append("WHERE b.yyyymm = x.tmonth												");
    	query.getAndQuery("comp_no", compNo);
    	query.append("AND wcode_id IN (SELECT wcode_id FROM TAWAREHOUSE WHERE 1=1			");
    	query.getAndQuery("comp_no", compNo);
        query.getPlantCdQuery("plant", maStckChartDTO.getFilterPlantId(), maStckChartDTO.getFilterPlantDesc(), maStckChartDTO.getCompNo());
    	query.append(")																		");
    	query.getCodeLikeQuery("wcode_id", "(SELECT a.wname FROM  TAWAREHOUSE a WHERE a.wcode_id = b.wcode_id AND a.comp_no='"+compNo+"')", 
    			maStckChartDTO.getFilterWcodeId(), maStckChartDTO.getFilterWcodeDesc());
    	query.append(")								stockAmt								");
    	query.append(",(SELECT SUM(result_tot_price)										");
    	query.append("	FROM TAPTMONTHLYSTOCK  b											");
    	query.append("WHERE b.yyyymm = x.tmonth												");
    	query.getAndQuery("comp_no", compNo);
    	query.append("AND wcode_id IN (SELECT wcode_id FROM TAWAREHOUSE WHERE 1=1			");
    	query.getAndQuery("comp_no", compNo);
        query.getPlantCdQuery("plant", maStckChartDTO.getFilterPlantId(), maStckChartDTO.getFilterPlantDesc(), maStckChartDTO.getCompNo());
    	query.append(")																		");
    	query.getCodeLikeQuery("wcode_id", "(SELECT a.wname FROM  TAWAREHOUSE a WHERE a.wcode_id = b.wcode_id AND a.comp_no='"+compNo+"')", 
    			maStckChartDTO.getFilterWcodeId(), maStckChartDTO.getFilterWcodeDesc());
    	query.append(")								totalAmt								");
        query.append("FROM TAMONTH x														");
        query.append("WHERE 1=1																");
        query.getAndQuery("x.tyyyy", yyyy);
        query.append("ORDER BY x.tmonth														");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
}