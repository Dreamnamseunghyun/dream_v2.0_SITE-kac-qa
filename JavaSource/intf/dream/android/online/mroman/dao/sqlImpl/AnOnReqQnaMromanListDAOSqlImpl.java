package intf.dream.android.online.mroman.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.dream.android.online.mroman.dao.AnOnReqQnaMromanListDAO;
/**
 * dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnReqQnaMromanListDAOTarget"
 * @spring.txbn id="anOnReqQnaMromanListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnReqQnaMromanListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AnOnReqQnaMromanListDAO
{
	public List findReqQnaMromanList(Map map) throws Exception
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
	
}