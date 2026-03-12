package enhance.kac.pmkpi.smskpi.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.pmkpi.smskpi.dao.KacPmkpiSmsListDAO;
import enhance.kac.pmkpi.smskpi.dto.KacPmkpiSmsCommonDTO;

/**
 * SMSKPI - 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="kacPmkpiSmsListDAOTarget"
 * @spring.txbn id="kacPmkpiSmsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacPmkpiSmsListDAOOraImpl extends BaseJdbcDaoSupportOra implements KacPmkpiSmsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacPmkpiSmsCommonDTO
     * @return List
     */
    public List findList(KacPmkpiSmsCommonDTO kacPmkpiSmsCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        

       return null; 
     //   return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacPmkpiSmsCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(KacPmkpiSmsCommonDTO kacPmkpiSmsCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
      
        query.getAndQuery("x.comp_no", kacPmkpiSmsCommonDTO.getCompNo());
        if (!"".equals(kacPmkpiSmsCommonDTO.getWoPointId()))
        {
            query.getAndQuery("x.wopoint_id", kacPmkpiSmsCommonDTO.getWoPointId());
            return query.toString();
        }
        //점검일자
        query.getAndDateQuery("y.end_date", kacPmkpiSmsCommonDTO.getFilterStartDate(), kacPmkpiSmsCommonDTO.getFilterEndDate());
        //조치결과
        query.getCodeLikeQuery("x.pm_point_rep_status", "SFACODE_TO_DESC(x.pm_point_rep_status,'PM_POINT_REP_STATUS','SYS',x.comp_no,'"+user.getLangId()+"')", 
        		kacPmkpiSmsCommonDTO.getFilterRepStatus(), kacPmkpiSmsCommonDTO.getFilterRepStatusDesc());
        // 부서
        query.getDeptLevelQuery("y.dept_id", kacPmkpiSmsCommonDTO.getFilterDeptId(), kacPmkpiSmsCommonDTO.getFilterDeptDesc(), kacPmkpiSmsCommonDTO.getCompNo());
        //작업자
        query.getCodeLikeQuery("y.emp_id", "(SELECT emp_name FROM TAEMP WHERE comp_no = y.comp_no AND emp_id = y.emp_id)", 
        		kacPmkpiSmsCommonDTO.getFilterEmpId(), kacPmkpiSmsCommonDTO.getFilterEmpName());
        //위치
        if(!"".equals(kacPmkpiSmsCommonDTO.getFilterEqLocId())||!"".equals(kacPmkpiSmsCommonDTO.getFilterEqLocDesc())){
        	query.append("AND y.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqloc_id", kacPmkpiSmsCommonDTO.getFilterEqLocId(), kacPmkpiSmsCommonDTO.getFilterEqLocDesc(), kacPmkpiSmsCommonDTO.getCompNo());
        	query.append("									))					");
        }
        //종류
        if(!"".equals(kacPmkpiSmsCommonDTO.getFilterEqCtgId())||!"".equals(kacPmkpiSmsCommonDTO.getFilterEqCtgDesc())){
        	query.append("AND y.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 			");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqctg_id", kacPmkpiSmsCommonDTO.getFilterEqCtgId(), kacPmkpiSmsCommonDTO.getFilterEqCtgDesc(), kacPmkpiSmsCommonDTO.getCompNo());
        	query.append("									))					");
        }
        //설비유형
        if(!"".equals(kacPmkpiSmsCommonDTO.getFilterEqCtgTypeId())||!"".equals(kacPmkpiSmsCommonDTO.getFilterEqCtgTypeDesc())){
        	query.append("AND y.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getSysCdQuery("eqctg_type", kacPmkpiSmsCommonDTO.getFilterEqCtgTypeId(), kacPmkpiSmsCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", kacPmkpiSmsCommonDTO.getCompNo(), user.getLangId());
            query.append("									))					");
        }
        query.getWkCtrLevelQuery("y.wkctr_id", kacPmkpiSmsCommonDTO.getFilterWkCtrId(), kacPmkpiSmsCommonDTO.getFilterWkCtrDesc(), user.getCompNo());
        
        return query.toString();
    }
    
    
    
}