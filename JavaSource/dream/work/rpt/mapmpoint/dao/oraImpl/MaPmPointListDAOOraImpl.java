package dream.work.rpt.mapmpoint.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.rpt.mapmpoint.dao.MaPmPointListDAO;
import dream.work.rpt.mapmpoint.dto.MaPmPointListDTO;

/**
 * 예방점검내역DAO
 * @author  kim21017
 * @version $Id: MaPmPointListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPmPointListDAOTarget"
 * @spring.txbn id="maPmPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmPointListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPmPointListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPmPointListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmPointListDTO
     * @return List
     */
    public List findPmPointList(MaPmPointListDTO maPmPointListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT '' seqNo																						");
		query.append("       ,x.wo_no woNo																					");
		query.append("       ,x.description woDesc																			");
        query.append("       ,																								");
		query.getDate("x.start_date", "startDate");
        query.append("		,(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)														");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b																");
        query.append("			WHERE a.comp_no = b.comp_no																	");
        query.append("				AND a.equip_id = b.equip_id																");
        query.append("				AND a.wkor_id = x.wkor_id																");
        query.append("				AND a.comp_no = x.comp_no																");
        query.append("			GROUP By a.comp_no, a.wkor_id	) AS eqDesc													");
		query.append("       ,(SELECT description FROM TADEPT WHERE comp_no = x.comp_no AND dept_id = x.dept_id) deptDesc	");
		query.append("       ,(SELECT emp_name FROM TAEMP WHERE comp_no = x.comp_no AND emp_id = x.emp_id) empDesc			");
		query.append("       ,(SELECT description FROM TAEQASMB WHERE comp_no = z.comp_no AND eqasmb_id = (SELECT eqasmb_id FROM TAPMPOINT WHERE pm_point_id = z.pm_point_id)) eqAsmbDesc");
		query.append("       ,(SELECT check_point FROM TAPMPOINT WHERE pm_point_id = z.pm_point_id) checkPoint				");
		query.append("       ,SFACODE_TO_DESC(z.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+user.getLangId()+"') pmPointRsltStatus");
		query.append("       ,z.result_value resultValue																	");
		query.append("       ,x.pm_type pmType																				");
		query.append("       ,																								");
		query.getDate("z.repair_date", "repairDate");
		query.append("       ,(SELECT emp_name FROM TAEMP WHERE comp_no = x.comp_no AND emp_id = z.repair_by) repairBy		");
		query.append("       ,z.repair_desc repairDesc																		");
		query.append("       ,x.wkor_id wkorId																				");
        query.append("		,(SELECT TO_CHAR(MIN(b.equip_id))																");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b																");
        query.append("			WHERE a.comp_no = b.comp_no																	");
        query.append("				AND a.equip_id = b.equip_id																");
        query.append("				AND a.wkor_id = x.wkor_id																");
        query.append("			GROUP By a.comp_no, a.wkor_id	) AS eqId													");
		query.append("FROM TAWORKORDER x, TAWOPOINT z																		");
		query.append("WHERE 1=1																								");
		query.append("  AND x.comp_no = z.comp_no																			");
		query.append("  AND x.wkor_id = z.wkor_id																			");
		query.append(this.getWhere(maPmPointListDTO, user));
		
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaPmPointListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmPointListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPmPointListDTO maPmPointListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = maPmPointListDTO.getCompNo();
    	//회사코드
    	query.getAndQuery("x.comp_no", compNo);
    	//고장작업
    	query.getAndQuery("substr(x.wo_type,0,2)", "PM");
    	//점검
    	query.getAndQuery("x.pm_type", "INS");
    	//상태- 완료
    	query.getAndQuery("x.wo_status", "C");
    	//작업일자
		query.getAndDateQuery("x.start_date", maPmPointListDTO.getFilterStartDate(), maPmPointListDTO.getFilterEndDate());
		//부서
        query.getDeptLevelQuery("x.dept_id", maPmPointListDTO.getFilterDeptId(), maPmPointListDTO.getFilterDeptDesc(), compNo);
        //설비
        if(!"".equals(maPmPointListDTO.getFilterEquipId())||!"".equals(maPmPointListDTO.getFilterEquipDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("equip_id", "description", maPmPointListDTO.getFilterEquipId(), maPmPointListDTO.getFilterEquipDesc());
            query.append("									))					");
        }
        //위치
        if(!"".equals(maPmPointListDTO.getFilterEqLocId())||!"".equals(maPmPointListDTO.getFilterEqLocDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqloc_id", maPmPointListDTO.getFilterEqLocId(), maPmPointListDTO.getFilterEqLocDesc(), compNo);
            query.append("									))					");
        }
        //종류
        if(!"".equals(maPmPointListDTO.getFilterEqCtgId())||!"".equals(maPmPointListDTO.getFilterEqCtgDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqCtgLevelQuery("eqctg_id", maPmPointListDTO.getFilterEqCtgId(), maPmPointListDTO.getFilterEqCtgDesc(), compNo);
            query.append("									))					");
        }
        //내/외자
        if(!"".equals(maPmPointListDTO.getFilterPlfTypeId())||!"".equals(maPmPointListDTO.getFilterPlfTypeDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("plf_type", maPmPointListDTO.getFilterPlfTypeId(), maPmPointListDTO.getFilterPlfTypeDesc(), "PLF_TYPE", compNo, user.getLangId());
        	query.append("									))					");
        }
    	//법정설비
        if(!"".equals(maPmPointListDTO.getFilterIsLawEq())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getLikeQuery("is_law_eq", maPmPointListDTO.getFilterIsLawEq());
            query.append("									))					");
        }
        //관리자(정)
        if(!"".equals(maPmPointListDTO.getFilterMainMngId())||!"".equals(maPmPointListDTO.getFilterMainMngName())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = main_mng_id AND a.comp_no='"+compNo+"')", 
            		maPmPointListDTO.getFilterMainMngId(), maPmPointListDTO.getFilterMainMngName());
            query.append("									))					");
        }
        //관리자(부)
        if(!"".equals(maPmPointListDTO.getFilterSubMngId())||!"".equals(maPmPointListDTO.getFilterSubMngName())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = sub_mng_id AND a.comp_no='"+compNo+"')", 
            		maPmPointListDTO.getFilterSubMngId(), maPmPointListDTO.getFilterSubMngName());
        	query.append("									))					");
        }
        //작업종류
        query.getCodeLikeQuery("x.wo_type", "SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')", maPmPointListDTO.getFilterWoTypeId(), maPmPointListDTO.getFilterWoTypeDesc());
        //작업종류
        query.getCodeLikeQuery("x.pm_type", "SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')", maPmPointListDTO.getFilterPmTypeId(), maPmPointListDTO.getFilterPmTypeDesc());
        //작업분류
        query.getCodeLikeQuery("(SELECT work_kind FROM TAPMLST WHERE x.pm_id=pm_id)", "SFACODE_TO_DESC((SELECT work_kind FROM TAPMLST WHERE x.pm_id=pm_id),'WORK_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')", maPmPointListDTO.getFilterWorkKindId(), maPmPointListDTO.getFilterWorkKindDesc());
        
        
    	return query.toString();
    }
}