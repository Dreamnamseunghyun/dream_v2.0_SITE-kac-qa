package intf.dream.android.online.mroman.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import intf.dream.android.online.mroman.dao.AnOnReqQnaMromanListDAO;
/**
 *  dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="anOnReqQnaMromanListDAOTarget"
 * @spring.txbn id="anOnReqQnaMromanListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AnOnReqQnaMromanListDAOOraImpl extends BaseJdbcDaoSupportOra implements AnOnReqQnaMromanListDAO
{
	public List findReqQnaMromanList(Map map) throws Exception
    {
		String compNo = String.valueOf(map.get("compNo"));
		String startDate = String.valueOf(map.get("sdate"));
		String endDate = String.valueOf(map.get("edate"));
		String deptId = String.valueOf(map.get("deptId"));
		String title = String.valueOf(map.get("description"));
		String regNo = String.valueOf(map.get("reg_no"));
    	
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                   			");
        query.append("       x.question_id                             AS question_id,  ");
        query.append("       x.question_no                             AS question_no,  ");
        query.append("       x.title                                   AS title,        ");
        query.append("       x.description                             AS description,  ");
        query.append("       x.dept_id                                 AS dept_id,      ");
        query.append("       (SELECT description                             			");
        query.append("          FROM TADEPT A                                			");
        query.append("         WHERE A.comp_no = x.comp_no                    			");
        query.append("           AND A.dept_id = x.dept_id)            AS dept_desc		");
        query.append("FROM   TAQUESTION x                                    			");
        query.append("WHERE  1 = 1 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.question_type", "MROMAN");
        query.getAndDateQuery("x.reg_date", startDate, endDate);
        query.getDeptLevelQuery("x.dept_id", deptId, "", compNo);
        query.getLikeQuery("x.title", title);
        query.getLikeQuery("x.question_no", regNo);
        query.append("ORDER BY x.question_id DESC	");
        return getJdbcTemplate().queryForList(query.toString());
    } 
	
	public List findDocumentList(Map map) throws Exception
    {
		String compNo 		= String.valueOf(map.get("compNo"));
    	String lang 		= String.valueOf(map.get("lang"));
    	String objectId 	= String.valueOf(map.get("question_id"));
    	String docDataId 	= String.valueOf(map.get("docdata_id"));
    	
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT             		");
        query.append("       z.object_id 		AS object_id		");
        query.append("       ,y.docdata_id	 	AS docdata_id		");
        query.append("       ,x.description 	AS description		");
        query.append("       ,y.file_name 		AS file_name		");
        query.append("       ,y.nf_file_path 	AS file_path		");
        query.append("       ,'download.do?physicalFileName="+ docDataId +"&fileType=DOCUMENT&isDownloadPage=true' 	AS url		");
        query.append("FROM   TADOCUMENT x							");
        query.append("INNER JOIN TADOCDATA y						");
        query.append("ON x.comp_no = y.comp_no						");
        query.append("AND x.doc_id = y.doc_id						");
        query.append("INNER JOIN TAOBJDOC z							");
        query.append("ON z.comp_no = X.COMP_NO						");
        query.append("AND x.doc_id = z.doc_id						");
        query.append("AND z.object_type = 'MROMAN'					");
        query.getAndQuery("z.object_id", objectId);
        query.getAndQuery("y.docdata_id", docDataId);
        
    	return getJdbcTemplate().queryForList(query.toString());
    }
    
}