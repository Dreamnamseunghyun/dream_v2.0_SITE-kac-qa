package dream.comm.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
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
public class MaFinderAcDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaFinderAcDAO
{
    public List findAutoCompleteCommon(String keySearchCol, String keySearchVal,
            Map<String, String> columnMap, String tableName,
            Map<String, String> conditionParam, Map<String, String> labelMap, String acLength, String lang)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String columnName= "";
        String colNm = "";
        //if(acLength == "" + acLength == "null") acLength = "10";
        
        query.append("SELECT                                                    ");
        int colSeq = 1;
        for( String key : columnMap.keySet() ){
            

            if(labelMap != null && labelMap.containsKey(key)) colNm = columnMap.size() == colSeq? " \""+labelMap.get(key)+"\"":" \""+labelMap.get(key)+"\",";
            else  colNm = columnMap.size() == colSeq? " \"Z"+colSeq+"\"":" \"Z"+colSeq+"\",";
            
            columnName = String.valueOf(columnMap.get(key));
            
            if(!(acLength == "" || acLength == "null"))
            {
            	columnName = colSeq == 1? "DISTINCT TOP "+ acLength +" "+ columnName +" ":columnName;
            }
            else
            {
            	columnName = colSeq == 1? "DISTINCT("+columnName+")":columnName;
            }
            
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
//        if(!(acLength == "" || acLength == "null")) query.append("AND rownum <= "+acLength+"                                 ");
        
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
        QuerySqlBuffer query = new QuerySqlBuffer();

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
        
        String rtnCnt = QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
        
        return Integer.parseInt(rtnCnt);
    }

    public List findSysDirDescCode(String sValue, String codeType, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       ISNULL((select aa.key_name                            ");
        query.append("            from talang aa                                ");
        query.append("            where  lang = '"+user.getLangId()+"'          ");
        query.append("            and x.key_type = aa.key_type                  ");
        query.append("            and x.key_no = aa.key_no), x.description)     ");
        query.append("       description,                                       ");
        query.append("       CDSYSD_NO as code                                  ");
        query.append("FROM   TACDSYSD x                                         ");
        query.append("WHERE  1=1                                                ");
        query.append("  AND  cdsysm_id = (SELECT cdsysm_id                      ");
        query.append("                      FROM TACDSYSM                       ");
        query.append("                      WHERE list_type='" + codeType + "'  ");
        query.append("                  )                                       ");
        query.getLikeQuery("dbo.SFACODE_TO_DESC(cdsysd_no,list_type,'SYS','','"+user.getLangId()+"')", sValue);
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    public List findCdsysd(String keySearchVal,Map<String, String> colMap, Map<String, String> conditionParam, String lang, String acLength, User user) {

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("      SELECT                 								    	");
        query.append("             ISNULL((select aa.key_name							");
        query.append("                  from talang aa									");
        query.append("                  where  lang = '"+lang+"'			            ");
        query.append("                  and x.key_type = aa.key_type					");
        query.append("                  and x.key_no = aa.key_no), x.description)		");
        query.append("             Zdisplay									        	");
        query.append("      		 ,ROW_NUMBER() OVER(ORDER BY cdsysd_id DESC)rownum  ");
        query.append("             ,ISNULL((select aa.key_name							");
        query.append("                  from talang aa									");
        query.append("                  where  lang = '"+lang+"'			            ");
        query.append("                  and x.key_type = aa.key_type					");
        query.append("                  and x.key_no = aa.key_no), x.description)		");        
        query.append("             description									    	");
        query.append("             ,cdsysd_no									    	");
        query.append("      FROM   TACDSYSD x											");
        query.append("      WHERE  1=1													");
        query.append("        AND  cdsysm_id = (SELECT cdsysm_id						");
        query.append("      						FROM TACDSYSM						");
        query.append("      						WHERE 1 = 1							");
                            
        query.getAndQuery("list_type", conditionParam);
        query.getAndQuery("is_use", conditionParam);
        query.getAndQuery("param1", conditionParam);
        query.getAndQuery("param2", conditionParam);
        
        query.append("					        )										");
        query.getLikeQuery("dbo.SFACODE_TO_DESC(cdsysd_no,list_type,'SYS','','"+lang+"')", keySearchVal);
        query.append("ORDER BY  1														");
        
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	public List findUser(String keySearchVal,Map<String, String> colMap, Map<String, String> conditionParam, String lang, String acLength, User user) {
		
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("SELECT                                                    		");
		query.append("       DISTINCT(x.user_no+','+y.emp_name) AS Zdisplay				");//First one only For Display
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();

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
		query.append("       ,dbo.SFACODE_TO_DESC(x.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"') AS eqStatusDesc");
		query.append("       ,(SELECT pmcalibstdtp_id FROM TAEQTOOL WHERE comp_no = '"+user.getCompNo()+"' AND equip_id = x.equip_id) AS pmcalibstdtp_id");
		query.append("FROM   TAEQUIPMENT x												");
		query.append("WHERE  1 = 1                                              		");
		query.append("  AND comp_no = '"+user.getCompNo()+"'				     		");
		query.getLikeQuery("description", keySearchVal);
		query.getAndQuery("eq_status", conditionParam);
		query.getAndQuery("eqctg_type", conditionParam);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findEquipLoc(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("SELECT                                                    		");
		query.append("		 DISTINCT(description) AS Zdisplay 							");//First one only For Display
		query.append("		 ,description												");
		query.append("		 ,dept_id													");
		query.append("FROM   TADEPT														");
		query.append("WHERE  1 = 1                                              		");
		query.getAndQuery("comp_no", conditionParam);
		query.getLikeQuery("description", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findEmp(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("SELECT                                                    		");
		query.append("		DISTINCT(emp_name) AS Zdisplay								");//First one only For Display
		query.append(" 		,emp_name													");
		query.append(" 		,emp_id														");
		query.append(" 		,emp_no														");
		query.append(" 		,dept_id													    ");
		query.append("        ,grade                                                        ");
		query.append("      ,grade                                                    ");
		query.append(" 		,(SELECT description FROM TADEPT WHERE comp_no ='"+user.getCompNo()+"' AND dept_id = x.dept_id) AS deptDesc");
		query.append("       ,comp_no                                                     ");
		query.append("FROM  TAEMP x														");
		query.append("WHERE 1 = 1                                              			");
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();
	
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                                                    			");
		query.append("       DISTINCT('('+column_name+') '+DESCRIPTION) AS Zdisplay 		");//First one only For Display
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
	public List findParts(String keySearchVal, Map<String, String> colMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("  SELECT                                                    		");
		query.append("  		DISTINCT(full_desc) AS Zdisplay							");
		query.append("  		,full_desc												");
		query.append("  		,part_id												");
		query.append("  		,part_no												");
		query.append("  		,description											");
		query.append("  		,description+', '+pt_size AS partNameSize				");
		query.append("  		,pt_size												");
		query.append("  		,last_price												");
		query.append("  FROM  TAPARTS													");
		query.append("  WHERE 1 = 1                                              		");
		query.getAndQuery("comp_no", conditionParam);
		query.getLikeQuery("full_desc", keySearchVal);
		query.append("  ORDER BY  1														");

		 return getJdbcTemplate().queryForList(query.toString(acLength));
	}


	@Override
	public List findEhUser(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                                                    		");
		query.append("       y.key_name 				AS Zdisplay            			");//First one only For Display
		query.append("       ,y.key_name 				AS key_name						");
		query.append("       ,x.ehmenu_id 				AS ehmenu_id					");
		query.append("FROM   TAEHMENU x INNER JOIN TALANG y								");
		query.append("  ON   x.key_no+x.key_type = y.key_no+y.key_type                	");
		query.append(" AND   y.lang='"+lang+"'                 							");
		query.append(" AND   x.is_use = 'Y'                  							");
		query.getLikeQuery("key_name", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findLang(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                                                    		");
		query.append("       x.key_name 				AS Zdisplay        				");//First one only For Display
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
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                                                          	");
        query.append("       y.key_name 			AS Zdisplay                         ");//First one only For Display
        query.append("       ,y.key_name 			AS key_name							");
        query.append("       ,y.p_menu_id 			AS p_menu_id						");
        query.append("       ,y.menu_id 			AS menu_id							");
        query.append("FROM   TAMENU x INNER JOIN TALANG y         						");
        query.append("  ON   x.key_no=y.key_no AND x.key_type=y.key_type      			");
        query.append("WHERE  1=1                  										");     
        query.getLikeQuery("y.key_name", keySearchVal);
        query.append("ORDER BY  1                                                       ");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findWarehouse(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                                                    		");
		query.append("       x.wname 			AS Zdisplay        						");//First one only For Display
		query.append("       ,x.wname 			AS wname								");
		query.append("       ,x.wcode_id 		AS wcode_id								");
		query.append("       ,x.wcode 			AS wcode								");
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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
		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("SELECT                                                    		");
		query.append("       x.cert_name 				AS Zdisplay        				");//First one only For Display
		query.append("       ,x.certlist_id 			AS certlist_id					");
		query.append("       ,x.cert_no 				AS cert_no						");
		query.append("       ,x.cert_type 				AS cert_type					");
		query.append("       ,dbo.SFACODE_TO_DESC(x.cert_type,'CERT_TYPE','SYS','','"+user.getLangId()+"') AS certTypeDesc");
		query.append("FROM   TACERTLIST x												");
		query.append("WHERE  1=1                  										");     
		query.getLikeQuery("cert_name", keySearchVal);
		query.append("ORDER BY  1														");

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findDocctgList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();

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
		QuerySqlBuffer query = new QuerySqlBuffer();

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

	public List findCourseList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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

	public List findUsrdList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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

	public List findEqToolList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	 	QuerySqlBuffer query = new QuerySqlBuffer();
	 	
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
	 	QuerySqlBuffer query = new QuerySqlBuffer();
		
	 	query.append("SELECT												");
		query.append("       DISTINCT(description) 		AS Zdisplay			");
	 	query.append("       ,wrkcallist_id 			AS wrkcallist_id	");
	 	query.append("       ,description 				AS description		");
	 	query.append("       ,wrkcallist_no 			AS wrkcallist_no	");
	    query.append("FROM   TAWRKCALLIST  									");
	    query.append("WHERE  1=1				    						");
	    query.getLikeQuery("description", keySearchVal);
	    query.getAndQuery("comp_no", conditionParam);
	    query.append("ORDER BY description									");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	public List findCompList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
	 	QuerySqlBuffer query = new QuerySqlBuffer();
	 	
	 	query.append("SELECT											");
	 	query.append("       DISTINCT(description) 	AS Zdisplay			");
	 	query.append("       ,comp_no 				AS comp_no			");
	 	query.append("       ,description 			AS description		");
        query.append("FROM   TACOMP     								");
        query.append("WHERE  1=1				    					");
        query.getLikeQuery("description", keySearchVal);
	    query.append("ORDER BY description									");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findRcmList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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

	public List findEqAsmbList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		
	 	QuerySqlBuffer query = new QuerySqlBuffer();
	 	
	 	query.append("SELECT                                             	");
        query.append("       DISTINCT(description) 		AS Zdisplay         ");
        query.append("       ,eqasmb_id 				AS eqasmb_id		");
        query.append("       ,description 				AS description		");
        query.append("       ,is_eqtype_asmb 			AS is_eqtype_asmb	");
        query.append("       ,ord_no 					AS ord_no			");
        query.append("FROM   TAEQASMB                                 		");
        query.append("WHERE  1=1                                         	");
        query.getLikeQuery("description", keySearchVal);
        query.getAndQuery("comp_no",conditionParam);
        query.getAndQuery("equip_id", conditionParam);
        query.append("ORDER BY ord_no                                 		");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
	public List findTaskNoList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                               										");
		query.append("       DISTINCT(pmtaskmap_no)+'/'+description 	AS Zdisplay				");//First one only For Display
		query.append("       ,pmtaskmap_no 								AS pmtaskmap_no			");
		query.append("       ,pmtaskmap_id 								AS pmtaskmap_id			");
		query.append("FROM   TAPMTASKMAP														");
		query.append("WHERE  1 = 1                                              				");
		query.append("  AND  comp_no = '"+user.getCompNo()+"'				     				");
		query.getLikeQuery("pmtaskmap_no+description", keySearchVal);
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
	 	QuerySqlBuffer query = new QuerySqlBuffer();
	 	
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
	 	QuerySqlBuffer query = new QuerySqlBuffer();
	 	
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
        
        return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public List findRcmCrityValList(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String acLength, User user) {
		QuerySqlBuffer query = new QuerySqlBuffer();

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
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                 								    ");
        query.append("       ISNULL((select aa.key_name							");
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
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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
		QuerySqlBuffer query = new QuerySqlBuffer();
		
	 	query.append("SELECT																			");
        query.append("		 DISTINCT(x.description)								AS Zdisplay			");
        query.append("		 ,x.assbaselist_id										AS assBaseListId	");
        query.append("		 ,x.assbaselist_no										AS assBaseListNo	");
        query.append("		 ,x.description											AS assBaseListDesc	");
        query.append("		 ,x.is_use												AS isUseId			");
        query.append("		 ,dbo.SFACODE_TO_DESC(x.is_use,'IS_USE','SYS',''							");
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();
       
		query.append("SELECT																			");
        query.append("		 x.ass_eval												AS Zdisplay			");
        query.append("		 ,x.assbaselist_id										AS assBaseListId	");
        query.append("		 ,x.assbasepoint_id										AS assBasePointId	");
        query.append("		 ,x.assbasepval_id										AS assBasePvalId	");
        query.append("		 ,x.eval_value											AS evalValue		");
        query.append("		 ,x.ass_eval											AS assEval			");
        query.append("		 ,x.is_use												AS isUseId			");
        query.append("		 ,dbo.SFACODE_TO_DESC(x.is_use,'IS_USE','SYS',''							");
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
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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
	    
	    QuerySqlBuffer query = new QuerySqlBuffer();
	     
        query.append("SELECT                                            ");
        query.append("       dbo.SFACODE_TO_DESC(y.invt_proc_ltype,'INVT_PROC_LTYPE','SYS','','"+lang+"')  +' / '+dbo.SFACODE_TO_DESC(y.invt_proc_stype,'INVT_PROC_STYPE','SYS','','"+lang+"') as Zdisplay        ");
        query.append("       ,dbo.SFACODE_TO_DESC(y.invt_proc_stype,'INVT_PROC_STYPE','SYS','','"+lang+"')  invtProcStypeDesc   ");
        query.append("       ,dbo.SFACODE_TO_DESC(y.invt_proc_ltype,'INVT_PROC_LTYPE','SYS','','"+lang+"')  invtProcLtypeDesc   ");
        query.append("       ,y.invt_proc_stype invtProcStype           ");
        query.append("       ,y.invt_proc_ltype invtProcLtype           ");
        query.append("       ,y.invtprcph_id invtprcphId                ");
        query.append("       ,y.invtprctp_id invtprctpId                ");
        query.append("       ,y.ref_depart refDepart                    ");
        query.append("       ,y.ref_doc refDoc                          ");
        query.append("       ,y.doc_prefix docPrefix                   ");
        query.append("FROM   TAINVTPRCTP x INNER JOIN TAINVTPRCPH y     ");
        query.append("  ON   x.invtprctp_id = y.invtprctp_id            ");
        query.append("WHERE  1=1                            ");
        query.getLikeQuery("dbo.SFACODE_TO_DESC(y.invt_proc_ltype,'INVT_PROC_LTYPE','SYS','','"+lang+"')+dbo.SFACODE_TO_DESC(y.invt_proc_stype,'INVT_PROC_STYPE','SYS','','"+lang+"')", keySearchVal);
        query.getAndQuery("y.comp_no", conditionParam);
        query.getAndQuery("y.invtprctp_id", conditionParam);
        query.getAndQuery("y.is_use", conditionParam);

        return getJdbcTemplate().queryForList(query.toString(acLength));
	}

	@Override
	public List findWoList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
			String lang, String acLength, User loginUser) {
        
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                                                                    ");
        query.append("       description as Zdisplay,											");
        query.append("       wkor_id AS wkorId,                                                 ");
        query.append("       wo_no AS woNo,                                                     ");
        query.append("       description AS woDesc,                                             ");
        query.append("       dbo.SFACODE_TO_DESC(wo_status,'WO_STATUS','SYS','','"+loginUser.getLangId()+"') AS woStatusDesc,     ");
        query.append("		STUFF((SELECT ',' + b.description														");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.wkor_id = x.wkor_id															");
        query.append("              AND a.comp_no = x.comp_no														");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,						");
        query.append("		STUFF((SELECT ',' + c.full_desc														");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c 														");
        query.append("            WHERE a.comp_no = b.comp_no                                   ");
        query.append("                AND b.comp_no = c.comp_no                                 ");
        query.append("                AND a.equip_id = b.equip_id                               ");
        query.append("                AND b.eqloc_id = c.eqloc_id                               ");
        query.append("                AND a.wkor_id = x.wkor_id                                 ");
        query.append("                AND a.comp_no = x.comp_no									");					
        query.append("			FOR XML PATH('')), 1, 1, '') AS eqLocDesc,						");
        query.append("		(SELECT description													");
        query.append("		   FROM TADEPT														");
        query.append("		  WHERE comp_no = x.comp_no											");
        query.append("			AND dept_id = x.dept_id) 							deptDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+loginUser.getLangId()+"') 				woTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+loginUser.getLangId()+"') 		pmTypeDesc,	");
        query.append("		(SELECT emp_name												    ");
        query.append("		   FROM TAEMP													    ");
        query.append("		  WHERE comp_no = x.comp_no										    ");
        query.append("			AND emp_id = x.emp_id) 							empDesc,	    	");
        query.append("		STUFF((SELECT ',' + c.emp_name														");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEMP c 														");
        query.append("			WHERE a.comp_no = b.comp_no									    ");
        query.append("		      AND b.comp_no = c.comp_no								    ");
        query.append("		      AND a.equip_id = b.equip_id								    ");
        query.append("		      AND b.sub_mng_id = c.emp_id								    ");
        query.append("		      AND a.wkor_id = x.wkor_id								    ");
        query.append("                    AND a.comp_no = x.comp_no								    ");				
        query.append("		   FOR XML PATH('')), 1, 1, '') AS subMng						");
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT																");
        query.append("       description AS Zdisplay,										");
        query.append("       asset_id asset_id,												");
        query.append("       asset_no asset_no,												");
        query.append("       description description,										");
        query.append("       CONVERT(VARCHAR, CONVERT(DATE, acq_Date), 120)  acqDate,		");
        query.append("       REPLACE(CONVERT(VARCHAR,CONVERT(MONEY,buyer_amt),1),'.00','') buyerAmt,			");
        query.append("       REPLACE(CONVERT(VARCHAR,CONVERT(MONEY,dep_amt),1),'.00','') depAmt,				");
        query.append("       REPLACE(CONVERT(VARCHAR,CONVERT(MONEY,res_amt),1),'.00','') resAmt					");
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
		
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                                                                                        ");
        query.append("        x.pm_no pmNo,                                                                         ");
        query.append("        x.pm_no AS Zdisplay,                                                                  ");
        query.append("        x.description AS description,                                                         ");
        query.append("		STUFF((SELECT ',' + b.description														");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.pm_id = x.pm_id															");
        query.append("              AND a.comp_no = x.comp_no														");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc,											");
        query.append("        dbo.SFAIDTODESC(x.dept_id, '', 'DEPT' , '"+loginUser.getCompNo()+"') deptDesc,                           ");
        query.append("        (SELECT a.emp_name                                            ");
        query.append("         FROM   TAEMP a                                               ");
        query.append("         WHERE  a.emp_id = x.emp_id) empName,                         ");
        query.append("        dbo.SFACODE_TO_DESC(x.pm_type, x.wo_type+'_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') pmTypeDesc,                  ");
        query.append("        dbo.SFACODE_TO_DESC(x.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') scheduleType,    ");
        query.append("        CONVERT(VARCHAR, cycle) + dbo.SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') cycleDesc,");
        query.append("        x.cycle cycle,                                                                              ");
        query.append("        dbo.SFACODE_TO_DESC(x.period_type, 'PERIOD_TYPE', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') periodType,                                                                              ");
        query.append("        x.USAGE,                                                                              ");
        query.append("        '' lastSchDate,                                                                        ");
        query.append("        x.is_active isActive,                                                                  ");
        query.append("        x.pm_id pmId,                                                                          ");
        query.append("        x.pm_type pmType,                                                                      ");
        query.append("        x.remark remark,                                                                      ");
        query.append("        (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=x.pm_type AND list_type= x.wo_type+'_TYPE') param             ");
        query.append("FROM    TAPMLST x                                                                              ");
        query.append("WHERE   1=1											                                         ");
        query.getAndQuery("x.comp_no", conditionParam);
        query.getLikeQuery("x.pm_no", keySearchVal);

        query.append("ORDER BY x.description DESC								");
        
        return getJdbcTemplate().queryForList(query.toString(acLength));
	}
	
	@Override
    public List findEqCtgAsmbList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String acLength, User loginUser) {
        
        
		QuerySqlBuffer query = new QuerySqlBuffer();
        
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
		
		QuerySqlBuffer query = new QuerySqlBuffer();
		
		query.append("SELECT                                                    ");
		query.append("       description        AS Zdisplay,                 	");
        query.append("       vendor_id              ,                   		");
        query.append("       vendor_no              ,                   		");
        query.append("       description            ,                 			");
        query.append("       address+', '+repname addrNrepName,               	");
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
        
	    QuerySqlBuffer query = new QuerySqlBuffer();
        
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
        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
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
     
         QuerySqlBuffer query = new QuerySqlBuffer();
         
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
         
         QuerySqlBuffer query = new QuerySqlBuffer();
         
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

     public List findPartEquipList(String keySearchVal, Map<String, String> columnMap,
 			Map<String, String> conditionParam, String lang, String acLength, User user) {

    	 QuerySqlBuffer query = new QuerySqlBuffer();
         
 		query.append("SELECT																				");
 		query.append("       DISTINCT(serial_no+' ('+a.item_no +' , '+a.description+')') AS Zdisplay		");
 		query.append("       ,a.equip_id equipId															");
 		query.append("       ,a.item_no itemNo																");
 		query.append("       ,a.description																	");
 		query.append("       ,b.part_id partId																");
 		query.append("       ,c.description partDesc														");
 		query.append("       ,c.part_no partNo																");
 		query.append("FROM   TAEQUIPMENT a INNER JOIN TAEQDEVICE b ON a.equip_id = b.equip_id				");
 		query.append("       INNER JOIN TAPARTS c ON b.part_id = c.part_id									");

         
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
     
     public List findStdCheckPointList(String keySearchVal, Map<String, String> columnMap,
             Map<String, String> conditionParam, String lang, String acLength, User user) {
         
         QuerySqlBuffer query = new QuerySqlBuffer();
         
         query.append("SELECT                                                                               ");
         query.append("       DISTINCT(serial_no+' ('+a.item_no +' , '+a.description+')') AS Zdisplay       ");
         query.append("       ,a.equip_id equipId                                                           ");
         query.append("       ,a.item_no itemNo                                                             ");
         query.append("       ,a.description                                                                    ");
         query.append("       ,b.part_id partId                                                             ");
         query.append("       ,c.description partDesc                                                       ");
         query.append("       ,c.part_no partNo                                                             ");
         query.append("FROM   TAEQUIPMENT a INNER JOIN TAEQDEVICE b ON a.equip_id = b.equip_id              ");
         query.append("       INNER JOIN TAPARTS c ON b.part_id = c.part_id                                 ");
         
         
         query.getLikeQuery("serial_no", keySearchVal);
         query.getAndQuery("a.comp_no", conditionParam);
         query.getAndQuery("b.part_id", conditionParam);
         query.getAndQuery("a.eq_status", conditionParam);
         
         query.append("ORDER BY  1                                                                          ");
         
         return getJdbcTemplate().queryForList(query.toString(acLength));
     }
     
     @Override
     public List findStWrkWorkList(String keySearchVal, Map<String, String> columnMap,
             Map<String, String> conditionParam, String lang, String acLength, User user) {
         
         QuerySqlBuffer query = new QuerySqlBuffer();
              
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
         
             QuerySqlBuffer query = new QuerySqlBuffer();
              
             query.append("SELECT        ");
             query.append("       DISTINCT( x.description)                        AS   Zdisplay    ");
             query.append("       ,x.educrslst_id                                 eduCrsLstId      ");
             query.append("       ,x.description                                  description      ");
             query.append("       ,SFACODE_TO_DESC(x.educrslst_kind,'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')  AS  trTypeDesc      ");
             query.append("       ,SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')  AS  eduCrsTypeDesc  ");
             query.append("       ,x.educrslst_type                               eduCrsType       ");
             query.append("       ,x.educrslst_kind                               trType           ");
             query.append("       ,x.edu_inst                                     trainAgency      ");
             query.append("FROM TAEDUCRSLST x                                                      ");
             query.append("WHERE 1=1 ");
             query.getLikeQuery("x.description", keySearchVal);
             query.getAndQuery("x.comp_no", conditionParam);
             
             query.append("ORDER BY  1                                                             ");
         
         return getJdbcTemplate().queryForList(query.toString(acLength));
     }
     
     
     @Override
     public List findEduCertList(String keySearchVal, Map<String, String> columnMap,
             Map<String, String> conditionParam, String lang, String acLength, User user) {
         
             QuerySqlBuffer query = new QuerySqlBuffer();
             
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
     public List findEduDeptList(String keySearchVal, Map<String, String> columnMap,
             Map<String, String> conditionParam, String lang, String acLength, User user) {
         
             QuerySqlBuffer query = new QuerySqlBuffer();
              
             
             query.append("SELECT                                         ");
             query.append("       x.comp_no                   compNo      ");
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
    	 	QuerySqlBuffer query = new QuerySqlBuffer();
     	    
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
         QuerySqlBuffer query = new QuerySqlBuffer();
         
         query.append("SELECT                                           ");
         query.append("       DISTINCT(x.description)     AS Zdisplay   ");
         query.append("       ,x.educrscert_id            eduCrsCertId  ");
         query.append("       ,x.educrslst_id             eduCrsLstId   ");
         query.append("       ,x.description              description   ");
         query.append("FROM TAEDUCRSCERT x                              ");
         query.append("WHERE 1=1 ");
         query.append("ORDER BY  1                                                             ");
         
         return getJdbcTemplate().queryForList(query.toString(acLength));
     }
     
     @Override
     public List findChargList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,String lang, String acLength, User user) {
         QuerySqlBuffer query = new QuerySqlBuffer();
           
           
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
           query.append("        ,x.charg                                    charg       ");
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
         QuerySqlBuffer query = new QuerySqlBuffer();
           
           query.append("SELECT                                                                                         ");
           query.append("     y.emp_name                                                 as Zdisplay                    ");
           query.append("    ,x.comp_no                                                                                 ");
           query.append("    ,x.empwrkspc_id                                                                            ");
           query.append("    ,x.emp_id                                                                                  ");
           query.append("    ,y.emp_name                                                 empwrkspcName                  ");
           query.append("    ,x.wrkspc_type                                                                             ");
           query.append("   ,SFACODE_TO_DESC(x.wrkspc_type,'WRKSPC_TYPE','SYS','','ko')  wrkspcTypeDesc                 ");
           query.append("   ,x.wrkspc_grade                                                                             ");
           query.append("   ,SFACODE_TO_DESC(x.wrkspc_grade,'WRKSPC_GRADE','SYS','','ko')  wrkspcGradeDesc              ");
           query.append("FROM TAEMPWRKSPC x left OUTER JOIN TAEMP y ON x.comp_no=y.comp_no and x.emp_id=y.emp_id        ");
           query.append("WHERE 1=1                                                                                      ");
           
           query.getLikeQuery("y.emp_name", keySearchVal);
           query.getAndQuery("a.comp_no", conditionParam);
           
           //query.getAndQuery("x.wrkspc_type", conditionParam);

           
           query.append("ORDER BY  1                                                             ");
           
           return getJdbcTemplate().queryForList(query.toString(acLength));
     }
     public List findMnginsList(String keySearchVal, Map<String, String> columnMap, Map<String, String> conditionParam,String lang, String acLength, User user) {
         QuerySqlBuffer query = new QuerySqlBuffer();
         
         query.append("SELECT                                            ");
         query.append("        x.description +'/' +                      ");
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
    	 QuerySqlBuffer query = new QuerySqlBuffer();
         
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

    /* (non-Javadoc)
     * @see dream.comm.dao.MaFinderAcDAO#findProfList(java.lang.String, java.util.Map, java.util.Map, java.lang.String, java.lang.String, common.bean.User)
     */
    @Override
    public List findProfList(String keySearchVal, Map<String, String> columnMap,
            Map<String, String> conditionParam, String lang, String string,
            User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    /* (non-Javadoc)
     * @see dream.comm.dao.MaFinderAcDAO#findEhrdEduUserList(java.lang.String, java.util.Map, java.util.Map, java.lang.String, java.lang.String, common.bean.User)
     */
    @Override
    public List findEhrdEduUserList(String keySearchVal,
            Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String string, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    /* (non-Javadoc)
     * @see dream.comm.dao.MaFinderAcDAO#findEduUserPlanList(java.lang.String, java.util.Map, java.util.Map, java.lang.String, java.lang.String, common.bean.User)
     */
    @Override
    public List findEduUserPlanList(String keySearchVal,
            Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String string, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    /* (non-Javadoc)
     * @see dream.comm.dao.MaFinderAcDAO#findEduTrplanJobList(java.lang.String, java.util.Map, java.util.Map, java.lang.String, java.lang.String, common.bean.User)
     */
    @Override
    public List findEduTrplanJobList(String keySearchVal,
            Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String string, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
    @Override
    public List findStWrkPointList(String keySearchVal, Map<String, String> columnMap,
    		Map<String, String> conditionParam, String lang, String string, User user) {
    	// TODO Auto-generated method stub
    	return null;
    }

    /* (non-Javadoc)
     * @see dream.comm.dao.MaFinderAcDAO#findEduCourseSubList(java.lang.String, java.util.Map, java.util.Map, java.lang.String, java.lang.String, common.bean.User)
     */
    @Override
    public List findEduCourseSubList(String keySearchVal,
            Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String string, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

    /* (non-Javadoc)
     * @see dream.comm.dao.MaFinderAcDAO#findEduEqTypeList(java.lang.String, java.util.Map, java.util.Map, java.lang.String, java.lang.String, common.bean.User)
     */
    @Override
    public List findEduEqTypeList(String keySearchVal,
            Map<String, String> columnMap, Map<String, String> conditionParam,
            String lang, String string, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }

	@Override
	public List findRptRinsEditList(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String string, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List findRptRinsEditRptList(String keySearchVal, Map<String, String> columnMap,
			Map<String, String> conditionParam, String lang, String string, User user) {
		// TODO Auto-generated method stub
		return null;
	}
}