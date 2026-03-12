package dream.work.pm.list.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.MaPmInsListDetailDAO;
import dream.work.pm.list.dto.MaPmInsListDetailDTO;

/**
 * 상세 dao
 * 
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @spring.bean id="maPmInsListDetailDAOTarget"
 * @spring.txbn id="maPmInsListDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmInsListDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPmInsListDetailDAO
{
	@Override
	public MaPmInsListDetailDTO findSchedDetail(String pminsschedId, User user) {

        QueryBuffer query = new QueryBuffer();
        
		query.append(" SELECT   								");
		query.append("      b.pm_id 			AS pmId			");
		query.append("     ,'EINS'   			AS pmType		");
		query.append("     ,A.pminssched_id 	AS pminsschedId ");
		query.append("     ,A.sched_date    	AS schedDate	");
		query.append("     ,A.pmequip_id    	AS pmequipId	");
		query.append("     ,A.equip_id  		AS equipId		");
		query.append("     ,b.work_number   	AS workNumber	");
		query.append("     ,A.work_number 		AS schedWorkNumber   ");
		query.append(" FROM TAPMINSSCHED A, TAPMLST b   		");
		query.append(" WHERE 1=1    							");
		query.append("     AND A.comp_no = b.comp_no    		");
		query.append("     AND A.pm_id = b.pm_id    			");
		query.append("     AND b.is_active = ?    				");
		query.append("     AND b.is_last_version = ?  			");
		query.append("     AND A.pmsched_status = ?				");
		query.append("     AND A.comp_no = ?    				");
		query.append("     AND A.pminssched_id = ?   			");

        Object[] objects = new Object[] {
        		"Y"
        		, "Y"
        		, "P"
        		, user.getCompNo()
        		, pminsschedId
        };
		
        MaPmInsListDetailDTO maPmInsDetailDTO = (MaPmInsListDetailDTO) getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new MaPmInsListDetailDTO()));
        
		return maPmInsDetailDTO;
	}

	@Override
	public int insertPminslist(MaPmInsListDetailDTO maPmInsDetailDTO, User user) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAPMINSLIST(  							");
		query.append("     comp_no    		,pminslist_id   ,pminssched_id  ");
		query.append("    ,pm_id    		,equip_id    	,pmsched_status ");
		query.append("    ,description  	,wo_type    	,pm_type  		");
		query.append("    ,wkor_date    	,start_date    	,end_date    	");
		query.append("    ,dept_id    		,wkctr_id    	,emp_id  		");
		query.append("    ,is_limitpass    	,remark  						");
		query.append(") 													");
		query.append("SELECT    											");
		query.append("     ?          	AS comp_no    						");
		query.append("    ,?      		AS pminslist_id   					");
		query.append("    ,?      		AS pminssched_id  					");
		query.append("    ,A.pm_id     	AS pm_id   							");
		query.append("    ,?           	AS equip_id  						");
		query.append("    ,?            AS pmsched_status  					");
		query.append("    ,DECODE(?,1, A.description,'['||?||']'||A.description)   AS description   ");
		query.append("    ,A.wo_type    AS wo_type    						");
		query.append("    ,?      		AS pm_type    						");
		query.append("    ,?  			AS wkor_date  						");
		query.append("    ,?   			AS start_date    					");
		query.append("    ,?    		AS end_date 						");
		query.append("    ,A.dept_id    AS dept_id 							");
		query.append("    ,A.wkctr_id   AS wkctr_id 						");
		query.append("    ,A.emp_id     AS emp_id    						");
		query.append("    ,?          	AS isLimitPass   					");
		query.append("    ,A.remark     AS remark   						");
		query.append("FROM TAPMLST A    									");
		query.append("WHERE 1=1 											");
		query.append("    AND A.comp_no = ? 								");
		query.append("    AND A.pm_id = ?   								");

        Object[] objects = new Object[] {
        		user.getCompNo()
        		, maPmInsDetailDTO.getPminslistId()
        		, maPmInsDetailDTO.getPminsschedId()
        		, maPmInsDetailDTO.getEquipId()
        		, "S"
        		, maPmInsDetailDTO.getWorkNumber()
        		, maPmInsDetailDTO.getSchedWorkNumber()
        		, maPmInsDetailDTO.getPmType()
        		, maPmInsDetailDTO.getSchedDate()
        		, maPmInsDetailDTO.getSchedDate()
        		, maPmInsDetailDTO.getSchedDate()
        		, "N"
        		, user.getCompNo()
        		, maPmInsDetailDTO.getPmId()
        };
        
    	return getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public int insertPminspoint(MaPmInsListDetailDTO maPmInsDetailDTO, User user) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TAPMINSPOINT( 										");
		query.append("    comp_no    				,pminspoint_id    	,pminslist_id   ");
		query.append("    ,pminssched_id			,pm_id    			,pmequip_id   	");
		query.append("    ,equip_id    				,pmsched_status    	,pm_point_id  	");
		query.append("    ,pm_point_rslt_status		,pm_point_no    	,remark  		");
		query.append(") 																");
		query.append("SELECT    														");
		query.append("    ? 							AS comp_no  					");
		query.append("    ,sqapminspoint_id.NEXTVAL 	AS pminspoint_id    			");
		query.append("    ,?                 			AS pminslist_id   				");
		query.append("    ,?                			AS pminssched_id 				");
		query.append("    ,? 															");
		query.append("    ,?    														");
		query.append("    ,?  															");
		query.append("    ,?                            AS pmsched_status    			");
		query.append("    ,A.pm_point_id                AS pm_point_id  				");
		query.append("    ,(SELECT cdsysd_no FROM   									");
		query.append("            (SELECT * FROM TACDSYSD   							");
		query.append("            WHERE list_type='PM_POINT_RSLT_STATUS'    			");
		query.append("                       AND is_use = 'Y'   						");
		query.append("            ORDER BY ord_no)  									");
		query.append("            WHERE ROWNUM=1)       AS pm_point_rslt_status 		");
		query.append("    ,A.pm_point_no    											");
		query.append("    ,A.remark 													");
		query.append("FROM TAPMPOINT A  												");
		query.append("WHERE 1=1 														");
		query.append("    AND A.comp_no = ? 											");
		query.append("    AND A.pm_id =  ?   											");
		query.append("    AND A.is_active = ? 											");

        Object[] objects = new Object[] {
        		user.getCompNo()
        		, maPmInsDetailDTO.getPminslistId()
        		, maPmInsDetailDTO.getPminsschedId()
        		, maPmInsDetailDTO.getPmId()
        		, maPmInsDetailDTO.getPmequipId()
        		, maPmInsDetailDTO.getEquipId()
        		, "S"
        		, user.getCompNo()
        		, maPmInsDetailDTO.getPmId()
        		, "Y"
        };
        
    	return getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public int updatePminssched(MaPmInsListDetailDTO maPmInsDetailDTO, User user) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("UPDATE TAPMINSSCHED set   ");
		query.append("     pminslist_id = ? ");
		query.append("    ,pmsched_status =  ?  ");
		query.append("WHERE comp_no = ? ");
		query.append("  AND pminssched_id = ?   ");
		
		Object[] objects = new Object[] {
				maPmInsDetailDTO.getPminslistId()
				, "S"
				, user.getCompNo()
				, maPmInsDetailDTO.getPminsschedId()
		};
		
		return getJdbcTemplate().update(query.toString(), objects);
	}
	
}