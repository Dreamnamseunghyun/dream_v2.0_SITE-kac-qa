package dream.comm.dao.oraImpl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.comm.dao.MaFinderAcDAO;

/**
 * Validation DAOIml
 * @author  javaworker
 * @version $Id: ValidationDAO.java,v 1.20 2014/09/03 04:19:26 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="maFinderAcDAOTarget"
 * @spring.txbn id="maFinderAcDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaFinderAcDAOOraImpl extends BaseJdbcDaoSupportOra implements MaFinderAcDAO
{
    public List findAutoCompleteCommon(String keySearchCol, String keySearchVal,
            Map<String, String> columnMap, String tableName,
            Map<String, String> conditionParam, Map<String, String> labelMap, String acLength, String lang)
    {
        QueryBuffer query = new QueryBuffer();
        String columnName= "";
        String colNm = "";
        //if(acLength == "" || acLength == "null") acLength = "10";
        
        query.append("SELECT                                                    ");
        int colSeq = 1;
        for( String key : columnMap.keySet() ){
            
        	if("1".equals(columnMap.get(key))){
        		colSeq++;
        		continue;
        	}
        	
//            if(labelMap != null && labelMap.containsKey(key)) colNm = columnMap.size() == colSeq? " \""+labelMap.get(key)+"\"":" \""+labelMap.get(key)+"\",";
//            else  colNm = columnMap.size() == colSeq? " \"Z"+colSeq+"\"":" \"Z"+colSeq+"\",";
            
            colNm = columnMap.size() == colSeq? "":",";
            
            columnName = String.valueOf(columnMap.get(key));
            columnName = colSeq == 1? "DISTINCT("+columnName+") Zdisplay":columnName;
            columnName = columnName+colNm;
            query.append(columnName);
            colSeq++;
        }
        query.append("FROM "+tableName);
        query.append("WHERE  1 = 1                                              ");
        query.getLikeQuery(keySearchCol, keySearchVal);
        for( String conditionColumn : conditionParam.keySet() ){
            if(conditionColumn.indexOf("CUSTOM") == 0)
            {
                query.append("AND "+convertString(conditionParam.get(conditionColumn)));
            }
            else query.getAndQuery(conditionColumn,convertString(conditionParam.get(conditionColumn)));
        }
        if(!(acLength == "" || acLength == "null")) query.append("AND rownum <= "+acLength+"                                 ");
        
        query.append("ORDER BY  1");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    /**
     * 중복 채크
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param keySearchCol
     * @param keySearchVal
     * @param tableName
     * @param conditionParam
     * @return
     */
    public int findValCnt(String keySearchCol, String keySearchVal, String tableName,
            Map<String, String> conditionParam)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT COUNT(1)                                           ");
        query.append("FROM "+tableName);
        query.append("WHERE  1 = 1                                              ");
        query.getAndQuery(keySearchCol, keySearchVal);
        for( String conditionColumn : conditionParam.keySet() ){
            if(conditionColumn.indexOf("CUSTOM") == 0)
            {
                query.append("AND "+convertString(conditionParam.get(conditionColumn)));
            }
            else query.getAndQuery(conditionColumn,convertString(conditionParam.get(conditionColumn)));
        }
        
        String rtnCnt = QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
        
        return Integer.parseInt(rtnCnt);
    }

    public List findSysDirDescCode(String sValue, String codeType, User user)
    {
        QueryBuffer query = new QueryBuffer();
 
        query.append("SELECT                                                    ");
        query.append("       nvl((select aa.key_name                            ");
        query.append("            from talang aa                                ");
        query.append("            where  lang = '"+user.getLangId()+"'          ");
        query.append("            and x.key_type = aa.key_type                  ");
        query.append("            and x.key_no = aa.key_no), x.description)     ");
        query.append("       description,                                       ");
        query.append("       CDSYSD_NO                                          ");
        query.append("FROM   TACDSYSD x                                         ");
        query.append("WHERE  1=1                                                ");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id                      ");
        query.append("                      FROM TACDSYSM                       ");
        query.append("                      WHERE list_type='" + codeType + "'  ");
        query.append("                  )                                       ");
        query.getLikeQuery("SFACODE_TO_DESC(cdsysd_no,list_type,'SYS','','"+user.getLangId()+"')", sValue);
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    
	public List findCdsysd(String keySearchVal,Map<String, String> colMap, Map<String, String> conditionParam, String lang, String acLength, User user) {

		QueryBuffer query = new QueryBuffer();

        query.append("SELECT                 								    ");
        query.append("       nvl((select aa.key_name							");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+lang+"'			            ");
        query.append("            and x.key_type = aa.key_type					");
        query.append("            and x.key_no = aa.key_no), x.description)		");
        query.append("       Zdisplay									        ");
        query.append("       ,nvl((select aa.key_name							");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+lang+"'			            ");
        query.append("            and x.key_type = aa.key_type					");
        query.append("            and x.key_no = aa.key_no), x.description)		");        
        query.append("       description									    ");
        query.append("		 ,cdsysd_no 										");
        query.append("FROM   TACDSYSD x											");
        query.append("WHERE  1=1												");
        query.append("AND    is_use = 'Y'                                       ");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id						");
        query.append("						FROM TACDSYSM						");
        query.append("						WHERE 1 = 1							");
        
        query.getAndQuery("list_type", conditionParam);
        query.getAndQuery("is_use", conditionParam);
        query.getLikeQuery("param1", conditionParam);
        query.getAndQuery("param2", conditionParam);
        query.getAndQuery("param3", conditionParam);
        
        query.append("					 )										");
        query.getLikeQuery("SFACODE_TO_DESC(cdsysd_no,list_type,'SYS','','"+lang+"')", keySearchVal);
        query.append("ORDER BY ord_no ASC										");
        
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	public List findUser(String keySearchVal,Map<String, String> colMap, Map<String, String> conditionParam, String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
		query.append("       DISTINCT(x.user_no||','||y.emp_name) AS Zdisplay			");//First one only For Display
		query.append("       ,y.emp_name AS emp_name									");
		query.append("       ,x.user_id  AS user_id										");
		query.append("       ,x.comp_no  AS comp_no										");
		query.append("FROM   TAUSER x, TAEMP y											");
		query.append("WHERE  1 = 1                                              		");
		query.append("  AND  x.emp_id=y.emp_id											");
		query.append("  AND  x.is_use = 'Y'												");
		query.getLikeQuery("y.emp_name", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findEquipment(String keySearchVal, Map<String, String> colMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
		query.append("       DISTINCT(description) 	AS Zdisplay							");//First one only For Display
		query.append("       ,description 			AS description						");
		query.append("       ,equip_id 				AS equip_id							");
		query.append("       ,item_no 				AS item_no							");
		query.append("       ,eqloc_id 				AS eqloc_id							");
		query.append("       ,eqctg_id 				AS eqctg_id							");
		query.append("       ,eq_status 			AS eq_status						");
		query.append("       ,serial_no 			AS serial_no						");
		query.append("       ,(SELECT full_desc FROM TAEQLOC WHERE comp_no = '"+user.getCompNo()+"' AND eqloc_id = x.eqloc_id) AS eqLocDesc");
		query.append("       ,(SELECT full_desc FROM TAEQCTG WHERE comp_no = '"+user.getCompNo()+"' AND eqctg_id = x.eqctg_id) AS eqCtgDesc");
		query.append("       ,SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"') AS eqStatusDesc");
		query.append("       ,(SELECT pmcalibstdtp_id FROM TAEQTOOL WHERE comp_no = '"+user.getCompNo()+"' AND equip_id = x.equip_id) AS pmcalibstdtp_id");
		query.append("       ,setup_date           AS setup_date                       ");
		query.append("       ,run_date           AS run_date                        ");
		query.append("FROM   TAEQUIPMENT x												");
		query.append("WHERE  1 = 1                                              		");
		query.append("  AND comp_no = '"+user.getCompNo()+"'				     		");
		query.getLikeQuery("description", keySearchVal);
		query.getAndQuery("eq_status", conditionParam);
		query.getAndQuery("eqctg_type", conditionParam);
//		query.getAndQuery("eqloc_id", conditionParam);
		query.getEqLocLevelQuery("eqloc_id", conditionParam.get("eqloc_id"), "", user.getCompNo());
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findEquipLoc(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
		query.append("       DISTINCT(full_desc) 	AS Zdisplay  						");//First one only For Display
		query.append("       ,description 			AS description						");
		query.append("       ,full_desc 			AS full_desc						");
		query.append("       ,eqloc_id 				AS eqloc_id							");
		query.append("       ,is_lowest_lvl 		AS isLowestLvl						");
		query.append("FROM   TAEQLOC													");
		query.append("WHERE  1 = 1                                              		");
		query.getLikeQuery("full_desc", keySearchVal);
		
		query.getAndQuery("comp_no", conditionParam);
		query.getAndQuery("eqloc_lvl_type", conditionParam);
        query.getAndQuery("is_lowest_lvl", conditionParam);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findEquipCtg(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT                                                    		");
		query.append("       DISTINCT(full_desc) 	AS Zdisplay 						");//First one only For Display
		query.append("       ,full_desc 			AS full_desc						");
		query.append("       ,description 			AS description						");
		query.append("       ,eqctg_id 				AS eqctg_id							");
		query.append("       ,eqctg_no 				AS eqctg_no							");
		query.append("FROM   TAEQCTG													");
		query.append("WHERE  1 = 1                                              		");
		query.getAndQuery("comp_no", conditionParam);
		query.getLikeQuery("full_desc", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findDept(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();
		Map cols = new LinkedHashMap<String,String>();
		
		query.append("SELECT                                                    		");
		query.append("		 DISTINCT(description) AS Zdisplay 							");//First one only For Display
		query.append("		 ,description												");
		query.append("		 ,dept_id													");
		query.append("FROM   TADEPT														");
		query.append("WHERE  1 = 1                                              		");
		query.getAndQuery("comp_no", conditionParam);
		query.getLikeQuery("description", keySearchVal);
		if(!(acLength == "" || acLength == "null")) query.append("AND rownum <= "+acLength);
		
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public List findEmp(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    			");
		query.append("		DISTINCT(emp_name) AS Zdisplay									");//First one only For Display
		query.append(" 		,emp_name														");
		query.append(" 		,emp_id															");
        query.append("      ,emp_id     empId                                               ");
		query.append(" 		,emp_no															");
		query.append(" 		,dept_id												     	");
        query.append("      ,dept_id    deptId                                              ");
		query.append("      ,grade                                                        	");
		query.append(" 		,(SELECT description FROM TADEPT WHERE comp_no ='"+user.getCompNo()+"' AND dept_id = x.dept_id) AS deptDesc");
		query.append("      ,comp_no                                                       	");
		query.append("      ,is_join                                                       	");
		query.append("      ,join_date                                                     	");
		query.append("      ,position                                                      	");
		query.append("      ,occ_affil                                                     	");
		query.append("      ,occ_group                                                     	");
		query.append("      ,m_phone                                                       	");
		query.append("		,(SELECT a.eqloc_id 													");
        query.append("			FROM TAEDUWORKTABLE a  												");
        query.append("    		  INNER JOIN TADAILYWORKTABLE b ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id  ");
        query.append(" 		   WHERE b.emp_id = x.emp_id  											");
        query.append(" 			 AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')						");
        query.append(" 		 	 AND b.comp_no = x.comp_no)								eqLocId		");
        query.append("		,(SELECT c.full_desc 													");
        query.append("			FROM TAEDUWORKTABLE a  												");
        query.append("    		  	INNER JOIN TADAILYWORKTABLE b ON a.comp_no = b.comp_no AND a.worktable_id = b.worktable_id  ");
        query.append("			 	INNER JOIN TAEQLOC c ON a.comp_no = c.comp_no AND a.eqloc_id = c.eqloc_id					");
        query.append(" 		   WHERE b.emp_id = x.emp_id  											");
        query.append(" 	 	 	 AND b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')		 				");
        query.append(" 	 	 	 AND b.comp_no = x.comp_no)							eqLocDesc 		");
		query.append("FROM  TAEMP x			  		     									");
		query.append("WHERE 1 = 1                                                			");
		if(conditionParam.containsKey("comp_no")) {
            query.getAndQuery("comp_no", conditionParam);
        }
        else {
            query.getAndQuery("comp_no", user.getCompNo());
        }
		query.getAndQuery("is_join", conditionParam);
		
		query.getLikeQuery("emp_name", keySearchVal);
		
	    query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findUserRptTable(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
		query.append("       DISTINCT(description) 	AS Zdisplay							");//First one only For Display
		query.append("       ,table_name 			AS table_name						");
		query.append("       ,table_id 				AS table_id							");
		query.append("       ,description 			AS description						");
		query.append("FROM   TATABLE													");
		query.append("WHERE  1 = 1                                              		");
		query.getLikeQuery("table_name", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findUserRpttabCol(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    			");
		query.append("       DISTINCT('('||column_name||') '||DESCRIPTION) AS Zdisplay 		");//First one only For Display
		query.append("       ,tabcol_id 		AS tabcol_id								");
		query.append("       ,column_name 		AS column_name								");
		query.append("       ,table_id 			AS table_id									");
		query.append("       ,description 		AS description								");
		query.append("FROM   TATABCOL														");
		query.append("WHERE  1 = 1                                              			");
		query.getLikeQuery("column_name", keySearchVal);
		query.getAndQuery("table_id", conditionParam);
		query.append("ORDER BY  1															");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}


	@Override
	public List findParts(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    	");
		query.append("		DISTINCT(full_desc) AS Zdisplay							");
		query.append("		,full_desc												");
		query.append("		,part_id												");
		query.append("		,part_no												");
		query.append("		,description											");
        query.append("      ,(SELECT                                                ");
        query.append("              pt.description                                  ");
        query.append("        FROM  TAPARTS pt                                      ");
        query.append("        WHERE 1=1                                             ");
        query.append("        AND   pt.comp_no = x.comp_no                          ");
        query.append("        AND   pt.part_id = x.p_part_id                        ");
        query.append("      )              AS parentPart                            ");
		query.append("		,description||', '||pt_size AS partNameSize				");
		query.append("		,pt_size												");
		query.append("		,last_price 										    ");
		query.append("		,is_serial_part											");
		query.append("FROM  TAPARTS	x												");
		query.append("WHERE 1 = 1                                              		");
		query.getAndQuery("comp_no", conditionParam);
		query.getLikeQuery("full_desc", keySearchVal);
		query.append("ORDER BY  1													");

		 return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findEhUser(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT                                                    		");
		query.append("       y.key_name 				AS Zdisplay            			");//First one only For Display
		query.append("       ,y.key_name 				AS key_name						");
		query.append("       ,x.ehmenu_id 				AS ehmenu_id					");
		query.append("FROM   TAEHMENU x INNER JOIN TALANG y								");
		query.append("  ON   x.key_no||x.key_type = y.key_no||y.key_type                ");
		query.append(" AND   y.lang='"+lang+"'                 							");
		query.append(" AND   x.is_use = 'Y'                  							");
		query.getLikeQuery("key_name", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findLang(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
		query.append("       DISTINCT(x.key_name) 				AS Zdisplay        				");//First one only For Display
		query.append("       ,x.key_type 				AS key_type						");
		query.append("       ,x.key_no 					AS key_no						");
		query.append("       ,x.key_name 				AS key_name						");
		query.append("FROM   TALANG x													");
		query.append("WHERE  1=1                  										");
		query.append("  AND  x.lang='"+lang+"'                 							");
		query.getLikeQuery("key_name", keySearchVal);
		query.getAndQuery("key_type", conditionParam);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findPage(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();
	
		query.append("SELECT                                                    		");
		query.append("       x.description 			AS Zdisplay        					");//First one only For Display
		query.append("       ,x.description 		AS description						");
		query.append("       ,x.page_id 			AS page_id							");
		query.append("       ,x.file_name 			AS file_name						");
		query.append("FROM   TAPAGE x													");
		query.append("WHERE  1=1                  										");     
		query.getLikeQuery("description", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findPMenu(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                          	");
        query.append("       y.key_name 			AS Zdisplay                         ");//First one only For Display
        query.append("       ,y.key_name 			AS description						");
        query.append("       ,x.p_menu_id 			AS p_menu_id						");
        query.append("       ,x.menu_id 			AS menu_id							");
        query.append("FROM   TAMENU x INNER JOIN TALANG y         						");
        query.append("  ON   x.key_no=y.key_no AND x.key_type=y.key_type      			");
        query.append(" AND   y.lang = '"+user.getLangId()+"'      						");
        query.append("WHERE  1=1                  										");     
        query.getLikeQuery("y.key_name", keySearchVal);
        query.append("ORDER BY  1                                                       ");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findWarehouse(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
		query.append("       x.wname 			AS Zdisplay        						");//First one only For Display
		query.append("       ,x.wname 			AS wname								");
		query.append("       ,x.wcode_id 		AS wcode_id								");
		query.append("       ,x.wcode 			AS wcode								");
		query.append("       ,x.plant 			AS plant								");
		query.append("FROM   TAWAREHOUSE x												");
		query.append("WHERE  1=1                  										");     
		query.getLikeQuery("wname", keySearchVal);
		query.getAndQuery("wh_categ", conditionParam);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findFailuare(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    ");
		query.append("       y.key_name 		AS Zdisplay        				");//First one only For Display
		query.append("       ,y.key_name   		AS failureDesc        			");
		query.append("       ,x.failure_no   	AS failure_no        			");
		query.append("       ,x.failure_id   	AS failure_id        			");
		query.append("FROM   TAFAILURE x INNER JOIN TALANG y 					");
		query.append("  ON   x.key_no =y.key_no AND x.key_type= y.key_type AND y.lang= '"+user.getLangId()+"'                  ");     
		query.append("WHERE  1=1                  								");     
		query.getLikeQuery("y.key_name", keySearchVal);
		query.getAndQuery("x.fail_type", conditionParam);
		query.append("ORDER BY  1												");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	public List findCertList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
		query.append("       x.cert_name 				AS Zdisplay        				");//First one only For Display
		query.append("       ,x.cert_name                                               ");//First one only For Display
		query.append("       ,x.certlist_id 			AS certlist_id					");
		query.append("       ,x.cert_no 				AS cert_no						");
		query.append("       ,x.cert_type 				AS cert_type					");
		query.append("       ,SFACODE_TO_DESC(x.cert_type,'CERT_TYPE','SYS','','"+user.getLangId()+"') AS certTypeDesc");
		query.append("FROM   TACERTLIST x												");
		query.append("WHERE  1=1                  										");     
		query.getLikeQuery("cert_name", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	public List findCourseList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
	    query.append("       x.description 			AS Zdisplay        					");//First one only For Display
	    query.append("       ,x.description 		AS description						");
	    query.append("       ,x.courselist_id 		AS courselist_id					");
	    query.append("       ,x.courselist_no 		AS courselist_no					");
		query.append("FROM   TACOURSELIST x												");
		query.append("WHERE  1=1                  										");     
		query.getLikeQuery("description", keySearchVal);
		query.getAndQuery("comp_no", conditionParam);
		query.getAndQuery("is_use", conditionParam);
		query.append("ORDER BY  1														");
		
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findDocctgList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
		query.append("       DISTINCT(x.description) 	AS Zdisplay        				");//First one only For Display
		query.append("       ,x.description 			AS description					");
		query.append("       ,x.docctg_id 				AS docctg_id					");
		query.append("FROM   TADOCCTG x													");
		query.append("WHERE  1=1                  										");   
		query.append("  AND  is_use = 'Y'         										");   
		query.getLikeQuery("description", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findPlantList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                    		");
		query.append("       DISTINCT(x.description) 	AS Zdisplay        				");//First one only For Display
		query.append("       ,x.description 			AS description					");
		query.append("       ,x.plant 					AS plant						");
		query.append("FROM   TAPLANT x													");
		query.append("WHERE  1=1                  										");   
		query.getLikeQuery("description", keySearchVal);
		query.getAndQuery("comp_no", conditionParam);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findUsrdList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                        		");
		query.append("       DISTINCT(x.description) 	AS Zdisplay                         ");
		query.append("       ,x.description 			AS description						");
		query.append("       ,x.cdusrd_id 				AS cdusrd_id						");
		query.append("       ,x.cdusrd_no 				AS cdusrd_no						");
		query.append("FROM   TACDUSRD x INNER JOIN TACDUSRM  y                              ");
		query.append("  ON   x.cdusrm_id = y.cdusrm_id               						");
		query.append("WHERE  1 = 1              											");
		query.getLikeQuery("x.description", keySearchVal);
		query.getAndQuery("x.comp_no", conditionParam);
		query.getAndQuery("y.dir_type", conditionParam);	
		query.append("ORDER BY  1															");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findRcmList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                        ");
		query.append("       DISTINCT(x.description) 		AS Zdisplay             ");
		query.append("       ,x.description			 		AS description			");
		query.append("       ,x.rcmlist_id 					AS rcmlist_id			");
		query.append("       ,x.rcmlist_no 					AS rcmlist_no			");
		query.append("FROM   TARCMLIST x                            				");
		query.append("WHERE  1=1        											");
		query.getLikeQuery("x.description", keySearchVal);	
		query.append("ORDER BY  1													");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	public List findEqToolList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	 	QueryBuffer query = new QueryBuffer();

	 	query.append("SELECT												");
	 	query.append("       DISTINCT(y.description) 		AS Zdisplay		");
	 	query.append("       ,x.equip_id 					AS equip_id		");
	 	query.append("       ,x.description 				AS description	");
        query.append("FROM   TAEQTOOL x INNER JOIN TAEQUIPMENT y			");
        query.append("  ON   x.equip_id = y.equip_id   						");
        query.append("WHERE  1 = 1   										");
        query.append("AND	 x.is_standard_eq = 'Y'							");
        query.getLikeQuery("y.description", keySearchVal);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	public List findWrkcalList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	 	QueryBuffer query = new QueryBuffer();

		query.append("SELECT												");
		query.append("       DISTINCT(description) 		AS Zdisplay			");
	 	query.append("       ,wrkcallist_id 			AS wrkcallist_id	");
	 	query.append("       ,description 				AS description		");
	 	query.append("       ,wrkcallist_no 			AS wrkcallist_no	");
	    query.append("FROM   TAWRKCALLIST  									");
	    query.append("WHERE  1=1				    						");
	    query.getLikeQuery("description", keySearchVal);
	    query.getAndQuery("comp_no", conditionParam);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	public List findCompList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	 	QueryBuffer query = new QueryBuffer();

	 	query.append("SELECT											");
	 	query.append("       DISTINCT(description) 	AS Zdisplay			");
	 	query.append("       ,comp_no 				AS comp_no			");
	 	query.append("       ,description 			AS description		");
        query.append("FROM   TACOMP     								");
        query.append("WHERE  1=1				    					");
        query.getLikeQuery("description", keySearchVal);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	public List findEqAsmbList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
	 	QueryBuffer query = new QueryBuffer();

	 	query.append("SELECT                                             	");
        query.append("       DISTINCT(description) 		AS Zdisplay         ");
        query.append("       ,eqasmb_id 				AS eqasmb_id		");
        query.append("       ,description 				AS description		");
        query.append("       ,is_eqtype_asmb 			AS is_eqtype_asmb	");
        query.append("       ,ord_no 			        AS ord_no       	");
        query.append("FROM   TAEQASMB                                 		");
        query.append("WHERE  1=1                                         	");
        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no",conditionParam);
        query.getAndQuery("equip_id", conditionParam);
        query.append("ORDER BY ord_no                                 		");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	public List findTaskNoList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                               										");
		query.append("       DISTINCT(pmtaskmap_no)||'/'||description 	AS Zdisplay				");//First one only For Display
		query.append("       ,pmtaskmap_no 								AS pmtaskmap_no			");
		query.append("       ,pmtaskmap_id 								AS pmtaskmap_id			");
		query.append("FROM   TAPMTASKMAP														");
		query.append("WHERE  1 = 1                                              				");
		query.append("  AND  comp_no = '"+user.getCompNo()+"'				     				");
		query.getLikeQuery("pmtaskmap_no||description", keySearchVal);
		if(!"".equals(conditionParam.get("task_id"))&&!"null".equals(conditionParam.get("task_id"))&&conditionParam.get("task_id")!= null)
        {
			query.append("AND pmtaskmap_id !='"+conditionParam.get("task_id")+"'				");
        }
		if(!"".equals(conditionParam.get("tasklist_id"))&&!"null".equals(conditionParam.get("tasklist_id"))&&conditionParam.get("tasklist_id")!= null)
        {
			query.append("AND pmtaskmaplist_id ='"+conditionParam.get("tasklist_id")+"'			");
        }
		query.append("ORDER BY  1																");
		
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	public List findCrityList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	 	QueryBuffer query = new QueryBuffer();

	 	query.append("SELECT												");
	 	query.append("       DISTINCT(description) 		AS Zdisplay			");
	 	query.append("       ,critylist_id 				AS critylist_id		");
	 	query.append("       ,description 				AS description		");
        query.append("FROM   TACRITYLIST 									");
        query.append("WHERE  1=1  											");
        query.append("  AND	 is_use = 'Y'									");
        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	public List findTaskMapList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	 	QueryBuffer query = new QueryBuffer();

	 	query.append("SELECT													");
	 	query.append("       DISTINCT(description) 		AS Zdisplay				");
	 	query.append("       ,pmtaskmaplist_id 			AS pmtaskmaplist_id		");
	 	query.append("       ,pmtaskmaplist_no 			AS pmtaskmaplist_no		");
	 	query.append("       ,description 				AS description			");
        query.append("FROM   TAPMTASKMAPLIST 									");
        query.append("WHERE  1=1  												");
        query.append("  AND	 is_use = 'Y'										");
        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findRcmCrityValList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

	 	query.append("SELECT													");
	 	if(conditionParam.containsKey("col_name"))
	 		query.append("DISTINCT(row_name ||'('||col_name||')') AS Zdisplay	");
	 	else query.append("DISTINCT(col_name||'('||row_name||')') AS Zdisplay	");

	 	query.append("       ,col_name 			AS col_name						");
	 	query.append("       ,row_name 			AS row_name						");
	 	query.append("       ,crityvalue 		AS crityvalue					");
	 	query.append("       ,critycolor 		AS critycolor					");
	 	query.append("       ,is_critical 		AS is_critical					");
	 	query.append("       ,crity_lvl 		AS crity_lvl					");
	 	query.append("       ,crityvalue_id 	AS crityvalue_id				");
	 	query.append("       ,critylist_id 		AS critylist_id					");
	 	query.append("       ,critycol_id 		AS critycol_id					");
	 	query.append("       ,crityrow_id 		AS crityrow_id					");
	 	query.append("       ,col_ord_no 		AS col_ord_no					");
	 	query.append("       ,row_ord_no 		AS row_ord_no					");
        query.append("FROM   TACRITYVALUE 										");
        query.append("WHERE  1=1  												");
        
        query.getLikeQuery("crityvalue", keySearchVal);
        query.getAndQuery("row_name", conditionParam);
        query.getAndQuery("col_name", conditionParam);
        query.getAndQuery("critylist_id", conditionParam);
        query.getAndQuery("comp_no", conditionParam);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findCdsysdCode(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

        query.append("SELECT                 								    ");
        query.append("       nvl((select aa.key_name							");
        query.append("            from talang aa								");
        query.append("            where  lang = '"+lang+"'			            ");
        query.append("            and x.key_type = aa.key_type					");
        query.append("            and x.key_no = aa.key_no), x.description)		");        
        query.append("       description									    ");
        query.append("       ,cdsysd_no									    	");
        query.append("FROM   TACDSYSD x											");
        query.append("WHERE  1=1												");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id						");
        query.append("						FROM TACDSYSM						");
        query.append("						WHERE 1 = 1							");
        
        query.getAndQuery("list_type", conditionParam);
        query.getAndQuery("is_use", conditionParam);
        
        query.append("					)										");
        query.getLikeQuery("cdsysd_no", keySearchVal);
        query.append("ORDER BY  1												");
        
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findInvtprcTpList(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

	 	query.append("SELECT											");
	 	query.append("		DISTINCT(description) AS Zdisplay			");
	 	query.append("      ,invtprctp_id								");
	 	query.append("      ,invtprctp_no								");
	 	query.append("      ,description								");
        query.append("FROM   TAINVTPRCTP 								");
        query.append("WHERE  1=1  										");
        query.append("AND	 is_use = 'Y'								");
        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findAssBaseList(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();

	 	query.append("SELECT																			");
        query.append("		 DISTINCT(x.description)								AS Zdisplay			");
        query.append("		 ,x.assbaselist_id										AS assBaseListId	");
        query.append("		 ,x.assbaselist_no										AS assBaseListNo	");
        query.append("		 ,x.description											AS assBaseListDesc	");
        query.append("		 ,x.is_use												AS isUseId			");
        query.append("		 ,SFACODE_TO_DESC(x.is_use,'IS_USE','SYS',''								");
        query.append("		 					,'"+lang+"') 						AS isUseDesc		");
        query.append("		 ,x.reg_date											AS regDate			");
        query.append("		 ,x.remark												AS remark			");
        query.append("FROM   TAASSBASELIST x															");
    	query.append("WHERE  1=1																		");

        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        query.getAndQuery("is_use", conditionParam);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findAssBasePointValList(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();

        query.append("SELECT																			");
        query.append("		 x.ass_eval												AS Zdisplay			");
        query.append("		 ,x.assbaselist_id										AS assBaseListId	");
        query.append("		 ,x.assbasepoint_id										AS assBasePointId	");
        query.append("		 ,x.assbasepval_id										AS assBasePvalId	");
        query.append("		 ,x.eval_value											AS evalValue		");
        query.append("		 ,x.ass_eval											AS assEval			");
        query.append("		 ,x.is_use												AS isUseId			");
        query.append("		 ,SFACODE_TO_DESC(x.is_use,'IS_USE','SYS',''								");
        query.append("							,'"+lang+"') 						AS isUseDesc		");
        query.append("FROM   TAASSBASEPVAL x															");
    	query.append("WHERE  1=1																		");

        query.getLikeQuery("ass_eval", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        query.getAndQuery("is_use", conditionParam);
        query.getAndQuery("assbaselist_id", conditionParam);
        query.getAndQuery("assbasepoint_id", conditionParam);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findInvtList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();
	 	
        query.append("SELECT								");
        query.append("       description 	as Zdisplay		");
        query.append("       ,description 	as description	");
        query.append("       ,invtlist_id  	as invtlistId	");
        query.append("       ,invtprctp_id 	as invtprctpId	");
        query.append("FROM   TAINVTLIST						");
    	query.append("WHERE  1=1							");

        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        query.getAndQuery("invtprctp_id", conditionParam);
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findInvtPrcphList(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();
	 
        query.append("SELECT											");
        query.append("       SFACODE_TO_DESC(y.invt_proc_ltype,'INVT_PROC_LTYPE','SYS','','"+lang+"')  ||' / '||SFACODE_TO_DESC(y.invt_proc_stype,'INVT_PROC_STYPE','SYS','','"+lang+"') as Zdisplay		");
        query.append("       ,SFACODE_TO_DESC(y.invt_proc_stype,'INVT_PROC_STYPE','SYS','','"+lang+"')  invtProcStypeDesc	");
        query.append("       ,SFACODE_TO_DESC(y.invt_proc_ltype,'INVT_PROC_LTYPE','SYS','','"+lang+"')  invtProcLtypeDesc	");
        query.append("       ,y.invt_proc_stype invtProcStype			");
        query.append("       ,y.invt_proc_ltype invtProcLtype			");
        query.append("       ,y.invtprcph_id invtprcphId				");
        query.append("       ,y.invtprctp_id invtprctpId				");
        query.append("       ,y.ref_depart refDepart					");
        query.append("       ,y.ref_doc refDoc							");
        query.append("       ,y.doc_prefix docPrefix                   ");
        query.append("FROM   TAINVTPRCTP x INNER JOIN TAINVTPRCPH y		");
        query.append("  ON   x.invtprctp_id = y.invtprctp_id			");
    	query.append("WHERE  1=1							");
        query.getLikeQuery("SFACODE_TO_DESC(y.invt_proc_ltype,'INVT_PROC_LTYPE','SYS','','"+lang+"')||SFACODE_TO_DESC(y.invt_proc_stype,'INVT_PROC_STYPE','SYS','','"+lang+"')", keySearchVal);
        query.getAndQuery("y.comp_no", conditionParam);
        query.getAndQuery("y.invtprctp_id", conditionParam);
        query.getAndQuery("y.is_use", conditionParam);

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findWoList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User loginUser) {
		
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                    ");
        query.append("       description as Zdisplay,											");
        query.append("       wkor_id AS wkorId,                                                 ");
        query.append("       wo_no AS woNo,                                                     ");
        query.append("       description AS woDesc,                                             ");
        query.append("       SFACODE_TO_DESC(wo_status,'WO_STATUS','SYS','','"+loginUser.getLangId()+"') AS woStatusDesc,     ");
        query.append("              (SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)                   ");
        query.append("            FROM TAWOEQUIP a, TAEQUIPMENT b                               ");
        query.append("            WHERE a.comp_no = b.comp_no                                   ");
        query.append("                AND a.equip_id = b.equip_id                               ");
        query.append("                AND a.wkor_id = x.wkor_id                                 ");
        query.append("                AND a.comp_no = x.comp_no									");
        query.append("            GROUP BY a.comp_no, a.wkor_id    )  AS equipDesc,             ");
        query.append("        (SELECT TO_CHAR(WM_CONCAT(c.full_desc))                           ");
        query.append("            FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c                    ");
        query.append("            WHERE a.comp_no = b.comp_no                                   ");
        query.append("                AND b.comp_no = c.comp_no                                 ");
        query.append("                AND a.equip_id = b.equip_id                               ");
        query.append("                AND b.eqloc_id = c.eqloc_id                               ");
        query.append("                AND a.wkor_id = x.wkor_id                                 ");
        query.append("                AND a.comp_no = x.comp_no									");
        query.append("            GROUP BY a.comp_no, a.wkor_id    )   AS eqLocDesc,            ");
        query.append("        (SELECT  c.eqloc_id                          						");
        query.append("            FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c                    ");
        query.append("            WHERE a.comp_no = b.comp_no                                   ");
        query.append("                AND b.comp_no = c.comp_no                                 ");
        query.append("                AND a.equip_id = b.equip_id                               ");
        query.append("                AND b.eqloc_id = c.eqloc_id                               ");
        query.append("                AND a.wkor_id = x.wkor_id                                 ");
        query.append("                AND a.comp_no = x.comp_no									");
        query.append("                AND rownum = 1    )   AS eqLocId,            				");
        query.append("		(SELECT description													");
        query.append("		   FROM TADEPT														");
        query.append("		  WHERE comp_no = x.comp_no											");
        query.append("			AND dept_id = x.dept_id) 							deptDesc,	");
        query.append("		SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+loginUser.getLangId()+"') 				woTypeDesc,	");
        query.append("		SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+loginUser.getLangId()+"') 		pmTypeDesc,	");
        query.append("		(SELECT emp_name												    ");
        query.append("		   FROM TAEMP													    ");
        query.append("		  WHERE comp_no = x.comp_no										    ");
        query.append("			AND emp_id = x.emp_id) 							empDesc,	    ");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(c.emp_name))							    ");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEMP c					    ");
        query.append("			WHERE a.comp_no = b.comp_no									    ");
        query.append("				AND b.comp_no = c.comp_no								    ");
        query.append("				AND a.equip_id = b.equip_id								    ");
        query.append("				AND b.sub_mng_id = c.emp_id								    ");
        query.append("				AND a.wkor_id = x.wkor_id								    ");
        query.append("              AND a.comp_no = x.comp_no								    ");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 				AS subMng	    ");
        query.append("FROM TAWORKORDER x                                                        ");
        query.append("WHERE 1=1                                                                 ");

        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("wo_status", conditionParam);
        query.append("ORDER BY wo_no DESC                                                       ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	@Override
	public List findWkCtrList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User loginUser) {
		
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT												");
        query.append("		 description 	AS Zdisplay						");
        query.append("		 ,wkctr_id		AS wkctr_id						");
        query.append("		 ,p_wkctr_id	AS p_wkctr_id					");
        query.append("		 ,wkctr_no		AS wkctr_no						");
        query.append("		 ,description	AS description					");
        query.append("FROM   TAWKCTR										");
        query.append("WHERE  1=1											");
        query.getAndQuery("is_use", conditionParam);
        query.getAndQuery("comp_no", conditionParam);
        query.getLikeQuery("description", keySearchVal);
        query.append("ORDER BY description DESC								");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	} 

	@Override
	public List findAssetList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																");
        query.append("       description AS Zdisplay,										");
        query.append("       asset_id asset_id,												");
        query.append("       asset_no asset_no,												");
        query.append("       description description,										");
        query.append("       TO_CHAR(TO_DATE (acq_date,'yyyy-mm-dd'),'yyyy-mm-dd') acqDate,	");
        query.append("       TO_CHAR(buyer_amt,'FM999,999,999,999') buyerAmt,				");
        query.append("       TO_CHAR(dep_amt,'FM999,999,999,999') depAmt,					");
        query.append("       TO_CHAR(res_amt,'FM999,999,999,999') resAmt					");
        query.append("FROM   TAASSET														");
        query.append("WHERE  1=1															");
        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        query.append("ORDER BY description DESC								");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	@Override
	public List findPmList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User loginUser) {
		
		
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT                                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.pm_no AS Zdisplay,                                                                  ");
        query.append("        x.description AS description,                                                         ");
        query.append("		(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)												");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.pm_id = x.pm_id															");
        query.append("              AND a.comp_no = x.comp_no														");
        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,											");
        query.append("        SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+loginUser.getCompNo()+"') deptDesc,                           ");
        query.append("        (SELECT a.emp_name                                            ");
        query.append("         FROM   TAEMP a                                               ");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         ");
        query.append("        SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') pmTypeDesc,                  ");
        query.append("        SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') scheduleType,    ");
        query.append("        TO_CHAR(cycle) || SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') cycleDesc,");
        query.append("        x.cycle cycle,                                                                              ");
        query.append("        SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') periodType,                                                                              ");
        query.append("        x.USAGE,                                                                              ");
        query.append("        '' lastSchDate,                                                                        ");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        x.remark remark,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type||'_TYPE') param             ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.getAndQuery("x.comp_no", conditionParam);
        query.getAndQuery("x.pm_type", conditionParam);
        query.getLikeQuery("x.pm_no", keySearchVal);

        query.append("ORDER BY x.description DESC								");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
    public List findEqCtgAsmbList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String acLength, User loginUser) {
        
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                   ");
        query.append("      description             AS Zdisplay            ");
        query.append("      ,description            AS description         ");
        query.append("      ,remark                  AS remark              ");
        query.append("      ,eq_ctg_asmb_id     AS eq_ctg_asmb_id  ");
        query.append("FROM TAEQCTGASMB                                 ");
        query.append("WHERE  1 = 1                                           ");
        query.getAndQuery("comp_no", conditionParam);
        query.getAndQuery("eqctg_id", conditionParam);
        query.getLikeQuery("description", keySearchVal);
        query.append("ORDER BY  description     ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }

	@Override
	public List findVendorList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT                                                    ");
		query.append("       description        AS Zdisplay,                 	");
        query.append("       vendor_id              ,                   		");
        query.append("       vendor_no              ,                   		");
        query.append("       description            ,                 			");
        query.append("       address||', '||repname addrNrepName,               ");
        query.append("       person,                                            ");
        query.append("       office,                                            ");
        query.append("       mobile,                                            ");
        query.append("       email                                              ");
        query.append("FROM   TAVENDOR											");
        query.append("WHERE  1=1												");
        query.getAndQuery("comp_no", conditionParam);
        query.getAndQuery("is_use", conditionParam);
        query.getLikeQuery("description", keySearchVal);
        query.append("ORDER BY  description     								");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
    public List findCtCtrList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String acLength, User user) {
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                             ");
        query.append("      DISTINCT(description) Zdisplay,       ");
        query.append("      description,                                  ");
        query.append("      ctctr_id                                       ");
        query.append("FROM TACTCTR                                   ");
        query.append("WHERE  1 = 1                                     ");
        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        query.append("ORDER BY description       ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }
	
	@Override
    public List findMesLineList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String acLength, User user) {
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                        ");
        query.append("       DISTINCT(mes_line_name)    AS Zdisplay     ");//First one only For Display
        query.append("       ,mes_line_name                                       ");
        query.append("       ,mes_line_id                                            ");
        query.append("FROM   TAMESLINE                                          ");
        query.append("WHERE  1 = 1                                                 ");
        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        query.append("ORDER BY  1                                                  ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }
	
    @Override
    public List findUsrRptTabList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String acLength, User user) {
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("       DISTINCT(table_name)    AS Zdisplay            ");
        query.append("       ,usrrpttab_id                                  ");
        query.append("       ,usrrptlist_id                                 ");
        query.append("       ,table_id                                      ");
        query.append("       ,table_name                                    ");
        query.append("FROM   TAUSRRPTTAB x                                  ");
        query.append("WHERE  1 = 1                                          ");
        
        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        query.append("ORDER BY  1                                           ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }
    
    @Override
    public List findUsrGrpList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String acLength, User user) {
        
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("        x.usrgrp_id                                   ");
        query.append("      , x.usrgrp_no                                   ");
        query.append("      , x.group_name                                  ");
        query.append("FROM TAUSRGRP x                                       ");
        query.append("WHERE  1 = 1                                          ");
        
        query.getLikeQuery("group_name", keySearchVal);
        query.getAndQuery("comp_no", conditionParam);
        query.append("ORDER BY  1                                           ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }

	@Override
	public List findPartEquipList(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String acLength, User user) {

		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT																				");
		query.append("       DISTINCT(serial_no||' ('||a.item_no ||' , '||a.description||')') AS Zdisplay	");
//		query.append("       ,a.equip_id equipId															");
//		query.append("       ,a.item_no itemNo																");
//		query.append("       ,a.description																	");
//		query.append("       ,b.part_id partId																");
//		query.append("       ,c.description partDesc														");
//		query.append("       ,c.part_no partNo																");
//		query.append("       ,a.serial_no serialNo															");
//		query.append("FROM   TAEQUIPMENT a INNER JOIN TAEQDEVICE b ON a.equip_id = b.equip_id				");
//		query.append("       INNER JOIN TAPARTS c ON b.part_id = c.part_id									");
        query.append("       ,A.equip_id equipId                                                            		");
        query.append("       ,A.item_no itemNo                                                              		");
        query.append("       ,A.description                                                                 		");
        query.append("       ,(SELECT aa.description                                                        		");
        query.append("          FROM TAEQUIPMENT aa                                                         		");
        query.append("          WHERE aa.equip_id =A.p_equip_id)        pequipDesc                          		");
        query.append("       ,b.part_id partId                                                              		");
        query.append("       ,c.description partDesc                                                        		");
        query.append("       ,c.part_no partNo																		");
        query.append("       ,d.recptstock_id recptstockId          												");
        query.append("       ,(SELECT y.wname																		");
        query.append("        FROM TAWAREHOUSE y 																	");
        query.append("        WHERE y.wcode_id = NVL2(recptstock_id, d.wcode_id , z.wcode_id)) wcodeDesc			");
        query.append("       ,NVL2(recptstock_id, d.wcode_id , z.wcode_id) wcodeId									");
        query.append("       ,NVL2(recptstock_id, 'Y','N') isRecSerialParts                                         ");
        query.append("FROM   TAEQUIPMENT A 																			");
        query.append("		INNER JOIN TAEQDEVICE b ON A.equip_id = b.equip_id										");
        query.append("		INNER JOIN TAPARTS c ON b.part_id = c.part_id  											");
        query.append("		LEFT OUTER JOIN TARECPTSTOCK d ON d.equip_id = b.equip_id								");
        query.append("		LEFT OUTER JOIN TAPTSERNR z ON  z.part_id = b.part_id AND z.sernr = A.serial_no         ");

        
        query.getLikeQuery("serial_no", keySearchVal);
        query.getAndQuery("a.comp_no", conditionParam);
        query.getAndQuery("b.part_id", conditionParam);
        query.getAndQuery("a.eq_status", conditionParam);

        query.append("ORDER BY  1                                           								");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	public List findCalibStdList(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String acLength, User user) {

		QueryBuffer query = new QueryBuffer();

 		query.append("SELECT										");
 		query.append("       measure_range AS Zdisplay				");
 		query.append("       ,a.pmcalibstdtp_id pmCalibStdTpId		");
 		query.append("       ,a.pmcalibstdtp_no pmCalibStdTpNo		");
 		query.append("       ,a.measure_range measureRange			");
 		query.append("FROM   TAPMCALIBSTDTP							");

        query.getAndQuery("a.comp_no", conditionParam);

        query.append("ORDER BY  1									");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
    
  @Override
  public List findStdCheckPointList(String keySearchVal, Map<String, String> columnMap,
          Map<String, String> conditionParam, String lang, String acLength, User user) {
      
      QueryBuffer query = new QueryBuffer();
      
      query.append("SELECT                       ");
      query.append("     x.comp_no               ");
      query.append("   , x.std_check_point_id    ");
      query.append("   , x.std_check_point_no    ");
      query.append("   , x.check_point_type      ");
      query.append("   , x.check_point           ");
      query.append("   , x.check_value           ");
      query.append("   , x.uom                   ");
      query.append("   , x.part_id               ");
      query.append("   , x.is_active             ");
      query.append("   , x.remark                ");
      query.append("FROM TASTDCHECKPOINT x       ");
      
      query.getLikeQuery("x.check_point", keySearchVal);
      query.getAndQuery("x.comp_no", conditionParam);
      query.getAndQuery("x.std_check_point_no", conditionParam);
      query.getAndQuery("x.check_point_type", conditionParam);
      query.getAndQuery("x.check_point", conditionParam);
      query.getAndQuery("x.check_value", conditionParam);
      
      query.append("ORDER BY  2                  ");
      
      return getJdbcTemplate().queryForList(query.toString(acLength));
  }
  
  @Override
  public List findStWrkWorkList(String keySearchVal, Map<String, String> columnMap,
          Map<String, String> conditionParam, String lang, String acLength, User user) {
	  
      QueryBuffer query = new QueryBuffer();
           
		query.append("SELECT 		");
		query.append("       SFACODE_TO_DESC(x.wo_type, 'WO_TYPE', 'SYS', x.comp_no, '"+user.getLang()+"') AS Zdisplay	");
		query.append("       ,x.stwrkwork_id 		");
		query.append("       ,SFACODE_TO_DESC(x.wo_type, 'WO_TYPE', 'SYS', x.comp_no, '"+user.getLang()+"') AS wo_type  		");
		query.append("       ,remark 		");
		query.append("FROM   TASTWRKWORK x		");
		query.append("WHERE  1=1		");



      query.getLikeQuery("SFACODE_TO_DESC(x.wo_type, 'WO_TYPE', 'SYS', x.comp_no, '"+user.getLang()+"')", keySearchVal);
      query.getAndQuery("comp_no", conditionParam);
      query.getAndQuery("stwrk_id", conditionParam);
      
      query.append("ORDER BY stwrkwork_id                  ");
      
      return getJdbcTemplate().queryForList(query.toString(acLength));
  }
  
  @Override
  public List findEduCourseList(String keySearchVal, Map<String, String> columnMap,
          Map<String, String> conditionParam, String lang, String acLength, User user) {
      
          QueryBuffer query = new QueryBuffer();
           
          query.append("SELECT        ");
          query.append("       DISTINCT( x.description)                        AS   Zdisplay    ");
          query.append("       ,x.educrslst_id                                 eduCrsLstId      ");
          query.append("       ,x.description                                  description      ");
          query.append("       ,SFACODE_TO_DESC(x.educrslst_kind,'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')  AS  trTypeDesc      ");
          query.append("       ,SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')  AS  eduCrsTypeDesc  ");
          query.append("       ,x.educrslst_type                               eduCrsType       ");
          query.append("       ,x.educrslst_kind                               trType           ");
          query.append("       ,x.edu_inst                                     trainAgency      ");
          query.append("       ,x.educert_id                                   AS eduCertId     ");
          query.append("       ,(SELECT                                                         ");
          query.append("               a.description                                            ");
          query.append("         FROM  TAEDUCERT a                                              ");
          query.append("         WHERE 1=1                                                      ");
          query.append("         AND   a.comp_no = x.comp_no                                    ");
          query.append("         AND   a.educert_id = x.educert_id                              ");
          query.append("       )                                               AS eduCertDesc   ");
          query.append("FROM TAEDUCRSLST x                                                      ");
          query.append("WHERE 1=1 ");
          query.getLikeQuery("x.description", keySearchVal);
          query.getAndQuery("x.comp_no", conditionParam);
          //B:초기교육 L:정기교육 M:직무교육
          if(!"".equals(String.valueOf(conditionParam.get("educrslst_type"))) && String.valueOf(conditionParam.get("educrslst_type")) != null)
          {
              String eduCrslstType = String.valueOf(conditionParam.get("educrslst_type"));
              if("BL".equals(eduCrslstType) || "LB".equals(eduCrslstType))
              {
                  query.append("AND    x.educrslst_type NOT IN ('B', 'L')   ");
              }
              else if("BM".equals(eduCrslstType) || "MB".equals(eduCrslstType))
              {
                  query.append("AND    x.educrslst_type NOT IN ('B', 'M')   ");
              }
              else if("LM".equals(eduCrslstType) || "ML".equals(eduCrslstType))
              {
                  query.append("AND    x.educrslst_type NOT IN ('L', 'M')   ");
              }
              else
              {
                  query.append("AND    x.educrslst_type != '" + String.valueOf(conditionParam.get("educrslst_type")) + "'");
              }
          }
          
          query.append("AND    x.is_last_version = 'Y'                                          ");
          query.append("AND    x.is_use = 'Y'                                          ");
          
          query.append("ORDER BY  1                                                             ");
      
      return getJdbcTemplate().queryForList(query.toString(acLength));
  }
  
  
  @Override
  public List findEduCertList(String keySearchVal, Map<String, String> columnMap,
          Map<String, String> conditionParam, String lang, String acLength, User user) {
      
          QueryBuffer query = new QueryBuffer();
           
          query.append("SELECT                                                ");
          query.append("      DISTINCT(x.cert_eq_desc || ' ' || x.description)     AS Zdisplay         ");
          query.append("      ,x.description        AS eduCertDesc            ");
          query.append("      ,x.validity_year      AS validityYear           ");
          query.append("      ,x.validity_time      AS validityTime           ");
          query.append("      ,x.issue_auth         AS issueAuth              ");
          query.append("      ,x.cert_create_date   AS certCreateDate         ");
          query.append("      ,x.educert_id         AS eduCertId              ");
          query.append("      ,x.educert_no         AS eduCertNo              ");
          query.append("      ,x.cert_eq_desc       AS certEqDesc             ");
          query.append("FROM  TAEDUCERT x                                     ");
          query.append("WHERE 1=1                                             ");
          query.getLikeQuery("x.description", keySearchVal);
          query.getAndQuery("x.comp_no", conditionParam);
          
          query.append("ORDER BY  1                                                             ");
      
      return getJdbcTemplate().queryForList(query.toString(acLength));
  }
  
  @Override
  public List findEduDeptList(String keySearchVal, Map<String, String> columnMap,
          Map<String, String> conditionParam, String lang, String acLength, User user) {
      
          QueryBuffer query = new QueryBuffer();
           
          
          query.append("SELECT                                         ");
          query.append("       DISTINCT(x.description)     AS Zdisplay ");
          query.append("       ,x.comp_no                   compNo      ");
          query.append("       ,x.edudept_id               eduDeptId   ");
          query.append("       ,x.edudept_no               eduDeptNo   ");
          query.append("       ,x.description              description ");
          query.append("       ,x.ord_no                   ordNo       ");
          query.append("       ,x.remark                   remark      ");
          query.append(" FROM TAEDUDEPT x                              ");
          query.append(" WHERE 1=1                                     ");
          query.getLikeQuery("x.description", keySearchVal);
          query.getAndQuery("x.comp_no", conditionParam);
          
          
          query.append("ORDER BY  1                                                             ");
      
      return getJdbcTemplate().queryForList(query.toString(acLength));
  }
  
  @Override
  public List findStdEqSpecList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,String lang, String acLength, User user) {
  		QueryBuffer query = new QueryBuffer();
  	    
  	    
  	    query.append("SELECT                                           ");
  	    query.append("       DISTINCT(x.description)     AS Zdisplay   ");
  	    query.append("       ,x.educrscert_id            eduCrsCertId  ");
  	    query.append("       ,x.educrslst_id             eduCrsLstId   ");
  	    query.append("       ,x.description              description   ");
  	    query.append("FROM TAEDUCRSCERT x                              ");
  	    query.append("WHERE 1=1 ");
  	
  	    query.getLikeQuery("x.description", keySearchVal);
  	    query.getAndQuery("x.comp_no", conditionParam);
  	    query.getAndQuery("x.educrslst_id", conditionParam);
  	    
  	    query.append("ORDER BY  1                                                             ");
  	
  	    return getJdbcTemplate().queryForList(query.toString(acLength));
  }

    @Override
    public List findTchList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String string, String acLength,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("      DISTINCT(y.emp_name)  AS Zdisplay       ");
        query.append("      ,y.emp_id             AS eduTchEmpId    ");
        query.append("      ,y.emp_name           AS eduTchDesc     ");
        query.append("      ,(SELECT                                ");
        query.append("              a.description                   ");
        query.append("        FROM  TADEPT a                        ");
        query.append("        WHERE 1=1                             ");
        query.append("        AND   a.comp_no = y.comp_no           ");
        query.append("        AND   a.dept_id = y.dept_id           ");
        query.append("      )                     AS eduTchDeptDesc ");
        query.append("      ,y.dept_id            AS eduTchDeptId   ");
        query.append("      ,x.edutch_id          AS eduTchId       ");
        query.append("FROM  TAEDUTCH x                              ");
        query.append("      ,TAEMP y                                ");
        query.append("WHERE 1=1                                     ");
        query.append("AND   x.comp_no = y.comp_no                   ");
        query.append("AND   x.emp_id = y.emp_id                     ");
        query.append("AND   x.is_use = 'Y'                          ");
        query.getLikeQuery("y.emp_name", keySearchVal);
        if(String.valueOf(conditionParam.get("eduspecial_id")) != null && !"".equals(String.valueOf(conditionParam.get("eduspecial_id"))))
        {
            query.append("AND   x.edutch_id IN (SELECT                      ");
            query.append("                            aa.edutch_id          ");
            query.append("                      FROM  TAEDUSPECIALTCH aa    ");
            query.append("                      WHERE 1=1                   ");
            query.getAndQuery("aa.comp_no", conditionParam);
            query.getAndQuery("aa.eduspecial_id", conditionParam);
            query.append("                     )                            ");
        }
        if(String.valueOf(conditionParam.get("educert_id")) != null && !"".equals(String.valueOf(conditionParam.get("educert_id"))))
        {
            query.getAndQuery("x.educert_id", conditionParam);
            query.append("AND   x.tch_type = 'A02'      ");
        }
        
        query.append("ORDER BY  1                                   ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }

    @Override
    public List findChargList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,String lang, String acLength, User user) {
          QueryBuffer query = new QueryBuffer();
          
          
          query.append("SELECT                                                          ");
          query.append("         x.comp_no                                              ");
          query.append("        ,x.charg                                    as Zdisplay ");
          query.append("        ,X.part_id                                              ");
          query.append("        ,x.wcode_id                                             ");
          query.append("        ,(SELECT a.part_no                                      ");
          query.append("            FROM TAPARTS a                                      ");
          query.append("            WHERE a.comp_no=x.comp_no                           ");
          query.append("            AND a.part_id=x.part_id)                partNo      ");
          query.append("        ,(SELECT a.wname                                        ");
          query.append("            FROM TAWAREHOUSE a                                  ");
          query.append("            WHERE a.comp_no=x.comp_no                           ");
          query.append("            AND a.wcode_id=x.wcode_id)              description ");
          query.append("       ,(SELECT                                               ");
          query.append("               pt.description                                 ");
          query.append("         FROM  TAPARTS pt                                     ");
          query.append("         WHERE 1=1                                            ");
          query.append("         AND   pt.comp_no = x.comp_no                         ");
          query.append("         AND   pt.part_id = (SELECT aa.p_part_id FROM TAPARTS aa WHERE aa.part_id = x.part_id)  ");
          query.append("       )              AS parentPart                            ");
          query.append("        ,x.charg                                    charg       ");
          query.append("        ,x.charg                                    chargDesc   ");
          query.append("        ,x.stock_qty                                stockQty    ");
          query.append("FROM TAPTSTOCK x                                                ");
          query.append("WHERE 1=1                                                       ");

          query.getLikeQuery("x.charg", keySearchVal);
          query.getAndQuery("x.comp_no", conditionParam);
          query.getAndQuery("x.part_id", conditionParam);
          query.getAndQuery("x.wcode_id", conditionParam);
          
          query.append("ORDER BY  1                                                             ");
      
          return getJdbcTemplate().queryForList(query.toString(acLength));
    }
    
    @Override
    public List findEmpWrkspcList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,String lang, String acLength, User user) {
          QueryBuffer query = new QueryBuffer();
          
          query.append("SELECT                                                                                ");
          query.append("    y.emp_name||'/'||SFACODE_TO_DESC(x.wrkspc_type,'WRKSPC_TYPE','SYS','','ko')||'/'||(SELECT A.description FROM TADEPT A WHERE A.comp_no=y.comp_no AND A.dept_id=y.dept_id) AS Zdisplay ");
          query.append("    ,x.comp_no                                                                        ");
          query.append("    ,x.empwrkspc_id                                                                   ");
          query.append("    ,x.emp_id                                                                         ");
          query.append("    ,y.emp_name                                                 empwrkspcName         ");
          query.append("    ,x.wrkspc_type                                                                    ");
          query.append("   ,SFACODE_TO_DESC(x.wrkspc_type,'WRKSPC_TYPE','SYS','','ko')  wrkspcTypeDesc        ");
          query.append("   ,x.wrkspc_grade                                                                    ");
          query.append("   ,SFACODE_TO_DESC(x.wrkspc_grade,'WRKSPC_GRADE','SYS','','ko')  wrkspcGradeDesc     ");
          query.append("   ,(SELECT A.description FROM TADEPT A WHERE A.comp_no=y.comp_no AND A.dept_id=y.dept_id)  deptDesc		");
          query.append("   ,y.position                  									position     		");
          query.append("FROM TAEMPWRKSPC x INNER JOIN TAEMP y ON x.comp_no=y.comp_no and x.emp_id=y.emp_id         ");
          query.append("WHERE 1=1                                                                             ");
          query.append(" AND  y.is_join='Y'                                                                     ");
          
          query.getLikeQuery("y.emp_name", keySearchVal);
          query.getAndQuery("x.comp_no", conditionParam);
          
         if(!"".equals(conditionParam.get("wrkspc_type")))
          {
          query.getAndQuery("x.wrkspc_type", conditionParam);
          }
         
          
          query.append("ORDER BY  x.emp_id                                                             ");
          
          return getJdbcTemplate().queryForList(query.toString(acLength));
    }
    
    public List findMnginsList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,String lang, String acLength, User user) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("        x.description ||'/' ||                    ");
        query.append("        (SELECT a.description                     ");
        query.append("        FROM TAEQLOC a                            ");
        query.append("        WHERE a.comp_no=x.comp_no                 ");
        query.append("        AND a.eqloc_id=x.aploc_id                 ");
        query.append("        AND eqloc_lvl_type='F')    AS Zdisplay    ");
        query.append("        ,x.comp_no                                ");
        query.append("        ,x.description                            ");
        query.append("        ,x.mnginslst_id                           ");
        query.append("        ,x.aploc_id                               ");
        query.append("        ,(SELECT a.description                    ");
        query.append("        FROM TAEQLOC a                            ");
        query.append("        WHERE a.comp_no=x.comp_no                 ");
        query.append("        AND a.eqloc_id=x.aploc_id                 ");
        query.append("        AND eqloc_lvl_type='F')     aplocDesc     ");
        query.append("FROM TAMNGINSLST x                                ");
        query.append("WHERE 1=1                                         ");
        query.getLikeQuery("x.description", keySearchVal);
        query.getAndQuery("x.comp_no", conditionParam);
        query.append("ORDER BY  x.mnginslst_id                          ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
  }
    
    public List findPtSerialList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,String lang, String acLength, User user) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 													");
        query.append(" 		   x.sernr             				Zdisplay		");
        query.append("        ,x.comp_no       									");
        query.append("        ,x.ptsernr_id           							");
        query.append("        ,x.part_id              							");
        query.append("		  ,(SELECT a.description 							");
        query.append("        FROM TAPARTS a 									");
        query.append("        WHERE comp_no=x.comp_no 							");
        query.append("        AND a.part_id=x.part_id)        	partDesc		");
        query.append("        ,x.wcode_id             							");
        query.append("		  ,(SELECT a.wname 									");
        query.append("         FROM TAWAREHOUSE a 								");
        query.append("         WHERE a.wcode_id=x.wcode_id) 	wname			");
        query.append("        ,x.sernr                							");
        query.append("        ,x.serge                							");
        query.append("        ,x.charg                 							");
        query.append("        ,x.ptsernr_status       							");
        query.append("FROM TAPTSERNR x											");
        query.append("WHERE 1=1													");
        
        query.getLikeQuery("x.sernr", keySearchVal);
        
        query.getAndQuery("x.comp_no", conditionParam);
        query.getAndQuery("x.part_id", conditionParam);
        query.getAndQuery("x.wcode_id", conditionParam);
        
        query.append("ORDER BY x.ptsernr_id DESC							 	");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
  }
    
    @Override
    public List findProfList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String string, String acLength,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("      DISTINCT(y.emp_name)  AS Zdisplay       ");
        query.append("      ,y.emp_id             AS eduProfEmpId   ");
        query.append("      ,y.emp_name           AS eduProfDesc    ");
        query.append("      ,(SELECT                                ");
        query.append("              a.description                   ");
        query.append("        FROM  TADEPT a                        ");
        query.append("        WHERE 1=1                             ");
        query.append("        AND   a.comp_no = y.comp_no           ");
        query.append("        AND   a.dept_id = y.dept_id           ");
        query.append("      )                     AS eduProfDeptDesc");
        query.append("      ,(SELECT                                ");
        query.append("              b.description                   ");
        query.append("        FROM  TAEDUDEPT b                     ");
        query.append("        WHERE 1=1                             ");
        query.append("        AND   b.comp_no = x.comp_no           ");
        query.append("        AND   b.edudept_id = x.edudept_id     ");
        query.append("        AND   b.is_use = 'Y'                  ");
        query.append("      )                     AS eduDeptDesc    ");
        query.append("      ,y.dept_id            AS eduProfDeptId  ");
        query.append("      ,x.edudept_id         AS eduDeptId      ");
        query.append("      ,x.eduprof_id         AS eduProfId      ");
        query.append("FROM  TAEDUPROF x                             ");
        query.append("      ,TAEMP y                                ");
        query.append("WHERE 1=1                                     ");
        query.append("AND   x.comp_no = y.comp_no                   ");
        query.append("AND   x.emp_id = y.emp_id                     ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getLikeQuery("y.emp_name", keySearchVal);
        query.append("ORDER BY  1                                   ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }

    @Override
    public List findEhrdEduUserList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String string, String acLength,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
//        query.append("      DISTINCT(x.sq_curm_nm)AS Zdisplay           ");
        query.append("      x.sq_curm_nm		  AS Zdisplay           ");
        query.append("      ,x.crs_code           AS ehrdCrsCode        ");
        query.append("      ,x.sq_year            AS ehrdSqYear         ");
        query.append("      ,x.sq_no              AS ehrdSqNo           ");
        query.append("      ,x.sq_curm_nm         AS ehrdSqCurmNm       ");
        query.append("      ,x.study_start_date   AS ehrdStudyStartDate ");
        query.append("      ,x.study_end_date     AS ehrdStudyEndDate   ");
        query.append("      ,SFACODE_TO_DESC((CASE WHEN y.graduate_state_code = '02'    ");
        query.append("            THEN 'C'                                              ");
        query.append("            ELSE 'A'                                              ");
        query.append("       END                                                        ");
        query.append("      ),'EDU_PLAN_STATUS','SYS','"+user.getCompNo()+"','ko')    studyCompleteDesc  ");
        query.append("      ,CASE WHEN y.graduate_state_code = '02'     ");
        query.append("            THEN 'C'                              ");
        query.append("            ELSE 'A'                              ");
        query.append("       END                  AS studyComplete      ");
//        query.append("FROM  EHRD_VW_AI_EDU_USER x                       ");
        query.append("FROM EHRD_VW_CRS x INNER JOIN EHRD_VW_AI_EDU_USER y ");
        query.append("    ON x.crs_code = y.crs_code AND x.sq_year = y.sq_year AND x.sq_no = y.sq_no ");
        query.append("WHERE 1=1                                         ");
        if(conditionParam != null)
        {
            query.append("AND   to_char(y.user_no) IN (SELECT            ");
            //test 계정의 user_no가 EHRD에 존재하지 않고 문자로 되어 있어서 추후 정리가 다되면 지우고 user_no만
//            query.append("                          CASE WHEN a.user_no = 'DEVELOPER' THEN '13071' ELSE a.user_no END AS user_no");
            query.append("                          a.user_no   ");
            query.append("                    FROM  TAUSER a    ");
            query.append("                    WHERE 1=1         ");
            query.append("                    AND   a.comp_no = '" + user.getCompNo() + "'");
            query.getAndQuery("a.emp_id", conditionParam);
            query.append("                   )                  ");
        }
        query.getLikeQuery("x.sq_curm_nm", keySearchVal);
        query.append("GROUP BY x.crs_code, x.sq_year, x.sq_no, x.sq_curm_nm, x.study_start_date, x.study_end_date, y.graduate_state_code    ");
        query.append("ORDER BY  1                                   ");

        return getJdbcTemplate().queryForList(query.toString(acLength));
    }

    @Override
    public List findEduUserPlanList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String string, String acLength,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                             ");
        query.append("      DISTINCT(x.description) AS Zdisplay          ");
        query.append("      ,x.description          AS eduUserPlanDesc   ");
        query.append("      ,x.result_start_date    AS resultStartDate   ");
        query.append("      ,x.result_end_date      AS resultEndDate     ");
        query.append("      ,x.ehrd_sq_year         AS ehrdSqYear        ");
        query.append("      ,x.ehrd_sq_no           AS ehrdSqNo          ");
        query.append("      ,x.ehrd_sq_curm_nm      AS ehrdSqCurmNm      ");
        query.append("      ,x.eduuserplan_id       AS eduUserPlanId     ");
        query.append("FROM  TAEDUUSERPLAN x                              ");
        query.append("      ,TAEDUCRSLST y                               ");
        query.append("WHERE 1=1                                          ");
        query.append("AND   x.comp_no = y.comp_no                        ");
        query.append("AND   x.educrslst_id = y.educrslst_id              ");
        //B:초기교육 L:정기교육 M:직무교육
        if(!"".equals(String.valueOf(conditionParam.get("educrslst_type"))) && String.valueOf(conditionParam.get("educrslst_type")) != null)
        {
            String eduCrslstType = String.valueOf(conditionParam.get("educrslst_type"));
            if("B".equals(eduCrslstType) || "B".equals(eduCrslstType))
            {
                query.append("AND   x.edu_status IN ('C', 'D')                  ");
                query.append("AND   y.educrslst_type = 'B'                      ");
            }
            else if("M".equals(eduCrslstType) || "M".equals(eduCrslstType))
            {
                query.append("AND   x.edu_status NOT IN ('C', 'D')              ");
                query.append("AND   y.educrslst_type = 'M'                      ");
                query.getAndQuery("x.emp_id", conditionParam);
            }
        }
        
        query.getAndQuery("x.comp_no", conditionParam);
        query.getLikeQuery("x.description", keySearchVal);
        query.append("ORDER BY  1                                        ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }

    @Override
    public List findEduTrplanJobList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String string, String acLength,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("      DISTINCT(x.description)   AS Zdisplay           ");
        query.append("      ,x.description            AS eduSpecialDesc     ");
        query.append("      ,x.edu_start_date         AS eduStartDate       ");
        query.append("      ,x.edu_end_date           AS eduEndDate         ");
        query.append("      ,(SELECT                                        ");
        query.append("              b.emp_name                              ");
        query.append("        FROM  TAEMP b                                 ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   b.comp_no = x.comp_no                   ");
        query.append("        AND   b.emp_id = x.emp_id                     ");
        query.append("      )                         AS empName            ");        
        query.append("      ,y.description            AS eduUserPlanDesc    ");
        query.append("      ,y.ehrd_sq_year           AS ehrdSqYear         ");
        query.append("      ,y.ehrd_sq_no             AS ehrdSqNo           ");
        query.append("      ,y.ehrd_sq_curm_nm        AS ehrdSqCurmNm       ");
        query.append("      ,y.result_start_date      AS ehrdStudyStartDate ");
        query.append("      ,y.result_end_date        AS ehrdStudyEndDate   ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.total_result                          ");
        query.append("        FROM  EHRD_VW_AI_EDU_USER a                   ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.crs_code = y.ehrd_crs_code            ");
        query.append("        AND   a.sq_year = y.ehrd_sq_year              ");
        query.append("        AND   a.sq_no = y.ehrd_sq_no                  ");
        query.append("        AND   a.crs_apply_code = y.ehrd_crs_apply_code");
        query.append("      )                         AS ehrdTotalResult    ");
        query.append("      ,(SELECT                                        ");
        query.append("              a.graduate_state_code_name              ");
//        query.append("              CASE WHEN a.graduate_state_code = '02'  ");
//        query.append("                   THEN 'Y'                           ");
//        query.append("                   ELSE 'N'                           ");
//        query.append("              END                                     ");
        query.append("        FROM  EHRD_VW_AI_EDU_USER a                   ");
        query.append("        WHERE 1=1                                     ");
        query.append("        AND   a.crs_code = y.ehrd_crs_code            ");
        query.append("        AND   a.sq_year = y.ehrd_sq_year              ");
        query.append("        AND   a.sq_no = y.ehrd_sq_no                  ");
        query.append("        AND   a.crs_apply_code = y.ehrd_crs_apply_code");
        query.append("      )                         AS ehrdFirstComplete  ");
        query.append("      ,''                       AS ehrdRaterName      ");
        query.append("      ,x.emp_id                 AS empId              ");
        query.append("      ,y.ehrd_crs_code          AS ehrdCrsCode        ");
        query.append("      ,x.eduuserplan_id         AS eduUserPlanId      ");
        query.append("      ,x.eduuserplansp_id       AS eduUserPlanSpId    ");
        query.append("      ,x.eduspecial_id          AS eduSpecialId       ");
        query.append("FROM  TAEDUSPECIAL x                                  ");
        query.append("      ,TAEDUUSERPLAN y                                ");
        query.append("WHERE 1=1                                             ");
        query.append("AND   x.comp_no = y.comp_no(+)                        ");
        query.append("AND   x.eduuserplan_id = y.eduuserplan_id(+)          ");
        query.getAndQuery("x.comp_no", conditionParam);
        query.getAndQuery("x.emp_id", conditionParam);
        query.getLikeQuery("x.description", keySearchVal);
        query.append("ORDER BY  1                                           ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }
    @Override
    public List findStWrkPointList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String string, String acLength,User user) {

    	 QueryBuffer query = new QueryBuffer();
    	 
    	query.append("SELECT																		");
    	 query.append("      DISTINCT(x.check_point)   AS Zdisplay,           						");
        query.append("		x.stwrk_point_id stwrk_point_id,										");
        query.append("		x.stwrk_point_no stdCheckPointNo,										");
        query.append("		(SELECT description FROM TASTWRKLST WHERE comp_no = x.comp_no AND stwrk_id = x.stwrk_id) stwrkDesc,		");
        query.append("		x.step_num stepNum,														");
        query.append("		x.check_point check_point,												");
        query.append("		x.check_method checkMethod,												");
        query.append("		x.fit_basis fitBasis,													");
        query.append("		SFACODE_TO_DESC(x.check_type,'CHECK_TYPE','SYS','','"+user.getLangId()+"') checkTypeDesc,		");
        query.append("      x.check_type checkType,                                                 ");
        query.append("      x.eqasmb_id eqasmbId,                                                   ");
        query.append("       (SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id =x.eqasmb_id) eqAsmbDesc,                                        		");
        query.append("      x.check_min checkMin,                                                   ");
        query.append("      x.check_max checkMax,                                                   ");
        query.append("      x.uom,                                                                  ");
        query.append("      x.check_basis_val checkBasisVal,                                        ");
        query.append("      x.is_active isActive,                                                   ");
        query.append("		x.remark remark,														");
        query.append("		x.schedule_type scheduleType,											");
        query.append("      SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') scheduleTypeDesc,    ");
        query.append("      x.cycle,                                                      			");
        query.append("      x.period_type 								periodType,      			");
        query.append("      SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') periodTypeDesc,          ");
        query.append("      x.USAGE,                                                      			");
        query.append("		x.is_force isForce,														");
        query.append("		NVL(x.is_stopeq, 'N') isStopEq,											");
        query.append("      SFACODE_TO_DESC(x.fins_type, 'FINS_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') isFins,          ");
//        query.append("		NVL(x.is_fins, 'N') isFins,												");
        query.append("		NVL(x.is_funcins, 'N') isFuncins,										");
        query.append("		x.std_check_point_id stdCheckPointId									");
        query.append("FROM   TASTWRKPOINT x															");
        query.append("WHERE  1=1																	");
        query.getAndQuery("x.comp_no", conditionParam);
        query.getLikeQuery("x.check_point", keySearchVal);
        query.append("ORDER BY  1                                           ");
        
    	return getJdbcTemplate().queryForList(query.toString(acLength));
    }
    
    @Override
    public List findEduCourseSubList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String string, String acLength,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("      DISTINCT(x.description)   AS Zdisplay       ");
        query.append("      ,x.description            AS courseListDesc ");
        query.append("      ,x.course_time            AS courseTime     ");
        query.append("      ,x.is_use                 AS isUse          ");
        query.append("      ,x.courselist_id          AS courseListId   ");
        query.append("FROM  TAEDUCOURSELIST x                           ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.is_use = 'Y'                              ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.append("ORDER BY  1                                   ");

        return getJdbcTemplate().queryForList(query.toString(acLength));
    }

    @Override
    public List findEduEqTypeList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String string, String acLength,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("      DISTINCT(x.description)   AS Zdisplay       ");
        query.append("      ,x.edueqtype_no           AS eduEqTypeNo    ");
        query.append("      ,x.description            AS eduEqTypeDesc  ");
        query.append("      ,x.is_use                 AS isUse          ");
        query.append("      ,x.edueqtype_id           AS eduEqTypeId    ");
        query.append("FROM  TAEDUEQTYPE x                               ");
        query.append("WHERE 1=1                                         ");
        query.append("AND   x.is_use = 'Y'                              ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.append("ORDER BY  1                                   ");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }
    
    @Override
    public List findRptRinsEditList(String keySearchVal, Map<String, String> columnMap,Map<String, String> conditionParam, String string, String acLength,User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT 		");
		query.append("			''                                                                AS seqNo			");
		query.append("			,''                                                               AS isDelCheck		");
		query.append("			,d.pm_no                                                          AS pmNo			");
		query.append("			,CASE WHEN d.work_kind ='FUNCINS'													");
		query.append("			      THEN SFACODE_TO_DESC(d.work_kind,'WORK_KIND','SYS','','ko')					");
		query.append("			      WHEN d.work_kind IS NULL														");
		query.append("			      THEN SFACODE_TO_DESC('RINS','PMI_TYPE','SYS','','ko')							");
		query.append("			 END                                                              AS pmTypeDesc		");
		query.append("			,A.wkor_date AS inspectDate		");
		query.append("			,(SELECT aa.description FROM taequipment aa WHERE aa.comp_no = E.comp_no AND aa.equip_id = E.equip_id )AS equipDesc		");
		query.append("			,d.description AS pmDesc		");
		query.append("			,SFACODE_TO_DESC(A.pmsched_status,'SCHED_STATUS','SYS','','ko')   AS pmSchedStatus		");
		query.append("			,SFACODE_TO_DESC(A.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','ko') AS rsltStatusDesc		");
		query.append("			,(SELECT aa.emp_name FROM taemp aa WHERE aa.comp_no = A.comp_no AND aa.emp_id = A.emp_id)AS manager		");
		query.append("			,A.pminslist_id														AS pminslistId	");
		query.append("			,f.pminspoint_id													AS pmInspointId		");
		query.append("			,d.pm_id															AS pmId");
		query.append("		FROM tapminslist A INNER JOIN tawrkdayrptpm b");
		query.append("		ON	 A.comp_no = b.comp_no 		");
		query.append("		AND A.pminslist_id = b.pmins_id		");
		query.append("		AND A.pmsched_status='C'		");
		query.append("		INNER JOIN tawrkdayrpt c ON b.comp_no = c.comp_no		");
		query.append("		AND b.wrkdayrpt_id = c.wrkdayrpt_id		");
		query.append("		AND c.wrkdayrpt_status = 'C'		");
		query.append("		INNER JOIN tapmlst d ON A.comp_no =d.comp_no		");
		query.append("		AND A.pmlst_id = d.pmlst_id		");
		query.append("		INNER JOIN tapmequip E	ON d.comp_no = E.comp_no	");
		query.append("		AND d.pm_id = E.pm_id		");
        query.getAndQuery("x.comp_no", user.getCompNo());
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
    }

	@Override
	public List findRptRinsEditRptList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam, String string, String acLength, User user) {
		 
			QueryBuffer query = new QueryBuffer();
			
			query.append("SELECT 		");
			query.append("		A.pminslist_id  			AS pminslistId			");
			query.append("		,SFACODE_TO_DESC(A.pm_kind,'PM_KIND','SYS','','ko')  AS pmkindDesc		");
			query.append("		,(SELECT aa.description FROM taequipment aa 	");
			query.append("		,WHERE aa.equip_id = A.equip_id)	AS equipdesc 	");
			query.append("		,A.description 						AS description	");
			query.append("		,A.REMARK 							AS  remark		");
			query.append("		,A.CONTENT 							AS CONTENT		");
			query.append("		,(SELECT aa.emp_name FROM taemp aa 					");
			query.append("		   WHERE aa.comp_no = A.comp_no 					");
			query.append("		   AND aa.emp_id = A.emp_id)		AS updByDesc 	");
			query.append("		,A.upd_date 						AS updDate		");
			query.append("		,A.zpminslist_id 					AS zpminslistId	");
			query.append("FROM 	tzpminslist A										");
			query.append("LEFT OUTER JOIN tzinsupdrptpm b							");
			query.append("ON 	A.comp_no = b.comp_no								");
			query.append("AND 	A.zpminslist_id = b.zpmlinslist_id					");
			query.append("LEFT OUTER JOIN tzinsupdrpt c								");
			query.append("ON 	b.comp_no = c.comp_no								");
			query.append("AND 	b.zinsupdrpt_id = c.zinsupdrpt_id					");
			query.append("AND 	c.appr_status IN('W','D')							");
	        query.getAndQuery("a.comp_no", user.getCompNo());
	        
	        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
}
