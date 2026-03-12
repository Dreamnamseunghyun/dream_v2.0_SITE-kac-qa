package dream.work.pmi.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.work.pmi.list.dao.WorkPmiPointDetailDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiPointDetailDTO;

/**
 * 점검작업 점검 상세 dao
 * @author  kim21017
 * @version $Id: WorkPmiPointDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmiPointDetailDAOTarget"
 * @spring.txbn id="workPmiPointDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiPointDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiPointDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkPmiPointDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param woPointId
     * @param compNo
     * @return
     */
    public WorkPmiPointDetailDTO findDetail(String pminslistId, String pmInsPointId, String pmPointId, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	String compNo = user.getCompNo();
    	String searchId = (pmInsPointId=="")?pmPointId:pmInsPointId;
    	
        query.append("SELECT																									");
        query.append("		y.pm_point_id	 																pmPointId			");
        query.append("		,x.pminspoint_id 																pmInsPointId		");
        query.append("		,y.step_num 																	stepNum				");
        query.append("		,(SELECT description																				");
        query.append("		    FROM TAEQASMB																					");
        query.append("		   WHERE comp_no = y.comp_no																		");
        query.append("			 AND eqasmb_id = y.eqasmb_id) 												eqAsmbDesc			");
        query.append("		,y.check_point 																	CHECKPOINT			");
        query.append("		,y.check_method 																checkMethod			");
        query.append("		,y.fit_basis 																	fitBasis			");
        query.append("		,SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','','"+user.getLangId()+"') 	checkTypeDesc		");
        query.append("		,y.check_min||' / '||y.check_basis_val||' / '||y.check_max||' . ('||y.uom||')' 	checkValUom			");
        query.append("		,y.remark 																		remark				");
        query.append("      ,x.result_value						rsltResultValue					");
        query.append("      ,y.last_result_value 				lastResultValue					");
        query.append("		,x.pm_point_rslt_status 														pmPointRsltStatus	");
        query.append("		,SFACODE_TO_DESC(trim(x.pm_point_rslt_status),'PM_POINT_RSLT_STATUS','SYS','','"+user.getLangId()+"') 	pmPointRsltStatusDesc	");
        query.append("      , CASE WHEN x.pmsched_status = 'C' THEN x.result_value ELSE NVL(x.result_value, y.last_result_value) END     resultValue	");
        query.append("		,x.remark 																		ResultRemark		");
        query.append("  , y.stwrk_point_id          stwrkPointId    ");
        query.append("  , (SELECT a.check_point                     ");
        query.append("     FROM TASTDCHECKPOINT a                   ");
        query.append("     WHERE a.std_check_point_id = y.stwrk_point_id)                                   stwrkPointDesc      ");
        query.append("  ,y.check_type                                                                       checkTypeId         ");
        query.append("   , (SELECT aa.pmsched_status                                                                            ");
        query.append("      FROM   TAPMINSLIST aa                                                                               ");
        query.append("      WHERE  aa.pminslist_id = x.pminslist_id)                                        pmschedStatus       ");
		query.append(" FROM TAPMINSPOINT x RIGHT OUTER JOIN TAPMPOINT y															");
        query.append("	 ON x.comp_no = y.comp_no																				");
        query.append("  AND x.pm_point_id = y.pm_point_id																		");
        query.append("  AND x.pminslist_id = ?																					");
        query.append("WHERE 1=1																									");
        query.append("  AND y.comp_no = ?																						");
        
        if(!"".equals(pmInsPointId))
        {
        	query.append("  AND x.pminspoint_id = ?																					");
        }
        else
        {
        	query.append("  AND y.pm_point_id = ?																					");	
        }
        
        Object[] objects = new Object[] {
        		pminslistId
    			,compNo
//    			,compNo
//    			,pminslistId
    			,searchId
    	};
    
        WorkPmiPointDetailDTO workPmiPointDetailDTO = (WorkPmiPointDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiPointDetailDTO()));
        
        return workPmiPointDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmiPointDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiPointDetailDTO
     * @param workPmiCommonDTO
     * @return
     */
    public int updateDetail(WorkPmiPointDetailDTO workPmiPointDetailDTO, WorkPmiCommonDTO workPmiCommonDTO, boolean inputFlag)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;
    	
    	if(inputFlag){
        	query.append("INSERT INTO TAPMINSPOINT									");
        	query.append("	(comp_no,					pminslist_id,				");
        	query.append("	 pminspoint_id,				pm_point_id,				");
        	query.append("	 pm_point_rslt_status,		result_value,				");
        	query.append("	 remark,					pm_point_rep_status			");
        	query.append("	)	VALUES												");
        	query.append("	(?,							?,							");
        	query.append("	 ?,							?,							");
        	query.append("	 ?,							?,							");
        	query.append("	 ?,							?							");
        	query.append("	)														");
        	
        	objects = new Object[] {
        			workPmiCommonDTO.getCompNo()
        			,workPmiCommonDTO.getPminslistId()
        			,workPmiPointDetailDTO.getPmInsPointId()
        			,workPmiPointDetailDTO.getPmPointId()
        			,workPmiPointDetailDTO.getPmPointRsltStatus()
        			,CommonUtil.getRowMoneyToNum(workPmiPointDetailDTO.getResultValue())
        			,workPmiPointDetailDTO.getResultRemark()
        			,workPmiPointDetailDTO.getPmPointRsltStatus()
        	};
    	}else{
    		query.append("UPDATE TAPMINSPOINT SET			");
        	query.append("	pm_point_rslt_status	= ?		");
        	query.append("	,pm_point_rep_status	= ?		");
        	query.append("	,result_value			= ?		");
        	query.append("	,remark					= ?		");
			query.append("WHERE pminspoint_id		= ?		");
        	query.append("  AND comp_no				= ?		");
        	
        	objects = new Object[] {
        			workPmiPointDetailDTO.getPmPointRsltStatus()
        			,workPmiPointDetailDTO.getPmPointRsltStatus()
        			,CommonUtil.getRowMoneyToNum(workPmiPointDetailDTO.getResultValue())
        			,workPmiPointDetailDTO.getResultRemark()
        			,workPmiPointDetailDTO.getPmInsPointId()
        			,workPmiCommonDTO.getCompNo()
        	};
    	}
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int deleteNgPoint(WorkPmiPointDetailDTO workPmiPointDetailDTO, WorkPmiCommonDTO workPmiCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;
        	query.append("DELETE TAWONGPOINT									");
        	query.append("WHERE comp_no = ?										");
        	query.append("AND	pminspoint_id = ?								");
        	
        	objects = new Object[] {
        			workPmiCommonDTO.getCompNo(),
        			workPmiPointDetailDTO.getPmInsPointId()
        	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    
    public int mergeNgPoint(WorkPmiPointDetailDTO workPmiPointDetailDTO, WorkPmiCommonDTO workPmiCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("MERGE INTO TAWONGPOINT a																						");
    	query.append("USING(	SELECT 	? pmInsPointId,																				");
    	query.append("					? pminslist_id,																				");
    	query.append("					? pm_point_id,																				");
    	query.append("					? pm_point_rslt_status,																		");
    	query.append("					? result_value,																				");
    	query.append("					? remark,																					");
    	query.append("					? compNo																					");
    	query.append("			FROM DUAL) b																						");
    	query.append("ON(	a.comp_no = b.compNo																					");
    	query.append("	AND a.pminslist_id = b.pminslist_id																			");
    	query.append("	AND a.pminspoint_id = b.pmInsPointId	)																	");
    	query.append("WHEN MATCHED THEN																								");
    	query.append("	UPDATE SET 	a.pm_point_rslt_status = b.pm_point_rslt_status,												");
    	query.append("				a.pm_point_rep_status = b.pm_point_rslt_status,													");
    	query.append("				a.result_value = b.result_value,																");
    	query.append("				a.remark = b.remark																				");
    	query.append("WHEN NOT MATCHED THEN																							");
    	query.append("	INSERT (a.comp_no,	a.wongpoint_id,			a.pm_point_id,	a.pmi_type,		a.pminspoint_id,				");
    	query.append("			a.pminslist_id,	a.pm_point_rslt_status, a.pm_point_rep_status,	a.actual_date,	a.result_value,	a.remark					)	");
    	query.append("	VALUES (b.compNo,	sqawongpoint_id.nextval,b.pm_point_id,	?,				b.pmInsPointId,					");
    	query.append("			b.pminslist_id,	b.pm_point_rslt_status,	b.pm_point_rslt_status,	to_char(sysdate,'yyyymmdd'),b.result_value, b.remark		)	");
    	
    	Object[] objects = new Object[] {
    			workPmiPointDetailDTO.getPmInsPointId()
    			,workPmiCommonDTO.getPminslistId()
    			,workPmiPointDetailDTO.getPmPointId()
    			,workPmiPointDetailDTO.getPmPointRsltStatus()
    			,CommonUtil.getRowMoneyToNum(workPmiPointDetailDTO.getResultValue())
    			,workPmiPointDetailDTO.getRemark()
    			,workPmiCommonDTO.getCompNo()
    			,"RINS"
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}