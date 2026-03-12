package enhance.dymos.makpi.mabmactlist.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.dymos.makpi.mabmactlist.dao.MaBmActListDAO;
import enhance.dymos.makpi.mabmactlist.dto.MaBmActListDTO;

/**
 * 고장조치작업DAO
 * @author  kim21017
 * @version $Id: MaBmActListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maBmActListDAOTarget"
 * @spring.txbn id="maBmActListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBmActListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaBmActListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaBmActListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmActListDTO
     * @return List
     */
    public List findBmActList(MaBmActListDTO maBmActListDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String lang = user.getLangId();
        
        query.append("SELECT                   	                                                        ");
        query.getDate("a.end_date", "startDate");
        query.append("		,STUFF((SELECT ',' + cc.description											");
        query.append("			FROM TAWOEQUIP aa, TAEQUIPMENT bb, TAEQLOC cc							");
        query.append("			WHERE aa.comp_no = bb.comp_no											");
        query.append("				AND aa.equip_id = bb.equip_id										");
        query.append("				AND bb.eqloc_id = cc.eqloc_id										");
        query.append("				AND aa.wkor_id = a.wkor_id											");
        query.append("				AND aa.comp_no = a.comp_no											");
        query.append("			FOR XML PATH('')), 1, 1, '') AS lineDesc								");
        query.append("		,STUFF((SELECT ',' + cc.description											");
        query.append("			FROM TAWOEQUIP aa, TAEQUIPMENT bb, TAEQCTG cc							");
        query.append("			WHERE aa.comp_no = bb.comp_no											");
        query.append("				AND aa.equip_id = bb.equip_id										");
        query.append("				AND bb.eqctg_id = cc.eqctg_id										");
        query.append("				AND aa.wkor_id = a.wkor_id											");
        query.append("				AND aa.comp_no = a.comp_no											");
        query.append("			FOR XML PATH('')), 1, 1, '') AS ctgDesc									");
        query.append("		,STUFF((SELECT ',' + bb.description											");
        query.append("			FROM TAWOEQUIP aa, TAEQUIPMENT bb										");
        query.append("			WHERE aa.comp_no = bb.comp_no											");
        query.append("				AND aa.equip_id = bb.equip_id										");
        query.append("				AND aa.wkor_id = a.wkor_id											");
        query.append("				AND aa.comp_no = a.comp_no											");
        query.append("			FOR XML PATH('')), 1, 1, '') AS equipDesc								");
        query.append("        ,a.perform perform														");
        query.append("        ,(SELECT aa.emp_name FROM TAEMP aa WHERE aa.comp_no = a.comp_no AND aa.emp_id = a.emp_id) AS empDesc										");
        query.append("        ,SUBSTRING(a.eqdn_end_time,1,2)+':'+SUBSTRING(a.eqdn_end_time,3,2)+':00'+ CASE a.eqdn_end_time WHEN '' THEN '' ELSE ' ~ ' END											");
        query.append("                +SUBSTRING(a.eqdn_end_time,1,2)+':'+SUBSTRING(a.eqdn_end_time,3,2)+':00' AS bmTime																");
        query.append("        ,a.eqdn_work_time AS workTime																												");
        query.append("        ,(SELECT 																																	");
        query.append("       			(select b.key_name																												");
        query.append("            			from talang b																												");
        query.append("            			where  b.lang = '"+lang+"'																									");
        query.append("            			and aa.key_type = b.key_type																								");
        query.append("            			and aa.key_no = b.key_no)	description																						");
        query.append("			FROM TAFAILURE aa WHERE  aa.comp_no = a.comp_no AND aa.fail_type = 'CA' AND aa.failure_id= a.ca_cd) AS caCd								");
        query.append("        ,(SELECT 																																	");
        query.append("       			(select b.key_name																												");
        query.append("            			from talang b																												");
        query.append("            			where  b.lang = '"+lang+"'																									");
        query.append("            			and aa.key_type = b.key_type																								");
        query.append("            			and aa.key_no = b.key_no)	description																						");
        query.append("			FROM TAFAILURE aa WHERE  aa.comp_no = a.comp_no AND aa.fail_type = 'RE' AND aa.failure_id= a.re_cd) AS reCd								");
        query.append("from (																			");
        query.append("            SELECT x.comp_no 														");
        query.append("                        ,x.end_date 												");
        query.append("                        ,x.wkor_id 												");
        query.append("                        ,x.perform 												");
        query.append("                        ,x.emp_id 												");
        query.append("                        ,y.eqdn_start_time 										");
        query.append("                        ,y.eqdn_end_time 											");
        query.append("                        ,y.eqdn_work_time 										");
        query.append("                        ,y.ca_cd 													");
        query.append("                        ,y.re_cd													");
        query.append("            FROM TAWORKORDER x LEFT OUTER JOIN TAWOFAIL y							");
        query.append("                  ON x.comp_no = y.comp_no										");
        query.append("                 AND x.wkor_id = y.wkor_id										");
        query.append("            WHERE 1=1																");
        query.append("                  and x.wo_status = 'C'											");
        query.getDeptLevelQuery("x.dept_id", maBmActListDTO.getFilterDeptId(), maBmActListDTO.getFilterDeptDesc(), maBmActListDTO.getCompNo());
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.emp_id AND a.comp_no='"+maBmActListDTO.getCompNo()+"')", 
        		maBmActListDTO.getFilterEmpId(), maBmActListDTO.getFilterEmpDesc());
        query.getAndDateQuery("x.end_date", maBmActListDTO.getFilterStartDate(), maBmActListDTO.getFilterEndDate());
        //위치
        if(!"".equals(maBmActListDTO.getFilterEqLocId())||!"".equals(maBmActListDTO.getFilterEqLocDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqLocLevelQuery("eqloc_id", maBmActListDTO.getFilterEqLocId(), maBmActListDTO.getFilterEqLocDesc(), maBmActListDTO.getCompNo());
            query.append("									))					");
        }
        //종류
        if(!"".equals(maBmActListDTO.getFilterEqCtgId())||!"".equals(maBmActListDTO.getFilterEqCtgDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getEqCtgLevelQuery("eqctg_id", maBmActListDTO.getFilterEqCtgId(), maBmActListDTO.getFilterEqCtgDesc(), maBmActListDTO.getCompNo());
            query.append("									))					");
        }
      //관리자(정)
        if(!"".equals(maBmActListDTO.getFilterMainMngId())||!"".equals(maBmActListDTO.getFilterMainMngName())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("main_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = main_mng_id AND aa.comp_no='"+maBmActListDTO.getCompNo()+"')", 
            		maBmActListDTO.getFilterMainMngId(), maBmActListDTO.getFilterMainMngName());
            query.append("									))					");
        }
        //관리자(부)
        if(!"".equals(maBmActListDTO.getFilterSubMngId())||!"".equals(maBmActListDTO.getFilterSubMngName())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("sub_mng_id", "(SELECT aa.emp_name FROM  TAEMP aa WHERE aa.emp_id = sub_mng_id AND aa.comp_no='"+maBmActListDTO.getCompNo()+"')", 
            		maBmActListDTO.getFilterSubMngId(), maBmActListDTO.getFilterSubMngName());
        	query.append("									))					");
        }
        //법정설비
        if(!"".equals(maBmActListDTO.getFilterIsLawEq())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getLikeQuery("is_law_eq", maBmActListDTO.getFilterIsLawEq());
            query.append("									))					");
        }
        //설비
        if(!"".equals(maBmActListDTO.getFilterEquipId())||!"".equals(maBmActListDTO.getFilterEquipDesc())){
        	query.append("AND x.wkor_id IN (SELECT wkor_id FROM TAWOEQUIP 		");
        	query.append("				WHERE equip_id IN (SELECT equip_id		");
        	query.append("									FROM TAEQUIPMENT	");
        	query.append("									WHERE 1=1			");
        	query.getCodeLikeQuery("equip_id", 
        			"description+item_no", maBmActListDTO.getFilterEquipId(), maBmActListDTO.getFilterEquipDesc());
            query.append("									))					");
        }
    	query.append("    )  a													");
        query.append("where 1=1													");
        query.append("ORDER BY a.end_date										");

        
        return getJdbcTemplate().queryForList(query.toString());
    }
}