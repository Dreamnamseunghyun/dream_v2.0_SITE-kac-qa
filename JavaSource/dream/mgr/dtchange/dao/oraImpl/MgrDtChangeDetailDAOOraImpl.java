package dream.mgr.dtchange.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.mgr.dtchange.dao.MgrDtChangeDetailDAO;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeDetailDTO;

/**
 * 상세 dao
 * 
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @spring.bean id="mgrDtChangeDetailDAOTarget"
 * @spring.txbn id="mgrDtChangeDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrDtChangeDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MgrDtChangeDetailDAO
{
    public MgrDtChangeDetailDTO findDetail(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user) throws Exception
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT 														");
    	query.append("     	 x.datachangelog_id       			DATACHANGELOGID		");
//    	query.append("    	 ,y.datachangelogdtl_id     		DATACHANGELOGDTLID	");
    	query.append("   	 ,(SELECT full_desc 									");
        query.append("           FROM TAEQLOC 										");
        query.append("          WHERE comp_no = x.comp_no 							");
        query.append("            AND eqloc_id = eq.eqloc_id) 	AS EQLOCDESC 		");
        query.append("     	 ,eq.description  					AS EQDESC 			");
        query.append("     	 ,SFACODE_TO_DESC(x.proc_sub_type, 'PROC_SUB_TYPE', 'SYS', '',  '"+user.getLangId()+"')	AS PROCSUBTYPEDESC ");
    	query.append("    	 ,(SELECT a.emp_name FROM TAEMP a WHERE a.comp_no = x.comp_no AND a.emp_no = x.emp_no) AS UPDBYDESC        ");
    	query.append("    	 ,x.emp_no   						UPDBY				");
    	query.append("    	 ,x.proc_sub_type   				PROCSUBTYPEID		");
    	query.append("    	 ,eq.equip_id	   					EQUIPID				");
    	query.append("    	 ,eq.eqloc_id   					EQLOCID				");
    	query.append("    	 ,ins.pmDesc       					PMDESC          	");
    	query.append("    	 ,TO_CHAR(TO_DATE(x.update_time,'YYYYMMDDHH24MISS'),'YYYY-MM-DD HH24:MI:SS')   	UPDTIME     	");
//        query.append("     	,(SELECT A.key_name 									");
//        query.append("     		FROM TALANG A      									");
//        query.append("     	   WHERE A.lang = '"+user.getLangId()+"'    			");
//        query.append("     	   	 AND A.key_no = y.key_no       						");
//        query.append("     	   	 AND A.key_type = y.key_type)   AS CHANGEPOINTDESC  ");
    	query.append("    	 ,x.object_id         		objectId            		");
    	query.append("    	 ,x.change_reason         	changeReason           		");
    	query.append("FROM TADATACHANGELOG x  										");
//    	query.append("    INNER JOIN TADATACHANGELOGDTL y 							");
//    	query.append("    		ON x.datachangelog_id = y.datachangelog_id 			");
        query.append("    INNER JOIN ( 												");
        query.append("    SELECT 													");
        query.append("            A.pminslist_id 				AS pmInsId 			");
        query.append("            ,b.pm_id        				AS pmId 			");
        query.append("            ,A.equip_id 					AS equipId 			");
        query.append("            ,nvl(b.work_kind, 'RINS')   	AS workKind 		");
        query.append("            ,A.comp_no        			AS compNo 			");
        query.append("            ,b.description      			AS pmDesc  			");
        query.append("            ,NVL(A.is_datachanged, 'N') 	AS isDatachanged 	");
        query.append("     FROM TAPMINSLIST A 										");
        query.append("            INNER JOIN TAPMLST b 								");
        query.append("            		ON A.comp_no = b.comp_no  					");
        query.append("            		AND A.pm_id = b.pm_id  						");
        query.append("    UNION ALL 												");
        query.append("    SELECT 													");
        query.append("            A.pminsdlist_id 				AS pmInsId 			");
        query.append("            ,b.pm_id        				AS pmId 			");
        query.append("            ,A.equip_id 					AS equipId 			");
        query.append("            ,'DINS'   					AS workKind 		");
        query.append("            ,A.comp_no        			AS compNo 			");
        query.append("            ,b.description      			AS pmDesc 			");
        query.append("            ,NVL(A.is_datachanged, 'N') 	AS isDatachanged	");
        query.append("     FROM TAPMINSDLIST A 										");
        query.append("            INNER JOIN TAPMLST b 								");
        query.append("            		ON A.comp_no = b.comp_no					");
        query.append("            		AND A.pm_id = b.pm_id  						");
        query.append("     ) ins 													");
        query.append("          ON  x.object_id = ins.pmInsId 						");
        query.append("          AND X.PROC_SUB_TYPE = ins.workKind 					");
        query.append("     INNER JOIN TAEQUIPMENT eq 								");
        query.append("     		ON ins.compNo = eq.comp_no							");
        query.append("     		AND ins.equipId = eq.equip_id 						");
        query.append("WHERE 1=1                       								");
    	query.append("  AND x.comp_no 		 		= ?								");
    	query.append("  AND x.datachangelog_id 		= ?								");

    	Object[] objects = new Object[] {
    			user.getCompNo()
    			, mgrDtChangeCommonDTO.getDatachangelogId()
    	};
    	
    	MgrDtChangeDetailDTO mgrDtChangeDetailDTO = 
        		(MgrDtChangeDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MgrDtChangeDetailDTO()));
        
        return mgrDtChangeDetailDTO;
    }
}