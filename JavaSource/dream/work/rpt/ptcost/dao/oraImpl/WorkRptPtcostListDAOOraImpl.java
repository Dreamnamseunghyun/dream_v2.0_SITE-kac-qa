package dream.work.rpt.ptcost.dao.oraImpl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.work.rpt.ptcost.dao.WorkRptPtcostListDAO;
import dream.work.rpt.ptcost.dto.WorkRptPtcostListDTO;

/**
 * 설비작업현황 DAO
 * @author  kim21017
 * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workRptPtcostListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkRptPtcostListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkRptPtcostListDAO
{
    /**
     * wo grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workRptPtcostListDTO
     * @return List
     */
    public List findWoList(WorkRptPtcostListDTO workRptPtcostListDTO)
    {
        QueryBuffer query = new QueryBuffer();

//        String pmTypeKeyNo	   = "";
//        String pmTypeKoDesc	   = "";
//        String pmTypeDesc	   = "";
        String pmSchedStatus   = "";
        String pmSchedKoStatus = "";
        String lang = workRptPtcostListDTO.getUserLang();
        String[] dateArr = workRptPtcostListDTO.getDateArrStr().split(",");
        
        query.append("SELECT '' a, '전체[All]' b FROM DUAL						");
        query.append("UNION ALL													");
        query.append("SELECT * FROM (											");
        query.append("SELECT cdsysd_no,											");
        query.append("       nvl((select aa.key_name							");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+lang+"'						");
        query.append("            and x.key_type = aa.key_type					");
        query.append("            and x.key_no = aa.key_no), x.description)		");
        query.append("       description										");
        query.append("FROM TACDSYSD	x											");
        query.append("WHERE is_use='Y' AND list_type='WO_TYPE'					");
        query.append("ORDER BY ord_no)											");
        
        String[][] list1 = QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString()));
        
        List list = this.getLang("'all','pm','replacement','repair','refueling','clean','calibration','plan','result','completeRate'", lang);
        HashMap<Object, Object> map1 = new HashMap();
        for (Iterator it = list.iterator(); it.hasNext();)
        {
            try
            {
                Map map = (Map) it.next();
                map1.put(map.get("KEY_NO"), map.get("KEY_NAME"));
            }
            catch (Exception ignored)
            {}
        }
        
        query = new QueryBuffer();
        
        for (int i = 0; i < list1.length; i++) {
//        	switch (i) {
//    		case 0: pmTypeKeyNo="all";			pmTypeKoDesc = (String) map1.get(pmTypeKeyNo); 							break;
//    		case 1: pmTypeKeyNo="pm"; 			pmTypeKoDesc = (String) map1.get(pmTypeKeyNo);	pmTypeDesc = "INS";		break;
//    		case 2: pmTypeKeyNo="replacement"; 	pmTypeKoDesc = (String) map1.get(pmTypeKeyNo);	pmTypeDesc = "RPL";		break;
//    		case 3: pmTypeKeyNo="repair"; 		pmTypeKoDesc = (String) map1.get(pmTypeKeyNo);	pmTypeDesc = "RPR";		break;
//    		case 4: pmTypeKeyNo="refueling"; 	pmTypeKoDesc = (String) map1.get(pmTypeKeyNo);	pmTypeDesc = "OIL";		break;
//    		case 5: pmTypeKeyNo="clean"; 		pmTypeKoDesc = (String) map1.get(pmTypeKeyNo);	pmTypeDesc = "CLN";		break;
//    		case 6: pmTypeKeyNo="calibration"; 	pmTypeKoDesc = (String) map1.get(pmTypeKeyNo);	pmTypeDesc = "CLB";		break;
//    		}
        	//계획,실적,완료율
        	for (int j = 0; j < 3; j++) {
        		
        		//전체일때만 완료율표시(전체가 아니면 완료율을 표시하지않는다.)
        		if(i>0&&j==2) continue;
        		
        		if(i==0&&j==0){
        		}else{
        			query.append("UNION ALL												");
        		}
        		
        		switch (j) {
        		case 0: pmSchedStatus="plan"; 		  pmSchedKoStatus = (String) map1.get(pmSchedStatus);	break;
        		case 1: pmSchedStatus="result"; 	  pmSchedKoStatus = (String)map1.get(pmSchedStatus);	break;
        		case 2: pmSchedStatus="completeRate"; pmSchedKoStatus = (String)map1.get(pmSchedStatus); 	break;
        		}
        		
        		query.append("SELECT																		");
                query.append("		'"+list1[i][0]+"'		AS PMTYPEDESC									");
                query.append("		,'"+pmSchedStatus+"'	AS PMSTATUS										");
                query.append("		,'"+list1[i][1]+"'		AS PMTYPE");
                query.append("		,'"+pmSchedKoStatus+"'	AS PMSCHEDSTATUS");
                for (int k = 1; k < dateArr.length; k++) {
                	switch (j) {
            		case 0: 
            			query.append(",NVL(SUM(DECODE(startDate,'"+CommonUtil.convertDate(dateArr[k])+"',1)),0) AS \""+dateArr[k]+"\" ");
            			break;
            		case 1: 
            			query.append(",NVL(SUM(DECODE(startDate||woStatus,'"+CommonUtil.convertDate(dateArr[k])+"C',1)),0) AS \""+dateArr[k]+"\" ");
            			break;
            		case 2: 
            			query.append(",ROUND(NVL(SUM(DECODE(startDate||woStatus,'"+CommonUtil.convertDate(dateArr[k])+"C',1))/SUM(DECODE(startDate,'"+CommonUtil.convertDate(dateArr[k])+"',1))*100,0),3) AS \""+dateArr[k]+"\" ");
            			break;
            		}
        		}
                query.append("FROM 														");
                query.append("(															");
                query.append("	SELECT x.wkor_date startDate							");
                query.append("			,x.wo_status woStatus							");
                query.append("	FROM TAWORKORDER x										");
                query.append("	WHERE 1=1												");
                //wo_type구분
                if(i>0){
                	query.append("AND x.wo_type = '"+list1[i][0]+"'							");
                }
                query.append(this.getWhere(workRptPtcostListDTO,"x.wkor_date"));
                query.append(")															");
			}
		}
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * pm grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workRptPtcostListDTO
     * @return List
     */
    public List findPmList(WorkRptPtcostListDTO workRptPtcostListDTO)
    {
        QueryBuffer query = new QueryBuffer();

//        String pmTypeKeyNo	   = "";
//        String pmTypeKoDesc	   = "";
//        String pmTypeDesc	   = "";
        String pmSchedStatus   = "";
        String pmSchedKoStatus = "";
        String lang = workRptPtcostListDTO.getUserLang();
        String[] dateArr = workRptPtcostListDTO.getDateArrStr().split(",");

        query.append("SELECT '' a, '전체[All]' b FROM DUAL						");
        query.append("UNION ALL													");
        query.append("SELECT * FROM (											");
        query.append("SELECT cdsysd_no,											");
        query.append("       nvl((select aa.key_name							");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+lang+"'						");
        query.append("            and x.key_type = aa.key_type					");
        query.append("            and x.key_no = aa.key_no), x.description)		");
        query.append("       description										");
        query.append("FROM TACDSYSD	x											");
        query.append("WHERE is_use='Y' AND ( list_type='PMI_TYPE' OR list_type='PMW_TYPE' )	");
        query.append("ORDER BY ord_no)											");
        
        String[][] list1 = QueryBuffer.toStringArray(getJdbcTemplate().queryForList(query.toString()));
        
        List list = this.getLang("'plan','result','completeRate'", lang);
        HashMap<Object, Object> map1 = new HashMap();
        for (Iterator it = list.iterator(); it.hasNext();)
        {
            try
            {
                Map map = (Map) it.next();
                map1.put(map.get("KEY_NO"), map.get("KEY_NAME"));
            }
            catch (Exception ignored)
            {}
        }
        
        query = new QueryBuffer();
        //전체,점검,교체,수리,주유,청소,교정
        for (int i = 0; i < list1.length; i++) {
        	//계획,실적,완료율
        	for (int j = 0; j < 3; j++) {
        		
        		//전체일때만 완료율표시(전체가 아니면 완료율을 표시하지않는다.)
        		if(i>0&&j==2) continue;
        		if(i==0&&j==0){
        		}else{
        			query.append("UNION ALL												");
        		}
        		
        		switch (j) {
        		case 0: pmSchedStatus="plan"; 		  pmSchedKoStatus = (String) map1.get(pmSchedStatus);	break;
        		case 1: pmSchedStatus="result"; 	  pmSchedKoStatus = (String) map1.get(pmSchedStatus);	break;
        		case 2: pmSchedStatus="completeRate"; pmSchedKoStatus = (String) map1.get(pmSchedStatus); 	break;
        		}
        		
        		query.append("SELECT													");
                query.append("		'"+list1[i][0]+"'		AS PMTYPEDESC				");
                query.append("		,'"+pmSchedStatus+"'	AS PMSTATUS					");
                query.append("		,'"+list1[i][1]+"'		AS PMTYPE					");
                query.append("		,'"+pmSchedKoStatus+"'	AS PMSCHEDSTATUS			");
                for (int k = 1; k < dateArr.length; k++) {
                	switch (j) {
            		case 0: 
            			query.append(",NVL(SUM(DECODE(startDate,'"+CommonUtil.convertDate(dateArr[k])+"',1)),0) AS \""+dateArr[k]+"\" ");
            			break;
            		case 1: 
            			query.append(",NVL(SUM(DECODE(startDate||woStatus,'"+CommonUtil.convertDate(dateArr[k])+"C',1)),0) AS \""+dateArr[k]+"\" ");
            			break;
            		case 2: 
            			query.append(",ROUND(NVL(SUM(DECODE(startDate||woStatus,'"+CommonUtil.convertDate(dateArr[k])+"C',1))/SUM(DECODE(startDate,'"+CommonUtil.convertDate(dateArr[k])+"',1))*100,0),3) AS \""+dateArr[k]+"\" ");
            			break;
            		}
        		}
                query.append("FROM 														");
                query.append("(															");
                query.append("	SELECT x.wkor_date startDate							");
                query.append("			,x.wo_status woStatus							");
                query.append("	FROM TAWORKORDER x										");
                query.append("	WHERE 1=1												");
                query.append("	  AND substr(x.wo_type,0,2) = 'PM'						");
                //pm_type구분
                if(i>0){
                	query.append("AND x.pm_type = '"+list1[i][0]+"'							");
                }
                query.append(this.getWhere(workRptPtcostListDTO,"x.wkor_date"));
                query.append(")															");
			}
		}
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * pt grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workRptPtcostListDTO
     * @return List
     */
    public List findPtList(WorkRptPtcostListDTO workRptPtcostListDTO)
    {
        QueryBuffer query = new QueryBuffer();

        String ptRecKoDesc	   = "비용";
        String ptTypeKeyNo	   = "";
        String ptTypeKoDesc	   = "";
        String cntAmtCode	   = "";
        String cntAmtKoDesc    = "";
        String lang = workRptPtcostListDTO.getUserLang();
        String[] dateArr = workRptPtcostListDTO.getDateArrStr().split(",");
        
        List list = this.getLang("'use','buy','repair','total','cnt','amt'", lang);
        HashMap<Object, Object> map1 = new HashMap();
        for (Iterator it = list.iterator(); it.hasNext();)
        {
            try
            {
                Map map = (Map) it.next();
                map1.put(map.get("KEY_NO"), map.get("KEY_NAME"));
            }
            catch (Exception ignored)
            {}
        }
        
        //구매,수리,합계
        for (int i = 0; i < 4; i++) {
        	switch (i) {
        	case 0: ptTypeKeyNo="use";      ptTypeKoDesc = (String) map1.get(ptTypeKeyNo);		break;
    		case 1: ptTypeKeyNo="buy"; 		  ptTypeKoDesc = (String) map1.get(ptTypeKeyNo);		break;
    		case 2: ptTypeKeyNo="repair"; 	  ptTypeKoDesc = (String) map1.get(ptTypeKeyNo);		break;
    		case 3: ptTypeKeyNo="total"; 	  ptTypeKoDesc = (String) map1.get(ptTypeKeyNo);		break;
    		}
        	//건, 금액
        	for (int j = 0; j < 2; j++) {
        		if(i==0&&j==0){
        		}else{
        			query.append("UNION ALL													");
        		}
        		
        		switch (j) {
        		case 0: cntAmtCode="cnt"; 		  cntAmtKoDesc = (String) map1.get(cntAmtCode);		break;
        		case 1: cntAmtCode="amt"; 		  cntAmtKoDesc = (String) map1.get(cntAmtCode);		break;
        		}
        		
        		query.append("SELECT									");
        		query.append("		'"+ptTypeKeyNo+"'   AS TYPE			");
                query.append("		,'"+ptRecKoDesc+"'  AS PTREC		");
                query.append("		,'"+ptTypeKoDesc+"' AS PTTYPE		");
                query.append("		,'"+cntAmtKoDesc+"' AS PTCNT		");
                for (int k = 1; k < dateArr.length; k++) {
                	switch (i) {
                	case 0: 
            			if(j==0)
            				query.append(",NVL(SUM(DECODE(issueDate,'"+CommonUtil.convertDate(dateArr[k])+"',issueQty)),0) AS \""+dateArr[k]+"\" ");
            			else if(j==1)
            				query.append(",NVL(SUM(DECODE(issueDate,'"+CommonUtil.convertDate(dateArr[k])+"',totPrice)),0) AS \""+dateArr[k]+"\" ");
            			
            			break;
            		case 1: 
            			if(j==0)
            				query.append(",NVL(SUM(DECODE(poDate,'"+CommonUtil.convertDate(dateArr[k])+"',recQty)),0) AS \""+dateArr[k]+"\" ");
            			else if(j==1)
            				query.append(",NVL(SUM(DECODE(poDate,'"+CommonUtil.convertDate(dateArr[k])+"',totPrice)),0) AS \""+dateArr[k]+"\" ");
            			
            			break;
            		case 2: 
            			if(j==0)
            				query.append(",NVL(SUM(DECODE(repairDate,'"+CommonUtil.convertDate(dateArr[k])+"',repairQty)),0) AS \""+dateArr[k]+"\" ");
            			else if(j==1)
            				query.append(",NVL(SUM(DECODE(repairDate,'"+CommonUtil.convertDate(dateArr[k])+"',totPrice)),0) AS \""+dateArr[k]+"\" ");
            			
            			break;
            		case 3: 
            			if(j==0)
            				query.append(",NVL(SUM(DECODE(issueDate,'"+CommonUtil.convertDate(dateArr[k])+"',issueQty)),0) AS \""+dateArr[k]+"\" ");
            			else if(j==1)
            				query.append(",NVL(SUM(DECODE(issueDate,'"+CommonUtil.convertDate(dateArr[k])+"',totPrice)),0) AS \""+dateArr[k]+"\" ");
            			
            			break;
            		}
        		}
                
                switch (i) {
                case 0:
                	query.append("FROM                                                             		");
                	query.append("(                                                                		");
                	query.append("SELECT                                                                                		");
                	query.append("      issueDate            issueDate                                   		");
                	query.append("      ,issueQty             AS issueQty                                               		");
                	query.append("      ,totPrice             AS totPrice            		");
                	query.append("FROM  (SELECT                                                                         		");
                	query.append("             (SELECT                                                                  		");
                	query.append("                    A.description                                                     		");
                	query.append("              FROM  TAPARTS A                                                         		");
                	query.append("              WHERE 1=1                                                               		");
                	query.append("              AND   A.comp_no = x.comp_no                                             		");
                	query.append("              AND   A.part_id = x.part_id                                             		");
                	query.append("             )                     AS partDesc                                        		");
                	query.append("             ,x.part_id            AS partId                                          		");
                	query.append("             ,x.issue_qty          AS issueQty                                        		");
                	query.append("             ,((NVL(x.issue_qty, 0) - NVL((SELECT                                     		");
                	query.append("                                                 COUNT(1)                             		");
                	query.append("                                           FROM  TARECPTISSLIST b                     		");
                	query.append("                                           WHERE 1=1                                  		");
                	query.append("                                           AND   b.comp_no = x.comp_no                		");
                	query.append("                                           AND   b.ptisslist_id = x.ptisslist_id      		");
                	query.append("                                         ), 0)) * NVL(y.unit_price, 0)) AS totPrice   		");
                	query.append("        ,x.issue_date           issueDate														");
                	query.append("       FROM  TAPTISSLIST x                                                            		");
                	query.append("             ,TAPTSTOCK y                                                             		");
                	query.append("       WHERE 1=1                                                                      		");
                	query.append("       AND   x.comp_no = y.comp_no                                                    		");
                	query.append("       AND   x.part_id = y.part_id                                                    		");
                	query.append("       AND   x.charg = y.charg                                                        		");
                	query.append("       AND   x.wcode_id = y.wcode_id                                                  		");
                	query.append("       AND   x.ptiss_status = 'C'                                                     		");
                	 query.append(this.getWhere(workRptPtcostListDTO,"x.issue_date"));
                	query.append("       UNION ALL                                                                      		");
                	query.append("       SELECT                                                                         		");
                	query.append("             (SELECT                                                                  		");
                	query.append("                    A.description                                                     		");
                	query.append("              FROM  TAPARTS A                                                         		");
                	query.append("              WHERE 1=1                                                               		");
                	query.append("              AND   A.comp_no = xy.comp_no                                            		");
                	query.append("              AND   A.part_id = xy.part_id                                            		");
                	query.append("             )                     AS partDesc                                        		");
                	query.append("             ,xy.part_id           AS partId                                          		");
                	query.append("             ,x.issue_qty          AS issueQty                                        		");
                	query.append("             ,xy.tot_price         AS totPrice        										");
                	query.append("             ,x.issue_date          issueDate                                					");
                	query.append("       FROM  (SELECT                                                                  		");
                	query.append("                    x.ptisslist_id                                                    		");
                	query.append("                    ,x.part_id                                                        		");
                	query.append("                    ,x.comp_no                                                        		");
                	query.append("                    ,NVL(COUNT(1), 0)          AS issue_qty                           		");
                	query.append("                    ,NVL(SUM(y.unit_price), 0) AS tot_price                           		");
                	query.append("              FROM  (SELECT                                                           		");
                	query.append("                           ts.ptisslist_id                                            		");
                	query.append("                           ,ts.part_id                                                		");
                	query.append("                           ,ts.serial_no                                              		");
                	query.append("                           ,tsr.wcode_id                                              		");
                	query.append("                           ,tsr.charg                                                 		");
                	query.append("                           ,ts.comp_no                                                		");
                	query.append("                     FROM  TAPTISSLIST_SERIAL ts                                      		");
                	query.append("                           ,TAPTSERNR tsr                                             		");
                	query.append("                     WHERE 1=1                                                        		");
                	query.append("                     AND   ts.comp_no = tsr.comp_no                                   		");
                	query.append("                     AND   ts.serial_no = tsr.sernr                                   		");
                	query.append("                    ) x                                                               		");
                	query.append("                    ,TAPTSTOCK y                                                      		");
                	query.append("              WHERE 1=1                                                               		");
                	query.append("              AND   x.comp_no = y.comp_no                                             		");
                	query.append("              AND   x.part_id = y.part_id                                             		");
                	query.append("              AND   x.charg = y.charg                                                 		");
                	query.append("              AND   x.wcode_id = y.wcode_id                                           		");
                	query.append("              GROUP BY x.comp_no, x.part_id, x.ptisslist_id                           		");
                	query.append("             ) xy                                                                     		");
                	query.append("             ,TAPTISSLIST x                                                           		");
                	query.append("       WHERE 1=1                                                                      		");
                	query.append("       AND   xy.comp_no = x.comp_no                                                   		");
                	query.append("       AND   xy.ptisslist_id = x.ptisslist_id                                         		");
                	query.append("       AND   x.ptiss_status = 'C' 		");
                	 query.append(this.getWhere(workRptPtcostListDTO,"x.issue_date"));
                	query.append("       ))		");
                /*	query.append("       WHERE 1=1                                                        		");
                	query.append(")                      		");*/
                	break;
        		case 1: 
        			query.append("FROM 																	");
                    query.append("(																		");
                    query.append("   SELECT 															");
                    query.append("        x.po_date                                   	poDate,			");
                    query.append("       NVL(x.rec_qty,0)                               recQty,			");
                    query.append("       NVL(x.unit_price,0)                           	unit_price,		");
                    query.append("       NVL((x.rec_qty*x.unit_price),0)         		totPrice  		");
                    query.append("FROM   TAPTPOLIST x, TAPARTS y                                        ");
                    query.append("WHERE x.comp_no = y.comp_no                                           ");
                    query.append("AND   x.part_id = y.part_id											");
                    //query.append("AND x.polist_status IN ('C','P')          							");

                    //query.append("	  AND x.prreclist_status='C'									");
                    query.append(this.getWhere(workRptPtcostListDTO,"x.po_date"));
                    query.append(")																		");
        			break;
        		case 2:
        			query.append("FROM 																	");
                    query.append("(																		");
                    query.append("  SELECT      														");
                    query.append("       x.repair_date                                	repairDate,		");
                    query.append("       NVL(x.repair_qty, 0)                           repairQty,  	");
                    query.append("       NVL(x.unit_price, 0)                           unitPrice,  	");
                    query.append("       NVL(x.tot_price, 0)                            totPrice  		");
                    query.append("FROM   TAPTREPAIRLIST x, TAPARTS y                        			");
                    query.append("WHERE x.comp_no = y.comp_no(+)                            			");
                    query.append("  AND x.part_id = y.part_id(+)		");
                    //query.append("  And x.ptrepairlist_status ='V'		");
                    query.append(this.getWhere(workRptPtcostListDTO,"x.repair_date"));
                    query.append(")																		");
        			break;
        		case 3:
        			query.append("FROM                                                             		");
                	query.append("(                                                                		");
                	query.append("SELECT                                                                                		");
                	query.append("       issueDate            issueDate                                   						");
                	query.append("      ,issueQty             AS issueQty                                               		");
                	query.append("      ,totPrice             AS totPrice            											");
                	query.append("FROM  (SELECT                                                                         		");
                	query.append("             (SELECT                                                                  		");
                	query.append("                    A.description                                                     		");
                	query.append("              FROM  TAPARTS A                                                         		");
                	query.append("              WHERE 1=1                                                               		");
                	query.append("              AND   A.comp_no = x.comp_no                                             		");
                	query.append("              AND   A.part_id = x.part_id                                             		");
                	query.append("             )                     AS partDesc                                        		");
                	query.append("             ,x.part_id            AS partId                                          		");
                	query.append("             ,x.issue_qty          AS issueQty                                        		");
                	query.append("             ,((NVL(x.issue_qty, 0) - NVL((SELECT                                     		");
                	query.append("                                                 COUNT(1)                             		");
                	query.append("                                           FROM  TARECPTISSLIST b                     		");
                	query.append("                                           WHERE 1=1                                  		");
                	query.append("                                           AND   b.comp_no = x.comp_no                		");
                	query.append("                                           AND   b.ptisslist_id = x.ptisslist_id      		");
                	query.append("                                         ), 0)) * NVL(y.unit_price, 0)) AS totPrice   		");
                	query.append("        ,x.issue_date           issueDate		");
                	query.append("       FROM  TAPTISSLIST x                                                            		");
                	query.append("             ,TAPTSTOCK y                                                             		");
                	query.append("       WHERE 1=1                                                                      		");
                	query.append("       AND   x.comp_no = y.comp_no                                                    		");
                	query.append("       AND   x.part_id = y.part_id                                                    		");
                	query.append("       AND   x.charg = y.charg                                                        		");
                	query.append("       AND   x.wcode_id = y.wcode_id                                                  		");
                	query.append("       AND   x.ptiss_status = 'C'                                                     		");
                	 query.append(this.getWhere(workRptPtcostListDTO,"x.issue_date"));
                	query.append("       UNION ALL                                                                      		");
                	query.append("       SELECT                                                                         		");
                	query.append("             (SELECT                                                                  		");
                	query.append("                    A.description                                                     		");
                	query.append("              FROM  TAPARTS A                                                         		");
                	query.append("              WHERE 1=1                                                               		");
                	query.append("              AND   A.comp_no = xy.comp_no                                            		");
                	query.append("              AND   A.part_id = xy.part_id                                            		");
                	query.append("             )                     AS partDesc                                        		");
                	query.append("             ,xy.part_id           AS partId                                          		");
                	query.append("             ,x.issue_qty          AS issueQty                                        		");
                	query.append("             ,xy.tot_price         AS totPrice        		");
                	query.append("             ,x.issue_date          issueDate                                		");
                	query.append("       FROM  (SELECT                                                                  		");
                	query.append("                    x.ptisslist_id                                                    		");
                	query.append("                    ,x.part_id                                                        		");
                	query.append("                    ,x.comp_no                                                        		");
                	query.append("                    ,NVL(COUNT(1), 0)          AS issue_qty                           		");
                	query.append("                    ,NVL(SUM(y.unit_price), 0) AS tot_price                           		");
                	query.append("              FROM  (SELECT                                                           		");
                	query.append("                           ts.ptisslist_id                                            		");
                	query.append("                           ,ts.part_id                                                		");
                	query.append("                           ,ts.serial_no                                              		");
                	query.append("                           ,tsr.wcode_id                                              		");
                	query.append("                           ,tsr.charg                                                 		");
                	query.append("                           ,ts.comp_no                                                		");
                	query.append("                     FROM  TAPTISSLIST_SERIAL ts                                      		");
                	query.append("                           ,TAPTSERNR tsr                                             		");
                	query.append("                     WHERE 1=1                                                        		");
                	query.append("                     AND   ts.comp_no = tsr.comp_no                                   		");
                	query.append("                     AND   ts.serial_no = tsr.sernr                                   		");
                	query.append("                    ) x                                                               		");
                	query.append("                    ,TAPTSTOCK y                                                      		");
                	query.append("              WHERE 1=1                                                               		");
                	query.append("              AND   x.comp_no = y.comp_no                                             		");
                	query.append("              AND   x.part_id = y.part_id                                             		");
                	query.append("              AND   x.charg = y.charg                                                 		");
                	query.append("              AND   x.wcode_id = y.wcode_id                                           		");
                	query.append("              GROUP BY x.comp_no, x.part_id, x.ptisslist_id                           		");
                	query.append("             ) xy                                                                     		");
                	query.append("             ,TAPTISSLIST x                                                           		");
                	query.append("       WHERE 1=1                                                                      		");
                	query.append("       AND   xy.comp_no = x.comp_no                                                   		");
                	query.append("       AND   xy.ptisslist_id = x.ptisslist_id                                         		");
                	query.append("       AND   x.ptiss_status = 'C' 		");
                	 query.append(this.getWhere(workRptPtcostListDTO,"x.issue_date"));
                	query.append("       )		");
                /*	query.append("       WHERE 1=1                                                        		");
                	query.append(")                      		");*/
                	query.append("UNION ALL																");
                    query.append("   SELECT 															");
                    query.append("        x.po_date                                   	poDate,			");
                    query.append("       NVL(x.rec_qty,0)                               recQty,			");
                    //query.append("       NVL(x.unit_price,0)                           	unit_price,		");
                    query.append("       NVL((x.rec_qty*x.unit_price),0)         		totPrice  		");
                    query.append("FROM   TAPTPOLIST x, TAPARTS y                                        ");
                    query.append("WHERE x.comp_no = y.comp_no                                           ");
                    query.append("AND   x.part_id = y.part_id											");
                    //query.append("AND x.polist_status IN ('C','P')          							");
                    query.append(this.getWhere(workRptPtcostListDTO,"x.po_date"));
                    query.append("UNION ALL																");
                    query.append("  SELECT      														");
                    query.append("       x.repair_date                                	repairDate,		");
                    query.append("       NVL(x.repair_qty, 0)                           repairQty,  	");
                    //query.append("       NVL(x.unit_price, 0)                           unitPrice,  	");
                    query.append("       NVL(x.tot_price, 0)                            totPrice  		");
                    query.append("FROM   TAPTREPAIRLIST x, TAPARTS y                        			");
                    query.append("WHERE x.comp_no = y.comp_no(+)                            			");
                    query.append("  AND x.part_id = y.part_id(+)										");
                    //query.append("  And x.ptrepairlist_status ='V'									");
                    query.append(this.getWhere(workRptPtcostListDTO,"x.repair_date"));
                    query.append(")																		");
        			break;
                }
			}
		}
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * use pt grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workRptPtcostListDTO
     * @return List
     */
    public List findUsePtList(WorkRptPtcostListDTO workRptPtcostListDTO)
    {
        QueryBuffer query = new QueryBuffer();

        String lang = workRptPtcostListDTO.getUserLang();
        String[] dateArr = workRptPtcostListDTO.getDateArrStr().split(",");
        String cntAmtCode	   = "";
        String cntAmtKoDesc    = "";
        
        List list = this.getLang("'usePt','cnt','amt'", lang);
        HashMap<Object, Object> map1 = new HashMap();
        for (Iterator it = list.iterator(); it.hasNext();)
        {
            try
            {
                Map map = (Map) it.next();
                map1.put(map.get("KEY_NO"), map.get("KEY_NAME"));
            }
            catch (Exception ignored)
            {}
        }
        
        //건, 금액
    	for (int j = 0; j < 2; j++) {
    		if(j==0){}
    		else query.append("UNION ALL													");
    		
    		switch (j) {
    			case 0: cntAmtCode="cnt"; 		  cntAmtKoDesc = (String) map1.get(cntAmtCode);		break;
    			case 1: cntAmtCode="amt"; 		  cntAmtKoDesc = (String) map1.get(cntAmtCode);		break;
    		}
    		
    		String ptUseKeyNo	   = "usePt";
            String ptUseKoDesc	   = (String) map1.get(ptUseKeyNo);
            String useCntKeyDesc   = cntAmtKoDesc;
            
            query.append("SELECT									");
            query.append("		'"+ptUseKoDesc+"' AS USETYPE");
            query.append("		,'"+useCntKeyDesc+"' AS USECNT");
            
    		for (int k = 1; k < dateArr.length; k++) {
    			if(j==0){
    				query.append(",NVL(SUM(DECODE(x.wkor_date,'"+CommonUtil.convertDate(dateArr[k])+"',y.use_qty)),0) AS \""+dateArr[k]+"\" ");
    			} else if(j==1){
    				query.append(",NVL(SUM(DECODE(x.wkor_date,'"+CommonUtil.convertDate(dateArr[k])+"',y.tot_price)),0) AS \""+dateArr[k]+"\" ");
    			}
    		}
            query.append("FROM TAWORKORDER x, TAWOPARTS y							");
            query.append("WHERE x.wkor_id = y.wkor_id								");
            query.append("  AND x.comp_no = y.comp_no								");
            query.getAndQuery("x.wo_status", "C");
            query.append(this.getWhere(workRptPtcostListDTO,"x.wkor_date"));
    	}
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workRptPtcostListDTO
     * @param dateColName
     * @return
     * @throws Exception
     */
    private String getWhere(WorkRptPtcostListDTO workRptPtcostListDTO,String dateColName)
    {        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", workRptPtcostListDTO.getCompNo());
        query.getAndDateQuery(dateColName, workRptPtcostListDTO.getFilterStartDate(), workRptPtcostListDTO.getFilterEndDate());
        query.getEqLocLevelQuery("x.eqloc_id", workRptPtcostListDTO.getFilterEqlocId(),workRptPtcostListDTO.getFilterEqlocDesc(), workRptPtcostListDTO.getCompNo());
        return query.toString();
    }
    
    private List getLang(String ids, String lang){
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT key_no, key_name");
    	query.append("FROM TALANG");
    	query.append("WHERE 1=1");
    	query.getAndQuery("lang", lang);
    	query.getAndQuery("key_type", "LABEL");
    	query.append("AND key_no IN ("+ids+")");
    	
    	return this.getJdbcTemplate().queryForList(query.toString());
    }
}