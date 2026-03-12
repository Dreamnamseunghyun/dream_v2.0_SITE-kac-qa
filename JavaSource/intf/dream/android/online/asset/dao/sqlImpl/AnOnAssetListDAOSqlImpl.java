package intf.dream.android.online.asset.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.asset.dao.AnOnAssetListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnAssetListDAOTarget"
 * @spring.txbn id="anOnAssetListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnAssetListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnAssetListDAO
{
	public List findAssetList(Map map) throws Exception
    {
		String compNo = convertString(String.valueOf(map.get("compNo")));
		String equipDesc = String.valueOf(map.get("equipDesc"));
		String equipId = String.valueOf(map.get("equipId"));
		String deptId = convertString(String.valueOf(map.get("deptId")));
		String eqCtgType = String.valueOf(map.get("eqCtgType"));
		String eqLocId = convertString(String.valueOf(map.get("eqLocId")));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT 					");
    	query.append("       comp_no			");
    	query.append("      ,equip_id			");
        query.append("      ,item_no			");
        query.append("      ,description		");
        query.append("      ,eqloc_id			");
        query.append("      ,(SELECT x.full_desc                         ");
        query.append("          FROM TAEQLOC x                           ");
        query.append("         WHERE x.comp_no = a.comp_no               ");
        query.append("           AND x.eqloc_id = a.eqloc_id) EQLOC_DESC ");
        query.append("      ,eqctg_id									 ");
        query.append("      ,(SELECT x.full_desc                         ");
        query.append("          FROM TAEQCTG x                           ");
        query.append("         WHERE x.comp_no = a.comp_no               ");
        query.append("           AND x.eqctg_id = a.eqctg_id) EQCTG_DESC ");
        query.append("      ,eq_status			");
        query.append("      ,dept_id			");
        query.append("      ,main_mng_id		");
        query.append("      ,sub_mng_id			");
        query.append("      ,setup_date			");
        query.append("      ,buy_amt			");
        query.append("      ,plf_type			");
        query.append("      ,maker				");
        query.append("      ,model_no			");
        query.append("      ,capacity			");
        query.append("      ,util_capa			");
        query.append("      ,is_law_eq			");
        query.append("      ,guaranty_date		");
        query.append("      ,ord_no				");
        query.append("      ,remark				");
        query.append("      ,excel_no			");
        query.append("      ,as_vendor			");
        query.append("      ,as_name			");
        query.append("      ,as_phone			");
        query.append("      ,old_eq_no			");
        query.append("      ,serial_no			");
        query.append("      ,eq_grade			");
        query.append("      ,plant				");
        query.append("      ,eqctg_type			");
        query.append("      ,'' eqstrloc_no		");
        query.append("FROM TAEQUIPMENT a		");
        query.append("WHERE 1=1					");
        query.append("AND a.is_last_version='Y'	");
        query.getStringEqualQuery("comp_no", compNo);
        query.getAndQuery("equip_id", equipId);

        query.getEqLocLevelQuery("eqloc_id", eqLocId, "", compNo);
        query.getDeptLevelQuery("dept_id", deptId, "", compNo);
        
        if(!"".equals(equipDesc)&&!"null".equals(equipDesc)){
            query.append("AND (item_no like '%"+equipDesc+"%' OR description like '%"+equipDesc+"%' )					");
        }

        query.append("ORDER BY ord_no, item_no	");
        return getJdbcTemplate().queryForList(query.toString());
    } 
	public List findAssetPartList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String equipId = String.valueOf(map.get("equipId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT															");
        query.append("		a.comp_no comp_no											");
        query.append("		,a.equip_id equip_id										");
        query.append("		,'['+b.PART_NO+'] '+b.DESCRIPTION+'  '+CONVERT(varchar,CASE WHEN a.CONSIST_QTY is null then 0 ELSE a.CONSIST_QTY END) +'ea' description ");
        query.append("FROM TAEQPART a, TAPARTS b										");
        query.append("WHERE a.comp_no = b.comp_no										");
        query.append("  AND a.part_id = b.part_id										");
        query.getAndQuery("a.comp_no",compNo);
        query.getAndQuery("a.equip_id",equipId);
        query.append("ORDER BY a.PART_ID												");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
	public List findAssetSpecList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String equipId = String.valueOf(map.get("equipId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT																");
        query.append("		a.comp_no comp_no												");
        query.append("		,a.equip_id equip_id											");
        query.append("		,a.CATEG+'['+a.PROMPT+'] '+a.RESPONSE+a.UOM description	");
        query.append("FROM TAEQSPEC a														");
        query.append("WHERE 1=1																");
        query.getAndQuery("a.comp_no",compNo);
        query.getAndQuery("a.equip_id",equipId);
        query.append("ORDER BY a.ORD_NO, a.CATEG											");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
	public List findDocumentList(Map map) throws Exception
    {
		String compNo 		= String.valueOf(map.get("compNo"));
    	String lang 		= String.valueOf(map.get("lang"));
    	String objectId 	= String.valueOf(map.get("objectId"));
    	String objectType 	= String.valueOf(map.get("objectType"));
    	String regId 		= String.valueOf(map.get("regId"));
    	String docDataId 	= String.valueOf(map.get("docDataId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT a.docdata_id							AS ID			");
    	query.append("		,a.comp_no								AS COMP_NO		");
    	query.append("		,a.doc_id								AS file_id		");
    	query.append("		,b.object_type							AS OBJECT_TYPE	");
    	query.append("		,'"+objectId+"'							AS OBJECT_ID	");
    	query.append("		,b.dept_id								AS DEPT_ID		");
    	query.append("		,b.reg_id								AS REG_ID		");
    	query.append("		,b.reg_date								AS REG_DATE		");
    	query.append("		,a.nf_file_path							AS FILE_PATH	");
    	query.append("		,a.file_name							AS FILE_NAME	");
    	query.append("		,a.file_ext								AS EXTENSION	");
    	query.append("		,a.file_name							AS REMARK		");
    	query.append("		,'dream/android/'+CAST(a.docdata_id AS VARCHAR(18)) 		AS URL			");
    	query.append("		,b.description 							AS DESCRIPTION	");
    	query.append("		,(SELECT x.emp_name FROM TAEMP x WHERE x.comp_no = b.comp_no AND x.emp_id = b.reg_id) AS REGDESC		");
    	query.append("		,(SELECT x.description FROM TADEPT x WHERE x.comp_no = b.comp_no AND x.dept_id = b.dept_id) AS DEPTDESC	");
    	query.append("		,a.file_size 							AS FILESIZE		");
    	query.append("FROM TADOCDATA a INNER JOIN TADOCUMENT b						");
    	query.append("ON a.comp_no = b.comp_no										");
    	query.append("AND a.doc_id = b.doc_id										");
    	query.append("WHERE 1=1														");
    	query.getStringEqualQuery("object_type", objectType);
    	query.getAndQuery("a.docdata_id", docDataId);
    	query.append("AND a.doc_id IN (												");
    	query.append("			SELECT doc_id										");
    	query.append("			FROM TAOBJDOC										");
    	query.append("			WHERE 1=1											");
    	query.getStringEqualQuery("comp_no", compNo);
    	query.getStringEqualQuery("object_type", objectType);
    	query.getAndQuery("object_id", objectId);
    	query.append("			)													");
    	query.append("ORDER BY file_name											");
    	
    	return getJdbcTemplate().queryForList(query.toString());
    }
	
	public List findWoHistList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String lang = String.valueOf(map.get("lang"));
		String equipId = String.valueOf(map.get("equipId"));
		//Detail 조회 시
		String wkorId = String.valueOf(map.get("wkorId"));
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        

        query.append("WITH eqipInfo AS (				");
        query.append("    SELECT a.equip_id,			");
        query.append("           a.wkor_id,				");
        query.append("           b.item_no,				");
        query.append("           a.comp_no,				");
        query.append("           b.sub_mng_id,			");
        query.append("           b.eqctg_id,			");
        query.append("           b.eqloc_id,			");
        query.append("           (SELECT x.full_desc FROM TAEQLOC x WHERE x.comp_no = b.comp_no AND x.eqloc_id = b.eqloc_id) eqloc_desc,	");
        query.append("           b.old_eq_no,			");
        query.append("           b.description ,		");
        query.append("           b.eqctg_type			");
        query.append("FROM  TAWOEQUIP a, TAEQUIPMENT b	");
        query.append("     WHERE a.comp_no = b.comp_no	");
        query.append("     AND a.equip_id = b.equip_id	");
    	query.getAndQuery("b.equip_id", equipId);
        query.append("		)							");
        query.append("SELECT a.comp_no																					AS COMPNO		");
    	query.append("		,a.wkor_id																					AS WKORID		");
    	query.append("		,a.description																				AS WODESC		");
    	query.append("		,a.wo_no																					AS WONO			");
    	query.append("		,a.wo_type																					AS WOTYPE		");
        query.append("		,dbo.SFACODE_TO_DESC(a.wo_type,'WO_TYPE','SYS','','"+lang+"')									AS WOTYPEDESC	");
    	query.append("		,a.pm_type																					AS PMTYPE		");
        query.append("		,dbo.SFACODE_TO_DESC(a.pm_type,'PM_TYPE','SYS','','"+lang+"')									AS PMTYPEDESC	");
    	query.append("		,a.wkor_date																				AS WKORDATE		");
    	query.append("		,a.wo_status																				AS WO_STATUS	");
        query.append("		,dbo.SFACODE_TO_DESC(a.wo_status,'WO_STATUS','SYS','','"+lang+"')								AS WOSTATUSDESC	");
    	query.append("		,(SELECT top 1 x.equip_id FROM eqipInfo x WHERE x.wkor_id = a.wkor_id) 						AS EQUIPID		");
    	query.append("		,(SELECT top 1 x.item_no FROM eqipInfo x WHERE x.wkor_id = a.wkor_id) 						AS EQUIPNO		");
    	query.append("		,(SELECT top 1 x.description FROM eqipInfo x WHERE x.wkor_id = a.wkor_id) 					AS EQUIPDESC	");
    	query.append("		,a.start_date 																				AS STARTDATE	");
        query.append("		,a.start_time 																				AS STARTTIME	");
        query.append("		,a.end_date 																				AS ENDDATE		");
        query.append(" 		,a.end_time 																				AS ENDTIME		");
        query.append(" 		,a.dept_id 																					AS DEPTID		");
        query.append(" 		,(SELECT x.description FROM TADEPT x WHERE x.comp_no = a.comp_no AND x.dept_id = a.dept_id) AS DEPTDESC		");
        query.append(" 		,a.emp_id 																					AS EMPID		");
        query.append(" 		,(SELECT x.emp_name FROM TAEMP x WHERE x.comp_no = a.comp_no AND x.emp_id = a.emp_id) 		AS EMPDESC		");
        query.append(" 		,a.perform 																					AS PERFORM		");
    	query.append("		,(SELECT count(1) FROM TAWOCRAFT x WHERE x.comp_no = a.comp_no AND x.wkor_id = a.wkor_id) 	AS WOCRAFTCNT	");
    	query.append("		,(SELECT count(1) FROM TAWOPARTS x WHERE x.comp_no = a.comp_no AND x.wkor_id = a.wkor_id) 	AS WOPARTSCNT	");
    	query.append("		,(SELECT count(*) FROM tadocdata WHERE doc_id IN (SELECT x.doc_id FROM TAOBJDOC x WHERE x.comp_no = a.comp_no 	");
    	query.append("											AND x.object_id = a.wkor_id AND object_type='WORESULT'))	AS WOPHOTOCNT	");
    	query.append("		,(SELECT top 1 x.eqloc_id FROM eqipInfo x WHERE x.wkor_id = a.wkor_id ) 				AS EQLOCID		");
    	query.append("		,(SELECT top 1 x.eqloc_desc FROM eqipInfo x WHERE x.wkor_id = a.wkor_id ) 			AS EQLOCDESC	");
    	query.append("FROM TAWORKORDER a																								");
    	query.append("WHERE 1=1																											");
    	query.getStringEqualQuery("a.comp_no", compNo);
    	query.getStringEqualQuery("a.wo_status", "C");
    	query.getAndQuery("a.wkor_id", wkorId);
    	query.append("AND a.wkor_id IN (SELECT wkor_id FROM eqipInfo)									");
    	query.append("ORDER BY a.wkor_date desc															");
    	
    	
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
}