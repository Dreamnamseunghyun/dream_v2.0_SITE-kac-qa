package dream.work.rpt.mabdpoint.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.work.rpt.mabdpoint.dao.MaBdPointListDAO;
import dream.work.rpt.mabdpoint.dto.MaBdPointCommonDTO;

/**
 * 이상점검조치 - 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maBdPointListDAOTarget"
 * @spring.txbn id="maBdPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBdPointListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaBdPointListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maBdPointCommonDTO
     * @return List
     */
    public List findList(MaBdPointCommonDTO maBdPointCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT	'' 																AS seqNo			");
        query.append("		   ,'' 																AS isDelCheck		");
        query.append("		   ,x.wopoint_id 													AS woPointId		");
        query.append("		   ,x.pm_rep_method_type 											AS pmRepMethodType	");
        query.append("		   ,																					");
        query.getDate("y.start_date", "inspectDate");
        query.append("		,STUFF((SELECT ',' + b.description														");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b														");
        query.append("			WHERE a.comp_no = b.comp_no															");
        query.append("				AND a.equip_id = b.equip_id														");
        query.append("				AND a.wkor_id = y.wkor_id														");
        query.append("				AND a.comp_no = y.comp_no														");
        query.append("			FOR XML PATH('')), 1, 1, '')	 								AS equipDesc		");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = y.comp_no														");
        query.append("		   		AND emp_id = y.emp_id) 										AS woCraft			");
        query.append("		   ,(SELECT description																	");
        query.append("		   		FROM TAEQASMB																	");
        query.append("		   		WHERE comp_no = z.comp_no														");
        query.append("		   		AND eqasmb_id = z.eqasmb_id)+'/'+												");
        query.append("		   	z.check_point 													AS asmbInspect		");
        query.append("		   ,dbo.SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 		");
        query.append("		   																	AS pmPointRsltStatus");
        query.append("		   ,x.result_value 													AS resultValue		");
        query.append("		   ,(SELECT wo_no FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wopoint_id = x.wopoint_id)	AS inspectWoNo		");
        query.append("		   ,(SELECT description FROM TAWORKORDER wk where wk.comp_no=x.comp_no AND wk.wopoint_id = x.wopoint_id)	AS inspectWoDesc	");
        query.append("		   ,dbo.SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') 			");
        query.append("		   																	AS pmPointRepStatus	");
        query.append("		   ,x.repair_desc 													AS repairDesc		");
        query.append("		   ,																					");
        query.getDate("x.repair_date", "repairDate");
        query.append("		   ,(SELECT emp_name																	");
        query.append("		   		FROM TAEMP																		");
        query.append("		   		WHERE comp_no = x.comp_no														");
        query.append("		   		AND emp_id = x.repair_by) 									AS repairBy			");
        query.append("FROM TAWOPOINT x, TAWORKORDER y, TAPMPOINT z													");
        query.append("WHERE x.comp_no = y.comp_no																	");
        query.append("AND y.comp_no = z.comp_no																		");
        query.append("AND x.pm_point_id = z.pm_point_id																");
        query.append("AND x.wkor_id = y.wkor_id																		");
        query.append("AND y.wo_status = 'C'																			");
        query.append("AND x.pm_point_rslt_status = 'BD'																");
        query.append(this.getWhere(maBdPointCommonDTO, user));
        query.append("ORDER BY y.start_date																			");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maBdPointCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaBdPointCommonDTO maBdPointCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
      
//        query.getAndQuery("x.comp_no", maBdPointCommonDTO.getCompNo());
//        if (!"".equals(maBdPointCommonDTO.getWoPointId()))
//        {
//            query.getAndQuery("x.wopoint_id", maBdPointCommonDTO.getWoPointId());
//            return query.toString();
//        }
        //점검일자
        query.getAndDateQuery("y.end_date", maBdPointCommonDTO.getFilterStartDate(), maBdPointCommonDTO.getFilterEndDate());
        //조치결과
        query.getCodeLikeQuery("x.pm_point_rep_status", "dbo.SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')", 
        		maBdPointCommonDTO.getFilterRepStatus(), maBdPointCommonDTO.getFilterRepStatusDesc());
        // 부서
        query.getDeptLevelQuery("y.dept_id", maBdPointCommonDTO.getFilterDeptId(), maBdPointCommonDTO.getFilterDeptDesc(), maBdPointCommonDTO.getCompNo());
        //작업자
        query.getCodeLikeQuery("y.emp_id", "(SELECT emp_name FROM TAEMP WHERE comp_no = y.comp_no AND emp_id = y.emp_id)", 
        		maBdPointCommonDTO.getFilterEmpId(), maBdPointCommonDTO.getFilterEmpName());
        //위치
        if(!"".equals(maBdPointCommonDTO.getFilterEqLocId())||!"".equals(maBdPointCommonDTO.getFilterEqLocDesc())){
        	query.append("AND y.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqloc_id", maBdPointCommonDTO.getFilterEqLocId(), maBdPointCommonDTO.getFilterEqLocDesc(), maBdPointCommonDTO.getCompNo());
        	query.append("									))					");
        }
        //종류
        if(!"".equals(maBdPointCommonDTO.getFilterEqCtgId())||!"".equals(maBdPointCommonDTO.getFilterEqCtgDesc())){
        	query.append("AND y.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqctg_id", maBdPointCommonDTO.getFilterEqCtgId(), maBdPointCommonDTO.getFilterEqCtgDesc(), maBdPointCommonDTO.getCompNo());
        	query.append("									))					");
        }
        //설비유형
        if(!"".equals(maBdPointCommonDTO.getFilterEqCtgTypeId())||!"".equals(maBdPointCommonDTO.getFilterEqCtgTypeDesc())){
        	query.append("AND y.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", maBdPointCommonDTO.getFilterEqCtgTypeId(), maBdPointCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", maBdPointCommonDTO.getCompNo(), user.getLangId());
            query.append("									))					");
        }
        query.getWkCtrLevelQuery("y.wkctr_id", maBdPointCommonDTO.getFilterWkCtrId(), maBdPointCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
        
        // 성능확인점검여부
        query.getAndQuery("z.IS_FUNCINSRSLT", maBdPointCommonDTO.getFilterIsFuncInsRslt());
        
        return query.toString();
    }
    
    /**
     * 조치 wo 발행
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param loginUser
     * @return
     */
    public int createBdWo(String id, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("SELECT NEXT VALUE FOR SQAWKOR_ID	");
        
		String wkorId = QuerySqlBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
		
		query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	query.append("INSERT INTO TAWORKORDER(																			");
    	query.append("	comp_no, 					wkor_id, 					wo_no,									");
    	query.append("	wkor_date,					description,				wo_status,								");
    	query.append("	wo_type,					pm_type,					start_date,								");
    	query.append("	end_date,					dept_id,					emp_id,									");
    	query.append("	wo_gen_type,				wopoint_id,					wkctr_id)								");
    	query.append("SELECT																							");
    	query.append("	x.comp_no,					'"+wkorId+"', 				'"+wkorId+"',							");
    	query.append("	x.wkor_date,																					");
    	query.append("	'['+(SELECT aa.key_name FROM TALANG aa WHERE key_no='bdPm' AND key_type='LABEL' AND lang='"+loginUser.getLangId()+"') +']'+	");
        query.append("		STUFF((SELECT ',' + b.description												");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b															");
        query.append("			WHERE a.comp_no = b.comp_no																");
        query.append("				AND a.equip_id = b.equip_id															");
        query.append("				AND a.wkor_id = x.wkor_id															");
        query.append("				AND a.comp_no = x.comp_no															");
        query.append("			FOR XML PATH('')),1,1,'')+' '+															");
    	query.append("	(SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id = 					");
    	query.append("	(SELECT eqasmb_id FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id))+' '+	");
    	query.append("	(SELECT check_point FROM TAPMPOINT WHERE comp_no='"+loginUser.getCompNo()+"' AND pm_point_id = z.pm_point_id),		");
    	query.append("	'P',																							");
    	query.append("	'PMW',						'RPR',						CONVERT(VARCHAR, GETDATE(), 112),			");
    	query.append("	CONVERT(VARCHAR, GETDATE(), 112),x.dept_id,					x.emp_id, 								");
    	query.append("	'WOPOINT', 					'"+id+"',					x.wkctr_id								");
    	query.append("FROM TAWORKORDER x, TAWOPOINT z																	");
    	query.append("WHERE 1=1																							");
    	query.append("AND x.comp_no = z.comp_no																			");
    	query.append("AND x.wkor_id = z.wkor_id																			");
    	query.append("AND z.pm_rep_method_type IS NULL																	");
    	query.getAndQuery("z.wopoint_id", id);
    	query.getAndQuery("z.comp_no", loginUser.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	if(!"".equals(id)){
        	query = new QuerySqlBuffer();
        	
        	query.append("INSERT INTO TAWOEQUIP(comp_no, woequip_id,wkor_id,equip_id)				");
    		query.append("SELECT comp_no, NEXT VALUE FOR SQAWOEQUIP_ID, ?, equip_id						");
    		query.append("FROM TAWOEQUIP															");
    		query.append("WHERE comp_no = ?															");
    		query.append("  AND wkor_id = (SELECT wkor_id FROM TAWOPOINT							");
    		query.append("			WHERE wopoint_id = ?											");
    		query.append("			AND comp_no = ?													");
    		query.append("			AND pm_rep_method_type IS NULL	)								");
    		Object[] objects1 = new Object[] {
    				wkorId,
    				loginUser.getCompNo(),
    				id,
    				loginUser.getCompNo()
        	};
        	rtnValue = this.getJdbcTemplate().update(query.toString(), objects1);
        	
        }
    	
    	query = new QuerySqlBuffer();
    	query.append("UPDATE TAWOPOINT	SET 						");
    	query.append("pm_rep_method_type = 'WO'						");
    	query.append(",pm_wkor_id = 								");
    	query.append("				(SELECT wkor_id					");
    	query.append("					FROM TAWORKORDER			");
    	query.append("					WHERE 1=1					");
    	query.getAndQuery("comp_no", loginUser.getCompNo());
    	query.getAndQuery("wopoint_id", id);
    	query.append("				)								");
    	query.append("WHERE pm_rep_method_type IS NULL				");
    	query.getAndQuery("wopoint_id", id);
    	query.getAndQuery("comp_no", loginUser.getCompNo());
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

	@Override
	public int createBdWo(MaBdPointCommonDTO maBdPointCommonDTO, String id, User loginUser) {
		// TODO Auto-generated method stub
		return 0;
	}

    /* (non-Javadoc)
     * @see dream.work.rpt.mabdpoint.dao.MaBdPointListDAO#findTotalCount(dream.work.rpt.mabdpoint.dto.MaBdPointCommonDTO, common.bean.User)
     */
    @Override
    public String findTotalCount(MaBdPointCommonDTO maBdPointCommonDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
    
}