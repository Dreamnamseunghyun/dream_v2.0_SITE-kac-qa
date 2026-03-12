package enhance.dymos.makpi.mawotopfive.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.dymos.makpi.mawotopfive.dao.MaWoTopFiveListDAO;
import enhance.dymos.makpi.mawotopfive.dto.MaWoTopFiveCommonDTO;

/**
 * top5 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoTopFiveListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoTopFiveListDAOTarget"
 * @spring.txbn id="maWoTopFiveListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoTopFiveListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoTopFiveListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoTopFiveListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoTopFiveCommonDTO
     * @return List
     */
    public List findWoTopFiveList(MaWoTopFiveCommonDTO maWoTopFiveCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoTopFiveCommonDTO.getCompNo();
        query.append("SELECT * FROM (																");
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("    SELECT a.equip_id,                                                        ");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.eqctg_type                                                       ");
        query.append("     FROM  TAWOEQUIP a, TAEQUIPMENT b                                         ");
        query.append("     WHERE a.comp_no = b.comp_no                                              ");
        query.append("       AND a.equip_id = b.equip_id   )                                        ");
        query.append("SELECT																		");
        query.append("		''															seqNo,		");
        query.append("		''															isDelCheck,	");
        query.append("      x.wkor_id                                                   id,         ");
        query.append("		x.wkor_id													wkOrId,		");
        query.append("		x.wo_no 													woNo,		");
        query.append("		x.description 												wkOrDesc,	");
        query.getDate("x.wkor_date", "startDate,");
        query.append("        (SELECT TO_CHAR(WM_CONCAT(DECODE(a.eqctg_type,'MD','('||a.old_eq_no||')'||a.description,a.description)))                                      ");
        query.append("            FROM eqipInfo a                                                   ");
        query.append("            WHERE a.wkor_id = x.wkor_id                                       ");
        query.append("                AND a.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY a.comp_no, a.wkor_id    )             AS equipDesc,      ");
        query.append("        (SELECT TO_CHAR(WM_CONCAT(a.item_no))                                 ");
        query.append("            FROM eqipInfo a                                                   ");
        query.append("            WHERE a.wkor_id = x.wkor_id                                       ");
        query.append("                AND a.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY a.comp_no, a.wkor_id    )         AS equipNo,            ");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		 (SELECT description													");
        query.append("		  FROM TAWKCTR															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("		  AND wkctr_id = x.wkctr_id) 								wkCtrDesc,	");
        query.append("		SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		to_char(to_date(x.start_time,'hh24mi'),'hh24:mi')			startTime,	");
        query.append("		to_char(to_date(x.end_time,'hh24mi'),'hh24:mi')				endTime,	");
        query.append("		(SELECT a.lndn_start_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) prodStartTime,							");
        query.append("		(SELECT a.lndn_end_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.wkor_id = x.wkor_id) prodEndTime,								");
        query.append("		(SELECT a.lndn_work_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) lndnTime,								");
        query.append("		SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.wo_status												woStatus,		");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 									empDesc,	");
        query.append("        (SELECT TO_CHAR(WM_CONCAT(c.emp_name))                                ");
        query.append("            FROM eqipInfo b, TAEMP c                                          ");
        query.append("            WHERE b.comp_no = c.comp_no                                       ");
        query.append("                AND b.sub_mng_id = c.emp_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY b.comp_no, b.wkor_id    )                 AS subMng,     ");
        query.append("        (SELECT TO_CHAR(WM_CONCAT(c.description))                             ");
        query.append("            FROM eqipInfo b, TAEQCTG c                                        ");
        query.append("            WHERE b.comp_no = c.comp_no                                       ");
        query.append("                AND b.equip_id = b.equip_id                                   ");
        query.append("                AND b.eqctg_id = c.eqctg_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY b.comp_no, b.wkor_id    )             AS eqCtgDesc,      ");
        query.append("		x.perform 													perform,	");
        query.append("		SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");
        query.append(this.getWhere(maWoTopFiveCommonDTO,user));
        query.append("ORDER BY x.work_time desc														");
        query.append(") WHERE ROWNUM <6																");
        return getJdbcTemplate().queryForList(query.toString());        
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaWoTopFiveListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoTopFiveCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaWoTopFiveCommonDTO maWoTopFiveCommonDTO, User user)
    {        
    	String lang = user.getLangId();
    	
        QueryBuffer query = new QueryBuffer();
        String startDate = maWoTopFiveCommonDTO.getFilterStartDate();
        String endDate = maWoTopFiveCommonDTO.getFilterEndDate();
        String compNo  =maWoTopFiveCommonDTO.getCompNo();
      //상태
        query.getStringEqualQuery("x.wo_status", "C");
        
        //작업일자
        query.getAndDateQuery("x.wkor_date", startDate, endDate);
    	//작업종류
    	query.getSysCdQuery("x.wo_type", maWoTopFiveCommonDTO.getFilterWoTypeId(), maWoTopFiveCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", compNo,user.getLangId());
      //작업형태
    	query.getSysCdQuery("x.pm_type", maWoTopFiveCommonDTO.getFilterPmTypeId(), maWoTopFiveCommonDTO.getFilterPmTypeDesc(), "x.wo_type||'_TYPE'", compNo,user.getLangId());
    	//shift
    	query.getSysCdQuery("x.shift_type", maWoTopFiveCommonDTO.getFilterShiftId(), maWoTopFiveCommonDTO.getFilterShiftDesc(), "SHIFT_TYPE'", compNo,user.getLangId());
        //위치
        if(!"".equals(maWoTopFiveCommonDTO.getFilterEqLocId())||!"".equals(maWoTopFiveCommonDTO.getFilterEqLocDesc())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqLocLevelQuery("b.eqloc_id", maWoTopFiveCommonDTO.getFilterEqLocId(), maWoTopFiveCommonDTO.getFilterEqLocDesc(), compNo);
            query.append("					)										");
        }
        
        return query.toString();
    }
}