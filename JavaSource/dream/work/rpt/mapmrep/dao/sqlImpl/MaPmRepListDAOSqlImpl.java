package dream.work.rpt.mapmrep.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.work.rpt.mapmrep.dao.MaPmRepListDAO;
import dream.work.rpt.mapmrep.dto.MaPmRepListDTO;

/**
 * 예방수리내역DAO
 * @author  kim21017
 * @version $Id: MaPmRepListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPmRepListDAOTarget"
 * @spring.txbn id="maPmRepListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPmRepListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPmRepListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPmRepListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmRepListDTO
     * @return List
     */
    public List findPmRepList(MaPmRepListDTO maPmRepListDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT '' seqNo																						");
		query.append("       ,x.wo_no woNo																					");
		query.append("       ,x.description woDesc																			");
        query.append("       ,																								");
		query.getDate("x.start_date", "startDate");
        query.append("		,STUFF((SELECT ',' + b.description																");
        query.append("				FROM TAWOEQUIP a, TAEQUIPMENT b															");
        query.append("				WHERE a.comp_no = b.comp_no																");
        query.append("				AND a.equip_id = b.equip_id																");
        query.append("				AND a.wkor_id = x.wkor_id																");
        query.append("				AND a.comp_no = x.comp_no																");
        query.append("				FOR XML PATH('')), 1, 1, '') AS eqDesc													");
		query.append("       ,(SELECT description FROM TADEPT WHERE comp_no = x.comp_no AND dept_id = x.dept_id) deptDesc	");
		query.append("       ,dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS',x.comp_no,'"+user.getLangId()+"') pmTypeDesc	");
		query.append("       ,x.pm_type	 pmType																				");
		query.append("       ,x.perform perform																				");
		query.append("       ,x.wkor_id wkorId																				");
        query.append("		,(SELECT CONVERT(VARCHAR,MIN(b.equip_id))														");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b																");
        query.append("			WHERE a.comp_no = b.comp_no																	");
        query.append("				AND a.equip_id = b.equip_id																");
        query.append("				AND a.wkor_id = x.wkor_id																");
        query.append("			GROUP By a.comp_no, a.wkor_id	) AS eqId													");
		query.append("FROM TAWORKORDER x																					");
		query.append("WHERE 1=1																								");
		query.append(this.getWhere(maPmRepListDTO,user));
		
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaPmRepListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPmRepListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPmRepListDTO maPmRepListDTO,User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	String compNo = maPmRepListDTO.getCompNo();
    	//회사코드
    	query.getAndQuery("x.comp_no", compNo);
    	//고장작업
    	query.getAndQuery("SUBSTRING(x.wo_type,1,2)", "PM");
    	//상태- 완료
    	query.getAndQuery("x.wo_status", "C");
    	//작업일자
		query.getAndDateQuery("x.start_date", maPmRepListDTO.getFilterStartDate(), maPmRepListDTO.getFilterEndDate());
		//부서
        query.getDeptLevelQuery("x.dept_id", maPmRepListDTO.getFilterDeptId(), maPmRepListDTO.getFilterDeptDesc(), compNo);
        //설비
        if(!"".equals(maPmRepListDTO.getFilterEquipId())||!"".equals(maPmRepListDTO.getFilterEquipDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("equip_id", "description+item_no", maPmRepListDTO.getFilterEquipId(), maPmRepListDTO.getFilterEquipDesc());
            query.append("									))					");
        }
        //위치
        if(!"".equals(maPmRepListDTO.getFilterEqLocId())||!"".equals(maPmRepListDTO.getFilterEqLocDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqloc_id", maPmRepListDTO.getFilterEqLocId(), maPmRepListDTO.getFilterEqLocDesc(), compNo);
            query.append("									))					");
        }
        //종류
        if(!"".equals(maPmRepListDTO.getFilterEqCtgId())||!"".equals(maPmRepListDTO.getFilterEqCtgDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqCtgLevelQuery("eqctg_id", maPmRepListDTO.getFilterEqCtgId(), maPmRepListDTO.getFilterEqCtgDesc(), compNo);
            query.append("									))					");
        }
        //내/외자
        if(!"".equals(maPmRepListDTO.getFilterPlfTypeId())||!"".equals(maPmRepListDTO.getFilterPlfTypeDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("plf_type", maPmRepListDTO.getFilterPlfTypeId(), maPmRepListDTO.getFilterPlfTypeDesc(), "PLF_TYPE", compNo, user.getLangId());
        	query.append("									))					");
        }
    	//법정설비
        if(!"".equals(maPmRepListDTO.getFilterIsLawEq())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getLikeQuery("is_law_eq", maPmRepListDTO.getFilterIsLawEq());
            query.append("									))					");
        }
        //관리자(정)
        if(!"".equals(maPmRepListDTO.getFilterMainMngId())||!"".equals(maPmRepListDTO.getFilterMainMngName())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = main_mng_id AND a.comp_no='"+compNo+"')", 
        			maPmRepListDTO.getFilterMainMngId(), maPmRepListDTO.getFilterMainMngName());
            query.append("									))					");
        }
        //관리자(부)
        if(!"".equals(maPmRepListDTO.getFilterSubMngId())||!"".equals(maPmRepListDTO.getFilterSubMngName())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = sub_mng_id AND a.comp_no='"+compNo+"')", 
        			maPmRepListDTO.getFilterSubMngId(), maPmRepListDTO.getFilterSubMngName());
        	query.append("									))					");
        }
        //작업형태
    	query.getSysCdQuery("x.pm_type", maPmRepListDTO.getFilterPmTypeId(), maPmRepListDTO.getFilterPmTypeDesc(), "x.wo_type+'_TYPE'", compNo, user.getLangId());
    	
    	
    	return query.toString();
    }

    /* (non-Javadoc)
     * @see dream.work.rpt.mapmrep.dao.MaPmRepListDAO#findTotalCount(dream.work.rpt.mapmrep.dto.MaPmRepListDTO, common.bean.User)
     */
    @Override
    public String findTotalCount(MaPmRepListDTO maPmRepListDTO, User user)
    {
        // TODO Auto-generated method stub
        return null;
    }
}