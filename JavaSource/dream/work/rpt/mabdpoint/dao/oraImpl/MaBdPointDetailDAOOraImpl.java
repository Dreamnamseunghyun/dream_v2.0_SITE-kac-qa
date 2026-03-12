package dream.work.rpt.mabdpoint.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.rpt.mabdpoint.dao.MaBdPointDetailDAO;
import dream.work.rpt.mabdpoint.dto.MaBdPointCommonDTO;
import dream.work.rpt.mabdpoint.dto.MaBdPointDetailDTO;

/**
 * 이상점검조치 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @spring.bean id="maBdPointDetailDAOTarget"
 * @spring.txbn id="maBdPointDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBdPointDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaBdPointDetailDAO
{
	/**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maBdPointCommonDTO
     * @param loginUser
     * @return
     */
    public MaBdPointDetailDTO findInsDetail(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT	x.wongpoint_id 													AS woNgPointId		");
        query.append("		   ,x.pm_rep_method_type 											AS pmRepMethodType	");
        query.append("		   ,x.actual_date 													AS inspectDate		");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TADEPT																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND dept_id = y.dept_id) 									AS deptDesc			");
        query.append("		,(SELECT TO_CHAR(WM_CONCAT(c.full_desc))												");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b, TAEQLOC c											");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND b.comp_no = c.comp_no														");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND b.eqloc_id = c.eqloc_id														");
        query.append("				AND a.wkor_id = y.wkor_id														");
        query.append("				AND a.comp_no = y.comp_no														");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 								AS eqLocDesc		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND emp_id = y.emp_id) 										AS woCraft			");
        query.append("		,(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)												");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.wkor_id = y.wkor_id														");
        query.append("				AND a.comp_no = y.comp_no														");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 								AS equipDesc		");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TAEQASMB																	");
        query.append("		   		WHERE comp_no = z.comp_no														");
        query.append("		   		AND eqasmb_id = z.eqasmb_id)								AS asmbDesc			");
        query.append("		   ,z.check_point 													AS checkPoint		");
        query.append("		   ,z.check_method 													AS checkMethod		");
        query.append("		   ,z.fit_basis 													AS fitBasis			");
        query.append("		   ,SFACODE_TO_DESC(z.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+loginUser.getLangId()+"') 							");
        query.append("		   																	AS checkType		");
        query.append("		  ,z.check_min||' /'||z.check_basis_val||' /'||z.check_max||'.('||z.uom||')' AS checkUom");
        query.append("		   ,x.result_value 													AS resultValue		");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+loginUser.getLangId()+"') 		");
        query.append("		   																AS pmPointRsltStatusDesc");
        query.append("		   ,y.wo_no 														AS inspectWoNo		");
        query.append("		   ,y.description 													AS inspectWoDesc	");
        query.append("		   ,x.remark 														AS inspectRemark	");
        query.append("		   ,x.pm_point_rep_status 											AS pmPointRepStatus	");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+loginUser.getLangId()+"') 			");
        query.append("		   																AS pmPointRepStatusDesc	");
        query.append("		   ,x.repair_desc 													AS repairDesc		");
        query.append("		   ,x.repair_date 													AS repairDate		");
        query.append("		   ,x.repair_by 													AS repairBy			");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = x.comp_no														");
        query.append("		   		AND emp_id = x.repair_by) 									AS repairName		");
        query.append("		   ,x.repair_value 													AS repairValue		");
        query.append("FROM TAWONGPOINT x, TAWORKORDER y, TAPMPOINT z												");
        query.append("WHERE x.comp_no = y.comp_no																	");
        query.append("AND y.comp_no = z.comp_no																		");
        query.append("AND x.pm_point_id = z.pm_point_id																");
        query.append("AND x.wkor_id = y.wkor_id																		");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.wongpoint_id", maBdPointCommonDTO.getWoNgPointId());
        MaBdPointDetailDTO maBdPointDetailDTO = 
        		(MaBdPointDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaBdPointDetailDTO()));
        
        return maBdPointDetailDTO;
    }

    public MaBdPointDetailDTO findPInsDetail(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT	x.wongpoint_id 													AS woNgPointId		");
        query.append("		   ,x.pm_rep_method_type 											AS pmRepMethodType	");
        query.append("		   ,x.actual_date 													AS inspectDate		");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TADEPT																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND dept_id = y.dept_id) 									AS deptDesc			");
        query.append("		,(SELECT b.full_desc																	");
        query.append("			FROM TAEQUIPMENT a, TAEQLOC b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.eqloc_id = b.eqloc_id														");
        query.append("				AND a.equip_id = y.equip_id														");
        query.append("				AND a.comp_no = y.comp_no		) 							AS eqLocDesc		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND emp_id = y.emp_id) 										AS woCraft			");
        query.append("		,(SELECT a.description																	");
        query.append("			FROM TAEQUIPMENT a																	");
        query.append("			WHERE a.comp_no = y.comp_no															");
        query.append("				AND a.equip_id = y.equip_id		) 								AS equipDesc	");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TAEQASMB																	");
        query.append("		   		WHERE comp_no = z.comp_no														");
        query.append("		   		AND eqasmb_id = z.eqasmb_id)								AS asmbDesc			");
        query.append("		   ,z.check_point 													AS checkPoint		");
        query.append("		   ,z.check_method 													AS checkMethod		");
        query.append("		   ,z.fit_basis 													AS fitBasis			");
        query.append("		   ,SFACODE_TO_DESC(z.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+loginUser.getLangId()+"') 							");
        query.append("		   																	AS checkType		");
        query.append("		  ,z.check_min||' /'||z.check_basis_val||' /'||z.check_max||'.('||z.uom||')' AS checkUom");
        query.append("		   ,x.result_value 													AS resultValue		");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+loginUser.getLangId()+"') 		");
        query.append("		   																AS pmPointRsltStatusDesc");
        //query.append("		   ,y.pmptrlrsltlist_id												AS inspectWoNo		");
        //query.append("		   ,y.description 													AS inspectWoDesc	");
        
        query.append("         ,(SELECT wo_no FROM TAWORKORDER wk WHERE wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoNo             ");
        query.append("         ,(SELECT description FROM TAWORKORDER wk WHERE wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoDesc              ");
        
        query.append("		   ,x.remark 														AS inspectRemark	");
        query.append("		   ,x.pm_point_rep_status 											AS pmPointRepStatus	");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+loginUser.getLangId()+"') 			");
        query.append("		   																AS pmPointRepStatusDesc	");
        query.append("		   ,x.repair_desc 													AS repairDesc		");
        query.append("		   ,x.repair_date 													AS repairDate		");
        query.append("		   ,x.repair_by 													AS repairBy			");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = x.comp_no														");
        query.append("		   		AND emp_id = x.repair_by) 									AS repairName		");
        query.append("		   ,x.repair_value 													AS repairValue		");
        query.append("FROM TAWONGPOINT x, TAPMPTRLRSLTLIST y, TAPMPOINT z											");
        query.append("WHERE x.comp_no = y.comp_no																	");
        query.append("AND y.comp_no = z.comp_no																		");
        query.append("AND x.pm_point_id = z.pm_point_id																");
        query.append("AND x.pmptrlrsltlist_id = y.pmptrlrsltlist_id													");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.wongpoint_id", maBdPointCommonDTO.getWoNgPointId());
        MaBdPointDetailDTO maBdPointDetailDTO = 
        		(MaBdPointDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaBdPointDetailDTO()));
        
        return maBdPointDetailDTO;
    }

    public MaBdPointDetailDTO findRInsDetail(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT	x.wongpoint_id 													AS woNgPointId		");
        query.append("		   ,x.pm_rep_method_type 											AS pmRepMethodType	");
        query.append("		   ,x.actual_date 													AS inspectDate		");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TADEPT																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND dept_id = y.dept_id) 									AS deptDesc			");
        query.append("		,(SELECT b.full_desc																	");
        query.append("			FROM TAEQUIPMENT a, TAEQLOC b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.eqloc_id = b.eqloc_id														");
        query.append("				AND a.equip_id = y.equip_id														");
        query.append("				AND a.comp_no = y.comp_no		) 							AS eqLocDesc		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND emp_id = y.emp_id) 										AS woCraft			");
        query.append("		,(SELECT a.description																	");
        query.append("			FROM TAEQUIPMENT a																	");
        query.append("			WHERE a.comp_no = y.comp_no															");
        query.append("				AND a.equip_id = y.equip_id		) 								AS equipDesc	");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TAEQASMB																	");
        query.append("		   		WHERE comp_no = z.comp_no														");
        query.append("		   		AND eqasmb_id = z.eqasmb_id)								AS asmbDesc			");
        query.append("		   ,z.check_point 													AS checkPoint		");
        query.append("		   ,z.check_method 													AS checkMethod		");
        query.append("		   ,z.fit_basis 													AS fitBasis			");
        query.append("		   ,SFACODE_TO_DESC(z.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+loginUser.getLangId()+"') 							");
        query.append("		   																	AS checkType		");
        query.append("		  ,z.check_min||' /'||z.check_basis_val||' /'||z.check_max||'.('||z.uom||')' AS checkUom");
        query.append("		   ,x.result_value 													AS resultValue		");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+loginUser.getLangId()+"') 		");
        query.append("		   																AS pmPointRsltStatusDesc");
        //query.append("		   ,y.pminslist_id 													AS inspectWoNo		");
        //query.append("		   ,y.description 													AS inspectWoDesc	");
        
        query.append("         ,(SELECT wo_no FROM TAWORKORDER wk WHERE wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoNo            ");
        query.append("         ,(SELECT description FROM TAWORKORDER wk WHERE wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoDesc    ");

        query.append("		   ,x.remark 														AS inspectRemark	");
        query.append("		   ,x.pm_point_rep_status 											AS pmPointRepStatus	");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+loginUser.getLangId()+"') 			");
        query.append("		   																AS pmPointRepStatusDesc	");
        query.append("		   ,x.repair_desc 													AS repairDesc		");
        query.append("		   ,x.repair_date 													AS repairDate		");
        query.append("		   ,x.repair_by 													AS repairBy			");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = x.comp_no														");
        query.append("		   		AND emp_id = x.repair_by) 									AS repairName		");
        query.append("		   ,x.repair_value 													AS repairValue		");
        query.append("FROM TAWONGPOINT x, TAPMINSLIST y, TAPMPOINT z												");
        query.append("WHERE x.comp_no = y.comp_no																	");
        query.append("AND y.comp_no = z.comp_no																		");
        query.append("AND x.pm_point_id = z.pm_point_id																");
        query.append("AND x.pminslist_id = y.pminslist_id															");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.wongpoint_id", maBdPointCommonDTO.getWoNgPointId());
        MaBdPointDetailDTO maBdPointDetailDTO = 
        		(MaBdPointDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaBdPointDetailDTO()));
        
        return maBdPointDetailDTO;
    }

    public MaBdPointDetailDTO findDInsDetail(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT	x.wongpoint_id 													AS woNgPointId		");
        query.append("		   ,x.pm_rep_method_type 											AS pmRepMethodType	");
        query.append("		   ,x.actual_date 													AS inspectDate		");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TADEPT																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND dept_id = y.dept_id) 									AS deptDesc			");
        query.append("		,(SELECT b.full_desc																	");
        query.append("			FROM TAEQUIPMENT a, TAEQLOC b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.eqloc_id = b.eqloc_id														");
        query.append("				AND a.equip_id = y.equip_id														");
        query.append("				AND a.comp_no = y.comp_no		) 							AS eqLocDesc		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND emp_id = y.emp_id) 										AS woCraft			");
        query.append("		,(SELECT a.description																	");
        query.append("			FROM TAEQUIPMENT a																	");
        query.append("			WHERE a.comp_no = y.comp_no															");
        query.append("				AND a.equip_id = y.equip_id		) 								AS equipDesc	");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TAEQASMB																	");
        query.append("		   		WHERE comp_no = z.comp_no														");
        query.append("		   		AND eqasmb_id = z.eqasmb_id)								AS asmbDesc			");
        query.append("		   ,z.check_point 													AS checkPoint		");
        query.append("		   ,z.check_method 													AS checkMethod		");
        query.append("		   ,z.fit_basis 													AS fitBasis			");
        query.append("		   ,SFACODE_TO_DESC(z.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+loginUser.getLangId()+"') 							");
        query.append("		   																	AS checkType		");
        query.append("		  ,z.check_min||' /'||z.check_basis_val||' /'||z.check_max||'.('||z.uom||')' AS checkUom");
        query.append("		   ,x.result_value 													AS resultValue		");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+loginUser.getLangId()+"') 		");
        query.append("		   																AS pmPointRsltStatusDesc");
        //query.append("		   ,y.pminsdlist_id 														AS inspectWoNo		");
        //query.append("		   ,y.description 													AS inspectWoDesc	");
        
        query.append("         ,(SELECT wo_no FROM TAWORKORDER wk WHERE wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoNo             ");
        query.append("         ,(SELECT description FROM TAWORKORDER wk WHERE wk.comp_no=x.comp_no AND wk.wongpoint_id = x.wongpoint_id)    AS inspectWoDesc              ");
        
        query.append("		   ,x.remark 														AS inspectRemark	");
        query.append("		   ,x.pm_point_rep_status 											AS pmPointRepStatus	");
        query.append("		   ,SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+loginUser.getLangId()+"') 			");
        query.append("		   																AS pmPointRepStatusDesc	");
        query.append("		   ,x.repair_desc 													AS repairDesc		");
        query.append("		   ,x.repair_date 													AS repairDate		");
        query.append("		   ,x.repair_by 													AS repairBy			");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = x.comp_no														");
        query.append("		   		AND emp_id = x.repair_by) 									AS repairName		");
        query.append("		   ,x.repair_value 													AS repairValue		");
        query.append("FROM TAWONGPOINT x, TAPMINSDLIST y, TAPMPOINT z												");
        query.append("WHERE x.comp_no = y.comp_no																	");
        query.append("AND y.comp_no = z.comp_no																		");
        query.append("AND x.pm_point_id = z.pm_point_id																");
        query.append("AND x.pminsdlist_id = y.pminsdlist_id															");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.wongpoint_id", maBdPointCommonDTO.getWoNgPointId());
        MaBdPointDetailDTO maBdPointDetailDTO = 
        		(MaBdPointDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaBdPointDetailDTO()));
        
        return maBdPointDetailDTO;
    }
    public String selectPmiType(MaBdPointCommonDTO maBdPointCommonDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT pmi_type	FROM TAWONGPOINT	");
        query.append("WHERE 1=1								");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        query.getAndQuery("wongpoint_id", maBdPointCommonDTO.getWoNgPointId());
    	
    	return QueryBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maBdPointDetailDTO
     * @return
     */
    public int updateDetail(MaBdPointDetailDTO maBdPointDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAWOPOINT SET		            ");
    	query.append("	     pm_rep_method_type   = 'DT',   ");
    	query.append("	     pm_point_rep_status  = ?,      ");
        query.append("       repair_desc          = ?,      ");
        query.append("       repair_date          = ?,      ");
        query.append("       repair_by            = ?       ");
    	query.append("WHERE  comp_no              = ?	    ");
    	query.append("  AND  wongpoint_id         = ?       ");
    	
    	Object[] objects = new Object[] {
    			maBdPointDetailDTO.getPmPointRepStatus(),
    			maBdPointDetailDTO.getRepairDesc(),
    			maBdPointDetailDTO.getRepairDate(),
    			maBdPointDetailDTO.getRepairBy(),
    			maBdPointDetailDTO.getCompNo(),
    			maBdPointDetailDTO.getWoNgPointId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int updateNgDetail(MaBdPointDetailDTO maBdPointDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAWONGPOINT SET		        ");
    	query.append("	     pm_rep_method_type   = 'DT',   ");
    	query.append("	     pm_point_rep_status  = ?,      ");
        query.append("       repair_desc          = ?,      ");
        query.append("       repair_date          = ?,      ");
        query.append("       repair_value         = ?,      ");
        query.append("       repair_by            = ?       ");
    	query.append("WHERE  comp_no              = ?	    ");
    	query.append("  AND  wongpoint_id         = ?       ");
    	
    	Object[] objects = new Object[] {
    			maBdPointDetailDTO.getPmPointRepStatus(),
    			maBdPointDetailDTO.getRepairDesc(),
    			maBdPointDetailDTO.getRepairDate(),
    			maBdPointDetailDTO.getRepairValue(),
    			maBdPointDetailDTO.getRepairBy(),
    			maBdPointDetailDTO.getCompNo(),
    			maBdPointDetailDTO.getWoNgPointId()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
}