package enhance.kac.rpt.rins.edit.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.DateUtil;
import common.util.QueryBuffer;
import enhance.kac.rpt.rins.edit.dao.LovKacRptRinsEditListDAO;
import enhance.kac.rpt.rins.edit.dto.LovKacRptRinsEditListDTO;

/**
 * 점검결과추가 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovKacRptRinsEditListDAOTarget"
 * @spring.txbn id="lovKacRptRinsEditListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovKacRptRinsEditListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovKacRptRinsEditListDAO
{
	@Override
	public List findRptRinsEditAcList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user, Map<String, String> conditionMap) 
	{
		QueryBuffer query = new QueryBuffer();
       		
		query.append("SELECT 		");
		query.append("			''                                                                AS seqNo			");
		query.append("			,''                                                               AS isDelCheck		");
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
		query.append("			,a.emp_id 															AS empId		");
		query.append("			,A.pminslist_id														AS pminslistId	");
		query.append("			,CASE WHEN d.work_kind ='FUNCINS'													");
		query.append("			      THEN 'FUNCINS'																");
		query.append("			      WHEN d.work_kind IS NULL														");
		query.append("			      THEN 'RINS'																	");
		query.append("			 END                                                              AS pmTypeId		");
		query.append("			,d.pm_id															AS pmId");
		query.append("FROM		tapminslist A 									");
		query.append("INNER JOIN TAPMLST d ON A.comp_no = d.comp_no        		");
		query.append("AND		A.pm_id = d.pm_id								");
		query.append("AND		A.pmsched_status ='C'        					");
		query.append("INNER JOIN tapmequip E  								");
		query.append("ON		d.comp_no = E.comp_no    						");
		query.append("AND		d.pm_id = E.pm_id								");
        query.append("WHERE 1=1                                                                 ");

        query.append(this.getWhere(lovKacRptRinsEditListDTO,user));
		
        conditionMap.clear();
        
        return getJdbcTemplate().queryForList(query.toString(lovKacRptRinsEditListDTO.getIsLoadMaxCount(), lovKacRptRinsEditListDTO.getFirstRow()));

	}
	
	private String getWhere(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user)
    {
		QueryBuffer query = new QueryBuffer();
		
		query.getAndQuery("a.comp_no", user.getCompNo());

		query.append("AND EXISTS     (SELECT 1 FROM tawrkdayrptpm b    		");
		query.append("                INNER JOIN tawrkdayrpt c 				");
		query.append("                ON b.comp_no = c.comp_no        		");
		query.append("                AND b.wrkdayrpt_id = c.wrkdayrpt_id	");
		query.append("                AND c.wrkdayrpt_status = 'C'			");
		query.append("                WHERE b.pmins_id  = A.pminslist_id)	");

		//점검구분
		if("FUNCINS".equals(lovKacRptRinsEditListDTO.getFilterPmTypeId())) 
		{
			//성능확인점검
			query.getAndQuery("d.work_kind", "FUNCINS");
		}
		else if("RINS".equals(lovKacRptRinsEditListDTO.getFilterPmTypeId()))
		{
			//정기점검
			query.append("AND d.work_kind IS NULL");
		}
		
        //점검일자
        query.getAndDateQuery("a.wkor_date", lovKacRptRinsEditListDTO.getFilterFromInspectDate(), lovKacRptRinsEditListDTO.getFilterToInspectDate());
        
        //점검번호
        query.getLikeQuery("a.pminslist_id",lovKacRptRinsEditListDTO.getFilterPminsListId());

        //점검명
        query.getLikeQuery("a.description",lovKacRptRinsEditListDTO.getFilterPmDesc());
        
        //시설명
        if(!"".equals(lovKacRptRinsEditListDTO.getFilterEquipDesc()) && !"".equals(lovKacRptRinsEditListDTO.getFilterEquipId()))
        {
            query.getAndQuery("e.equip_id", lovKacRptRinsEditListDTO.getFilterEquipId());
        }
        else if(!"".equals(lovKacRptRinsEditListDTO.getFilterEquipDesc()))
        {
            query.append("AND e.equip_id IN (SELECT aa.equip_id       ");
            query.append("                      FROM TAEQUIPMENT aa   ");
            query.append("                      WHERE 1=1            ");
            query.getLikeQuery("aa.description", lovKacRptRinsEditListDTO.getFilterEquipDesc());
            query.append("                   )                       ");
        }
        //담당자
        query.getCodeLikeQuery("a.emp_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = a.emp_id AND aa.comp_no='"+user.getCompNo()+"')", 
        		lovKacRptRinsEditListDTO.getFilterManagerId(), lovKacRptRinsEditListDTO.getFilterManager());
    	
        return query.toString();
    }

	@Override
	public String findTotalCount(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT COUNT(*)  																		");
		query.append("		FROM tapminslist A INNER JOIN tawrkdayrptpm b");
		query.append("		ON	 A.comp_no = b.comp_no 		");
		query.append("		AND A.pminslist_id = b.pmins_id		");
		query.append("		AND A.pmsched_status='C'		");
		query.append("		INNER JOIN tawrkdayrpt c ON b.comp_no = c.comp_no		");
		query.append("		AND b.wrkdayrpt_id = c.wrkdayrpt_id		");
		query.append("		AND c.wrkdayrpt_status = 'C'		");
		query.append("		INNER JOIN tapmlst d ON A.comp_no =d.comp_no		");
		query.append("		AND A.pm_id = d.pm_id		");
		query.append("		INNER JOIN tapmequip E	ON d.comp_no = E.comp_no	");
		query.append("		AND d.pm_id = E.pm_id		");
        query.append("		WHERE 1=1                                                                 ");
        query.append(this.getWhere(lovKacRptRinsEditListDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}

	@Override
	public void insertPminsList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user) {
		
		QueryBuffer query = new QueryBuffer();
	
		query.append("INSERT INTO TZPMINSLIST( 		");
		query.append("comp_no		,zpminslist_id		,pminslist_id		");
		query.append(",pm_kind		,insupd_status		,equip_id 		");
		query.append(",pm_id		,emp_id				,dept_id		");
		query.append(",description		,wkor_date		,start_date		");
		query.append(",start_time		,end_date		,end_time		");
		query.append(",upd_by		,upd_dept_id		,upd_date		");
		query.append(",work_time)		");
		query.append("VALUES(?		,?		,?		");	
		query.append("		,?		,?		,?		");
		query.append("		,?		,?		,?		");
		query.append("		,?		,?		,?		");
		query.append("		,?		,?		,?		");
		query.append("		,?		,?		,?		");
		query.append("		,?)		");
		
		Object[] objects = new Object[] {
   			user.getCompNo()
			,lovKacRptRinsEditListDTO.getZpminslistId()
			,lovKacRptRinsEditListDTO.getPmInsListId()
   			,lovKacRptRinsEditListDTO.getPmKind()
   			,"W"
   			,lovKacRptRinsEditListDTO.getEquipId()
   			,lovKacRptRinsEditListDTO.getPmId()
   			,lovKacRptRinsEditListDTO.getEmpId()
   			,lovKacRptRinsEditListDTO.getDeptId()
   			,lovKacRptRinsEditListDTO.getDescription()
   			,lovKacRptRinsEditListDTO.getWkorDate()
   			,lovKacRptRinsEditListDTO.getStartDate()
   			,lovKacRptRinsEditListDTO.getStartTime()
   			,lovKacRptRinsEditListDTO.getEndDate()
   			,lovKacRptRinsEditListDTO.getEndTime()
   			,user.getEmpId()
   			,user.getDeptId()
   			,DateUtil.getDateTime("yyyyMMdd")
   			,lovKacRptRinsEditListDTO.getWorkTime()
		};
    	getJdbcTemplate().update(query.toString(), objects);

	}

	@Override
	public void insertPminsPointList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user) 
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("INSERT INTO TZPMINSPOINT(");
		query.append("COMP_NO	,ZPMINSPOINT_ID	,ZPMINSLIST_ID 		");
		query.append(",PM_ID	,PM_POINT_ID	,PM_POINT_RSLT_STATUS)		");
		query.append("VALUES(						");
		query.append("		?		,?		,?		");
		query.append("		,?		,?		,?)		");

		Object[] objects = new Object[] {
   			user.getCompNo()
			,lovKacRptRinsEditListDTO.getZpminsPointId()
			,lovKacRptRinsEditListDTO.getZpminslistId()
   			,lovKacRptRinsEditListDTO.getPmId()
   			,lovKacRptRinsEditListDTO.getPmPointId()
   			,lovKacRptRinsEditListDTO.getPmPointRsltStatus()
		};
    	getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public List findPmPointId(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user) 
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT 		");
		query.append("		A.check_point 			AS CHECKPOINT				");
		query.append("		,A.check_type 			as checkType				");
		query.append("		,b.pm_point_rslt_status as pmPointRsltStatus		");
		query.append("		,A.check_min 			as checkMin					");
		query.append("		,A.check_max 			as checkMax					");
		query.append("		,A.check_basis_val 		as checkBasisVal			");
		query.append("		,A.uom 					as uom						");
		query.append("		,b.pminspoint_id 		as pminspointId				");
		query.append("		,A.pm_point_id			as pmPointId				");
		query.append("		,A.pm_id				as pmId						");
		query.append("FROM 	tapmpoint A 										");
		query.append("INNER JOIN tapminspoint b									");
		query.append("ON 	A.comp_no = b.comp_no								");
		query.append("AND	A.pm_point_id = b.pm_point_id						");
		query.append("WHERE A.comp_no = ?											");
		query.append("AND 	A.pm_id =  ?									");
		query.append("AND 	b.pminslist_id =  ?									");

		Object[] objects = new Object[] {
	   			user.getCompNo()
	   			,lovKacRptRinsEditListDTO.getPmId()
				,lovKacRptRinsEditListDTO.getPmInsListId()
			};

        return getJdbcTemplate().queryForList(query.toString(),objects);
	}

	@Override
	public List findPminsList(LovKacRptRinsEditListDTO lovKacRptRinsEditListDTO, User user)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT 								");
		query.append("		A.pminslist_id	as pmInsListId	");
		query.append("		,A.emp_id		as empId		");
		query.append("		,A.dept_id		as deptId		");
		query.append("		,A.description	as description	");
		query.append("		,c.equip_id		as equipId		");
		query.append("		,CASE WHEN b.work_kind ='FUNCINS' ");
		query.append("		      THEN 'FUNCINS'			");
		query.append("		      WHEN b.work_kind IS NULL	");
		query.append("		      THEN 'RINS'				");
		query.append("		 END            AS pmKind		");
		query.append(",A.work_time			as workTime		");
		query.append(",A.wkor_date			as wkorDate	");
		query.append(",A.start_date			as startDate	");
		query.append(",A.start_time			as startTime	");
		query.append(",A.end_date			as endDate		");
		query.append(",A.end_time			as endTime		");
		query.append(",A.description		as description	");
		query.append(",A.pm_id				as pmId			");
		query.append("FROM   tapminslist A 					");
		query.append("INNER JOIN tapmlst b 					");
		query.append("ON     A.comp_no = b.comp_no			");
		query.append("AND    A.pm_id = b.pm_id				");
		query.append("INNER JOIN tapmequip c				");
		query.append("ON     A.comp_no = c.comp_no			");
		query.append("AND    A.pm_id = c.pm_id				");
		query.append("WHERE  A.comp_no = ? 					");
		query.append("AND    A.pminslist_id = ?				");
		query.append("AND    A.pm_id =  ?					");

		Object[] objects = new Object[] {
	   			user.getCompNo()
				,lovKacRptRinsEditListDTO.getPmInsListId()
				,lovKacRptRinsEditListDTO.getPmId()
			};

        return getJdbcTemplate().queryForList(query.toString(),objects);
	}

}
