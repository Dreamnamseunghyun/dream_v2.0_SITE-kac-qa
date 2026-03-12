package dream.work.rpt.mapmtrend.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.work.rpt.mapmtrend.dao.MaPmTrendChartDAO;
import dream.work.rpt.mapmtrend.dto.MaPmTrendChartDTO;

/**
 * 예방점검경향분석 DAO
 * @author  kim21017
 * @version $Id: MaPmTrendChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPmTrendChartDAOTarget"
 * @spring.txbn id="maPmTrendChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmTrendChartDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPmTrendChartDAO
{
    /**
     * 예방점검경향분석 find grid
     * @author  kim21017
     * @version $Id: MaPmTrendChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmTrendChartDTO
     * @return List
     */
    public List findPmList(MaPmTrendChartDTO maPmTrendChartDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT '' AS seqNo															");
        query.append("		,x.pm_point_id AS pmPointId												");
        query.append("		,STUFF((SELECT ',' + c.full_desc										");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b, TAEQLOC c							");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND b.eqloc_id = c.eqloc_id										");
        query.append("				AND a.pm_id = y.pm_id											");
        query.append("				AND a.comp_no = y.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '') AS eqLocDesc							");
        query.append("		,STUFF((SELECT ',' + c.full_desc										");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b, TAEQCTG c							");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND b.eqctg_id = c.eqctg_id										");
        query.append("				AND a.pm_id = y.pm_id											");
        query.append("				AND a.comp_no = y.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '') AS eqCtgDesc							");
        query.append("		,STUFF((SELECT ',' + b.description										");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b										");
        query.append("			WHERE a.comp_no = b.comp_no											");
        query.append("				AND a.equip_id = b.equip_id										");
        query.append("				AND a.pm_id = y.pm_id											");
        query.append("				AND a.comp_no = y.comp_no										");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc							");
        query.append("		,(SELECT description FROM TAEQASMB										");
        query.append("			WHERE comp_no = x.comp_no AND eqasmb_id = x.eqasmb_id)+'/'+			");
        query.append("		 x.check_point AS asmbPoint												");
        query.append("		,CONVERT(VARCHAR, x.check_min)+' / '+CONVERT(VARCHAR, x.check_basis_val)+' / '+CONVERT(VARCHAR, x.check_max) AS checkVal		");
        query.append("		,x.uom AS uom															");
        query.append("FROM TAPMPOINT x, TAPMLST y													");
        query.append("WHERE x.comp_no = y.comp_no													");
        query.append("  AND x.pm_id = y.pm_id														");
        query.append(this.getWhere(maPmTrendChartDTO, user));
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 예방점검경향분석 find chartwfww
     * @author  kim21017
     * @version $Id: MaPmTrendChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmTrendChartDTO
     * @return List
     */
    public List findPmChart(MaPmTrendChartDTO maPmTrendChartDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT ROW_NUMBER() OVER(ORDER BY y.end_date) AS ID	");
        query.append("		,CONVERT(VARCHAR(5), CONVERT(DATE, y.end_date), 101) days");
        query.append("		,x.result_value cnt								");
        query.append("		,z.check_min minval								");
        query.append("		,z.check_max maxval								");
        query.append("FROM TAWOPOINT x, TAWORKORDER y , TAPMPOINT z			");
        query.append("WHERE x.comp_no = y.comp_no							");
        query.append("  AND y.comp_no = z.comp_no							");
        query.append("  AND x.wkor_id = y.wkor_id							");
        query.append("  AND x.pm_point_id = z.pm_point_id					");
        query.getAndQuery("x.pm_point_id", maPmTrendChartDTO.getPmPointId());
        query.getAndDateQuery("y.end_date", maPmTrendChartDTO.getFilterStartDate(), maPmTrendChartDTO.getFilterEndDate());
        query.getAndQuery("x.comp_no", maPmTrendChartDTO.getCompNo());
        query.append("ORDER BY y.end_date									");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaPmTrendChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmTrendChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPmTrendChartDTO maPmTrendChartDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", maPmTrendChartDTO.getCompNo());
        query.getAndQuery("x.check_type", "VAL");
        if(!"".equals(maPmTrendChartDTO.getFilterEquipDesc())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
            query.getLikeQuery("description", maPmTrendChartDTO.getFilterEquipDesc());
        	query.append("									))					");
        }
        if(!"".equals(maPmTrendChartDTO.getFilterEqLocId())||!"".equals(maPmTrendChartDTO.getFilterEqLocDesc())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqloc_id", maPmTrendChartDTO.getFilterEqLocId(), maPmTrendChartDTO.getFilterEqLocDesc(), maPmTrendChartDTO.getCompNo());
        	query.append("									))					");
        }
        if(!"".equals(maPmTrendChartDTO.getFilterEqCtgId())||!"".equals(maPmTrendChartDTO.getFilterEqCtgDesc())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqCtgLevelQuery("eqctg_id", maPmTrendChartDTO.getFilterEqCtgId(), maPmTrendChartDTO.getFilterEqCtgDesc(), maPmTrendChartDTO.getCompNo());
        	query.append("									))					");
        }
        if(!"".equals(maPmTrendChartDTO.getFilterPlfTypeId())||!"".equals(maPmTrendChartDTO.getFilterPlfTypeDesc())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("plf_type", maPmTrendChartDTO.getFilterPlfTypeId(), maPmTrendChartDTO.getFilterPlfTypeDesc(), "PLF_TYPE", maPmTrendChartDTO.getCompNo(),user.getLangId());
        	query.append("									))					");
        }
        if(!"".equals(maPmTrendChartDTO.getFilterIsLawEq())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getLikeQuery("is_law_eq", maPmTrendChartDTO.getFilterIsLawEq());
        	query.append("									))					");
        }
        if(!"".equals(maPmTrendChartDTO.getFilterMaker())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getLikeQuery("maker", maPmTrendChartDTO.getFilterMaker());
        	query.append("									))					");
        }
        if(!"".equals(maPmTrendChartDTO.getFilterModelNo())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getLikeQuery("model_no", maPmTrendChartDTO.getFilterModelNo());
        	query.append("									))					");
        }
        if(!"".equals(maPmTrendChartDTO.getFilterMainMngId())||!"".equals(maPmTrendChartDTO.getFilterMainMngName())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = main_mng_id AND a.comp_no='"+maPmTrendChartDTO.getCompNo()+"')", 
            		maPmTrendChartDTO.getFilterMainMngId(), maPmTrendChartDTO.getFilterMainMngName());
        	query.append("									))					");
        }
        if(!"".equals(maPmTrendChartDTO.getFilterSubMngId())||!"".equals(maPmTrendChartDTO.getFilterSubMngName())){
        	query.append("AND y.pm_id IN (SELECT pm_id FROM TAPMEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = sub_mng_id AND a.comp_no='"+maPmTrendChartDTO.getCompNo()+"')", 
            		maPmTrendChartDTO.getFilterSubMngId(), maPmTrendChartDTO.getFilterSubMngName());
        	query.append("									))					");
        }
        
        query.getDeptLevelQuery("y.dept_id", maPmTrendChartDTO.getFilterDeptId(),maPmTrendChartDTO.getFilterDeptDesc(), maPmTrendChartDTO.getCompNo());
        
        return query.toString();
    }

	@Override
	public String findTotalCount(MaPmTrendChartDTO maPmTrendChartDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}

    @Override
    public List findDpmChart(MaPmTrendChartDTO maPmTrendChartDTO)
    {
        // TODO Auto-generated method stub
        return null;
    }
    
}