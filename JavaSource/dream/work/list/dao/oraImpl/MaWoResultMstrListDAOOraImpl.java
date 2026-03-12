package dream.work.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.list.dao.MaWoResultMstrListDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;

/**
 * 작업결과 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoResultMstrListDAOTarget"
 * @spring.txbn id="maWoResultMstrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoResultMstrListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoResultMstrListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return List
     */
    public List findWoResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoResultMstrCommonDTO.getCompNo();
        
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("    SELECT a.equip_id,                                                        ");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.emg_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"') emgGradeDesc,	");
        query.append("           b.eq_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') eqGradeDesc,	");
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
        query.append("		x.wkor_date 												startDate,	");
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
        query.append("		SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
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
        query.append("                AND b.eqctg_id = c.eqctg_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY b.comp_no, b.wkor_id    )             AS eqCtgDesc,      ");
        query.append("		SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param,");
        query.append("       (SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id = (SELECT z1.eqasmb_id FROM TAWOFAIL z1 WHERE x.wkor_id=z1.wkor_id)) eqAsmbDesc                                        		");
        query.append(",(SELECT                                                                                                                                      		");
        query.append("                   (SELECT b.key_name                                                                                                                		");
        query.append("                        FROM talang b                                                                                                                		");
        query.append("                        WHERE  b.lang = 'ko'                                                                                             		");
        query.append("                        AND aa.key_type = b.key_type                                                                                                		");
        query.append("                        AND aa.key_no = b.key_no)    description                                                                                        		");
        query.append("            FROM TAFAILURE aa WHERE aa.comp_no = x.comp_no AND aa.fail_type = 'CA' AND aa.failure_id = (SELECT y.ca_cd FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id)) caCd     		");
        query.append(",(SELECT y.ca_desc FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id)caDesc   		");
        query.append(",(SELECT                                                                                                                                      		");
        query.append("                   (SELECT b.key_name                                                                                                                		");
        query.append("                        FROM talang b                                                                                                                		");
        query.append("                        WHERE  b.lang = 'ko'                                                                                             		");
        query.append("                        AND aa.key_type = b.key_type                                                                                                		");
        query.append("                        AND aa.key_no = b.key_no)    description                                                                                        		");
        query.append("            FROM TAFAILURE aa WHERE aa.comp_no = x.comp_no AND aa.fail_type = 'RE' AND aa.failure_id = (SELECT y.re_cd FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id)) reCd     		");
        query.append(",(SELECT y.re_desc FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id)reDesc     		");
        query.append(",(SELECT 		");
        query.append("     ( SELECT                             		");
        query.append("      x1.description            		");
        query.append("FROM  TACDUSRD x1  , TACDUSRM  y1  		");
        query.append("WHERE x1.cdusrm_id = y1.cdusrm_id  		");
        query.append("  AND  x1.comp_no = x.comp_no		");
        query.append("  AND  y1.dir_type = 'CALIB_CORP'		");
        query.append("  AND x1.cdusrd_no = y.calib_corp) FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no)calibCorp		");
        query.append("  ,(SELECT y.calib_env FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no)calibEnv		");
        query.append(",SFACODE_TO_DESC((SELECT y.calib_result_status FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no),'CALIB_RSLT_STATUS','SYS','','"+user.getLangId()+"') calibResult		");
        query.append(",SFACODE_TO_DESC((SELECT y.calib_type FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no),'CALIB_TYPE','SYS','','"+user.getLangId()+"') calibType		");

        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
//        query.append("ORDER by x.wo_no																");
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
    
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return List
     */
    public List findWoBmResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoResultMstrCommonDTO.getCompNo();
        
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("    SELECT a.equip_id,                                                        ");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.emg_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"') emgGradeDesc,	");
        query.append("           b.eq_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') eqGradeDesc,	");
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
        query.append("		x.wkor_date 												startDate,	");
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
        query.append("		SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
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
        query.append("                AND b.eqctg_id = c.eqctg_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY b.comp_no, b.wkor_id    )             AS eqCtgDesc,      ");
        query.append("		SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param,");
        query.append("      (SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id = (SELECT eqasmb_id FROM TAWOFAIL z WHERE z.wkor_id=x.wkor_id)) eqAsmbDesc,                                        		");
        query.append("      (SELECT (SELECT z1.description FROM TAFAILURE z1 WHERE ca_cd=z1.failure_id AND fail_type='CA' AND key_type='FAILCODE') FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id ) caCd,		");
        query.append("      (SELECT ca_desc FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id ) caDesc,		");
        query.append("      (SELECT (SELECT z1.description FROM TAFAILURE z1 WHERE ca_cd=z1.failure_id AND fail_type='RE' AND key_type='FAILCODE') FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id ) reCd,		");
        query.append("      (SELECT re_desc FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id ) reDesc		");        
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");
        query.append("  AND  x.wo_type='BM'															");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
//        query.append("ORDER by x.wo_no																");
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return List
     */
    public List findWoCmResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoResultMstrCommonDTO.getCompNo();
        
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("    SELECT a.equip_id,                                                        ");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.emg_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"') emgGradeDesc,	");
        query.append("           b.eq_grade,                                                        ");
        query.append("		     SFACODE_TO_DESC(b.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') eqGradeDesc,	");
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
        query.append("		x.wkor_date 												startDate,	");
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
        query.append("		SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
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
        query.append("                AND b.eqctg_id = c.eqctg_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY b.comp_no, b.wkor_id    )             AS eqCtgDesc,      ");
        query.append("		SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");
        query.append("  AND  x.wo_type='CM'															");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
//        query.append("ORDER by x.wo_no																");
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return List
     */
    public List findWoPmwResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoResultMstrCommonDTO.getCompNo();
        
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("    SELECT a.equip_id,                                                        ");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.emg_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"') emgGradeDesc,	");
        query.append("           b.eq_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') eqGradeDesc,	");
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
        query.append("		x.wkor_date 												startDate,	");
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
        query.append("		SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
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
        query.append("                AND b.eqctg_id = c.eqctg_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY b.comp_no, b.wkor_id    )             AS eqCtgDesc,      ");
        query.append("		SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");
        query.append("  AND  x.wo_type='PMW'															");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
//        query.append("ORDER by x.wo_no																");
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
    
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return List
     */
    public List findWoPmcResultMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoResultMstrCommonDTO.getCompNo();
        
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("    SELECT a.equip_id,                                                        ");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.emg_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"') emgGradeDesc,	");
        query.append("           b.eq_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') eqGradeDesc,	");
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
        query.append("		x.wkor_date 												startDate,	");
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
        query.append("		SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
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
        query.append("                AND b.eqctg_id = c.eqctg_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY b.comp_no, b.wkor_id    )             AS eqCtgDesc,      ");
        query.append("		SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param,");
        query.append("      (SELECT                             		");
        query.append("      x1.description            		");
        query.append("FROM  TACDUSRD x1  , TACDUSRM  y  		");
        query.append("WHERE x1.cdusrm_id = y.cdusrm_id  		");
        query.append("AND x1.cdusrd_id = (SELECT y1.calib_corp FROM TAWOCALIB y1 WHERE x.wkor_id=y1.wkor_id AND x1.comp_no = y1.comp_no)		");
        query.append("  AND  x1.comp_no = x.comp_no		");
        query.append("  AND  y.dir_type = 'CALIB_CORP')calibCorp,		");
        query.append("  (SELECT z.calib_env FROM tawocalib z WHERE x.wkor_id=z.wkor_id AND x.comp_no=z.comp_no)calibEnv,		");
        query.append("  (SELECT SFACODE_TO_DESC(z.calib_result_status ,'CALIB_RSLT_STATUS','SYS','','"+user.getLangId()+"') FROM tawocalib z WHERE x.wkor_id=z.wkor_id AND x.comp_no=z.comp_no)calResStat,		");
        query.append("  (SELECT SFACODE_TO_DESC(z.calib_type ,'CALIB_TYPE','SYS','','"+user.getLangId()+"') FROM tawocalib z WHERE x.wkor_id=z.wkor_id AND x.comp_no=z.comp_no)calibType		");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
//        query.append("ORDER by x.wo_no																");
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
    public List findWoResultPmiMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoResultMstrCommonDTO.getCompNo();
        
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("    SELECT a.equip_id,                                                        ");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.emg_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"') emgGradeDesc,	");
        query.append("           b.eq_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') eqGradeDesc,	");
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
        query.append("		x.wkor_date 												startDate,	");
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
        query.append("		SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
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
        query.append("                AND b.eqctg_id = c.eqctg_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY b.comp_no, b.wkor_id    )             AS eqCtgDesc,      ");
        query.append("		SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
//        query.append("ORDER by x.wo_no																");
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
   
    public List findWoResultTrMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoResultMstrCommonDTO.getCompNo();
        
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("    SELECT a.equip_id,                                                        ");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.emg_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"') emgGradeDesc,	");
        query.append("           b.eq_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') eqGradeDesc,	");
        query.append("           b.eqctg_type                                                       ");
        query.append("     FROM  TAWOEQUIP a, TAEQUIPMENT b                                         ");
        query.append("     WHERE a.comp_no = b.comp_no                                              ");
        query.append("       AND a.equip_id = b.equip_id   )                                        ");
        query.append("SELECT                                                                        ");
        query.append("      ''                                                          seqNo,      ");
        query.append("      ''                                                          isDelCheck, ");
        query.append("      x.wkor_id                                                   id,         ");
        query.append("      x.wkor_id                                                   wkOrId,     ");
        query.append("      x.wo_no                                                     woNo,       ");
        query.append("      x.description                                               wkOrDesc,   ");
        query.append("      x.wkor_date                                                 startDate,  ");
        query.append("        (SELECT TO_CHAR(WM_CONCAT(DECODE(a.eqctg_type,'MD','('||a.old_eq_no||')'||a.description,a.description)))  ");
        query.append("            FROM eqipInfo a                                                   ");
        query.append("            WHERE a.wkor_id = x.wkor_id                                       ");
        query.append("                AND a.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY a.comp_no, a.wkor_id    )             AS equipDesc,      ");
        query.append("        (SELECT TO_CHAR(WM_CONCAT(a.item_no))                                 ");
        query.append("            FROM eqipInfo a                                                   ");
        query.append("            WHERE a.wkor_id = x.wkor_id                                       ");
        query.append("                AND a.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY a.comp_no, a.wkor_id    )         AS equipNo,            ");
        query.append("      (SELECT description                                                     ");
        query.append("         FROM TADEPT                                                          ");
        query.append("        WHERE comp_no = x.comp_no                                             ");
        query.append("          AND dept_id = x.dept_id)                                deptDesc,   ");
        query.append("       (SELECT description                                                    ");
        query.append("        FROM TAWKCTR                                                          ");
        query.append("        WHERE comp_no = x.comp_no                                             ");
        query.append("        AND wkctr_id = x.wkctr_id)                                wkCtrDesc,  ");
        query.append("      SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"')          shiftDesc,  ");
        query.append("      SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"')                woTypeDesc, ");
        query.append("      SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"')       pmTypeDesc, ");
        query.append("      x.work_time                                                 workTime,   ");
        query.append("      to_char(to_date(x.start_time,'hh24mi'),'hh24:mi')           startTime,  ");
        query.append("      to_char(to_date(x.end_time,'hh24mi'),'hh24:mi')             endTime,    ");
        query.append("      (SELECT a.lndn_start_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no   ");
        query.append("          AND a.wkor_id = x.wkor_id) prodStartTime,                           ");
        query.append("      (SELECT a.lndn_end_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no     ");
        query.append("          AND a.wkor_id = x.wkor_id) prodEndTime,                             ");
        query.append("      (SELECT a.lndn_work_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no    ");
        query.append("          AND a.wkor_id = x.wkor_id) lndnTime,                                ");
        query.append("      SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')            woStatusDesc,   ");
        query.append("      x.wo_status                                             woStatus,       ");
        query.append("      (SELECT emp_name                                                        ");
        query.append("         FROM TAEMP                                                           ");
        query.append("        WHERE comp_no = x.comp_no                                             ");
        query.append("          AND emp_id = x.emp_id)                                  empDesc,    ");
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
        query.append("                AND b.eqctg_id = c.eqctg_id                                   ");
        query.append("                AND b.wkor_id = x.wkor_id                                     ");
        query.append("                AND b.comp_no = x.comp_no                                     ");
        query.append("            GROUP BY b.comp_no, b.wkor_id    )             AS eqCtgDesc,      ");
        query.append("      SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,      ");
        query.append("      SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc, "); 
        query.append("      x.perform                                                   perform,    ");
        query.append("      x.wo_type                                                   woType,     "); 
        query.append("      x.pm_type                                                   pmType,     "); 
        query.append("      x.wo_gen_type                                               woGenType,  "); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param");
        query.append("FROM TAWORKORDER x                                                             ");
        query.append("WHERE 1=1                                                                      ");
        query.append("      AND  x.comp_no = '"+compNo+"'                                            ");
        //작업종류
        query.append("      AND  x.wo_type='TR'                                                        ");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
//        query.append("ORDER by x.wo_no                                                                ");
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteWoResultMstr(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
		
    	query.append("DELETE FROM TAWORKORDER			");
    	query.append("WHERE wkor_id	 = '"+id+"'			");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoFail(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAWOFAIL				");
    	query.append("WHERE wkor_id		= '"+id+"'		");
    	query.append("  AND comp_no		= '"+compNo+"'	");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoCraft(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAWOCRAFT				");
    	query.append("WHERE wkor_id		= '"+id+"'		");
    	query.append("  AND comp_no		= '"+compNo+"'	");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoParts(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAWOPARTS				");
    	query.append("WHERE wkor_id		= '"+id+"'		");
    	query.append("  AND comp_no		= '"+compNo+"'	");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoPoint(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAWOPOINT				");
    	query.append("WHERE wkor_id		= '"+id+"'		");
    	query.append("  AND comp_no		= '"+compNo+"'	");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoEquip(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAWOEQUIP				");
    	query.append("WHERE wkor_id		= '"+id+"'		");
    	query.append("  AND comp_no		= '"+compNo+"'	");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    /**
     * 리포트 바디
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public List findReportWoList(String id, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO ) {

		QueryBuffer query = new QueryBuffer();
		String lang = maWoResultMstrCommonDTO.getUserLang();

        query.append("SELECT																	");
        query.append("		x.wo_no woNo														");
        query.append("		,(SELECT description												");
        query.append("			FROM TADEPT														");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND dept_id = x.dept_id) deptDesc								");
        query.append("		,(SELECT emp_name													");
        query.append("			FROM TAEMP														");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND emp_id = x.emp_id) empdesc								");
        query.append("		,TO_CHAR(TO_DATE(x.start_date,'yyyymmdd'),'yyyy-mm-dd')||' '||		");
        query.append("			TO_CHAR(TO_DATE(x.start_time,'HH24MISS'),'HH24:MI')||' ~ '||	");
        query.append("			TO_CHAR(TO_DATE(x.end_date,'yyyymmdd'),'yyyy-mm-dd')||' '||		");
        query.append("			TO_CHAR(TO_DATE(x.end_time,'HH24MISS'),'HH24:MI') woDate		");
        query.append("		,x.work_time workTime												");
        query.append("		,x.description woDesc												");
        query.append("		,(SELECT LISTAGG(b.description, ', ') WITHIN GROUP (ORDER BY b.description)							");
        query.append("			FROM TAWOEQUIP a, TAEQUIPMENT b									");
        query.append("			WHERE a.comp_no = b.comp_no										");
        query.append("				AND a.equip_id = b.equip_id									");
        query.append("				AND a.wkor_id = x.wkor_id									");
        query.append("				AND a.comp_no = x.comp_no									");
        query.append("			GROUP By a.comp_no, a.wkor_id	) 					AS eqDesc	");
        query.append("		,(SELECT full_desc													");
        query.append("			FROM TAEQLOC													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("				AND eqloc_id = x.eqloc_id	) 				AS eqLocDesc	");
        query.append("		,SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+lang+"') woTypeDesc				");
        query.append("		,SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+lang+"') pmTypeDesc	");
        query.append("		,(SELECT (SELECT (select b.key_name									");
        query.append("            			from talang b										");
        query.append("            			where  b.lang = '"+lang+"'							");
        query.append("            			and aa.key_type = b.key_type						");
        query.append("            			and aa.key_no = b.key_no)	description				");
        query.append("					FROM TAFAILURE aa										");
        query.append("					WHERE aa.comp_no = x.comp_no							");
        query.append("					  AND aa.failure_id = ca_cd 							");
        query.append("					  AND aa.fail_type='CA')								");
        query.append("			FROM TAWOFAIL													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND wkor_id = x.wkor_id) caCdDesc								");
        query.append("		,(SELECT (SELECT (select b.key_name									");
        query.append("            			from talang b										");
        query.append("            			where  b.lang = '"+lang+"'							");
        query.append("            			and aa.key_type = b.key_type						");
        query.append("            			and aa.key_no = b.key_no)	description				");
        query.append("					FROM TAFAILURE aa										");
        query.append("					WHERE aa.comp_no = x.comp_no							");
        query.append("					  AND aa.failure_id = re_cd								");
        query.append("					  AND aa.fail_type='RE')								");
        query.append("			FROM TAWOFAIL													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND wkor_id = x.wkor_id) reCdDesc								");
        query.append("		,x.perform perform													");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woResultReport' AND key_type='LABEL') woResultReport		");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woDate' AND key_type='LABEL') workDate						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woEquip' AND key_type='LABEL') woEquip						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') costTime					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkPoint' AND key_type='LABEL') checkPoint				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woName' AND key_type='LABEL') woName						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqLocName' AND key_type='LABEL') equipLoc					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woType' AND key_type='LABEL') woType						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woRemark' AND key_type='LABEL') woRemark					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woCraft' AND key_type='LABEL') workCraft					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='insertPart' AND key_type='LABEL') insertPart				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='dept' AND key_type='LABEL') dept							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='reason' AND key_type='LABEL') reason						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPoint' AND key_type='LABEL') pmPoint						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='empNumber' AND key_type='LABEL') empNumber					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='name' AND key_type='LABEL') empName							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') costTime2					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') remark						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='startDate' AND key_type='LABEL') startDate					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='endDate' AND key_type='LABEL') endDate						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNo' AND key_type='LABEL') partNumber					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') partNameSize			");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='useQty' AND key_type='LABEL') useQty						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='seqNo' AND key_type='LABEL') seqNo							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asmbInspect' AND key_type='LABEL') asmbInspect				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkMethod' AND key_type='LABEL') checkMethod				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='fitBasis' AND key_type='LABEL') fitBasis					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkType' AND key_type='LABEL') checkType					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPointRsltStatus' AND key_type='LABEL') pmPointRsltStatus	");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkValUom' AND key_type='LABEL') checkValUom				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='resultVal' AND key_type='LABEL') resultVal					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') equipNo						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') equipName					");
        query.append("FROM TAWORKORDER x														");
        query.append("WHERE x.comp_no = '"+maWoResultMstrCommonDTO.getCompNo()+"'				");
        query.append("  AND x.wkor_id = "+id+"													");

		return getJdbcTemplate().queryForList(query.toString());
	}

    /**
     * 리포트 작업자
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public List findReportWoCraftList(String id, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO ) {

		QueryBuffer query = new QueryBuffer();

        query.append("SELECT																		");
        query.append("		(SELECT emp_no															");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) craftEmpNo									");
        query.append("		,(SELECT emp_name														");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) craftEmpDesc								");
        query.append("		,TO_CHAR(TO_DATE(x.start_date,'yyyymmdd'),'yyyy-mm-dd')||' '||			");
        query.append("			TO_CHAR(TO_DATE(x.start_time,'HH24MISS'),'HH24:MI') craftStartDate	");
        query.append("		,TO_CHAR(TO_DATE(x.end_date,'yyyymmdd'),'yyyy-mm-dd')||' '||			");
        query.append("			TO_CHAR(TO_DATE(x.end_time,'HH24MISS'),'HH24:MI') craftEndDate		");
        query.append("		,TO_CHAR(x.work_time) craftWorkTime										");
        query.append("		,x.remark craftRemark													");
        query.append("FROM TAWOCRAFT x																");
        query.append("WHERE x.comp_no = '"+maWoResultMstrCommonDTO.getCompNo()+"'					");
        query.append("  AND x.wkor_id = "+id+"														");
        query.append("UNION ALL																		");
        query.append("SELECT '','','','','','' FROM DUAL											");

		return getJdbcTemplate().queryForList(query.toString());
	}

    /**
     * 리포트 투입부품
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public List findReportWoPartList(String id, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO ) {

		QueryBuffer query = new QueryBuffer();

        query.append("SELECT														");
        query.append("		y.part_no partNo										");
        query.append("		,y.description||', '||y.pt_size partDesc				");
        query.append("		,TO_CHAR(x.use_qty) partUseQty							");
        query.append("FROM TAWOPARTS x, TAPARTS y									");
        query.append("WHERE x.comp_no = y.comp_no									");
        query.append("  AND x.part_id = y.part_id									");
        query.append("  AND x.comp_no = '"+maWoResultMstrCommonDTO.getCompNo()+"'	");
        query.append("  AND x.wkor_id = "+id+"										");
        query.append("UNION ALL														");
        query.append("SELECT '','','' FROM DUAL										");

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * 리포트 검사항목
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public List findReportWoPointList(String id, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO ) {

		QueryBuffer query = new QueryBuffer();
		String lang = maWoResultMstrCommonDTO.getUserLang();

        query.append("SELECT TO_CHAR(y.step_num) AS POSEQNO,											");
        query.append("		(SELECT description															");
        query.append("		  FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND eqasmb_id = y.eqasmb_id)||'/'||										");
        query.append("		y.check_point AS POCHECKPOINT,												");
        query.append("		y.check_method||'/'||y.fit_basis AS POFITBASIS,								");
        query.append("		SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+lang+"') AS POCHECKTYPE,		");
        query.append("		y.check_min||'/'||y.check_basis_val||'/'||y.check_max||'('||y.uom||')' AS POUOM,			");
        query.append("		DECODE(z.wo_status,'C',														");
        query.append("		SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+lang+"'),	");
        query.append("		'')||'' AS POSTATUS,														");
        query.append("		DECODE(z.wo_status,'C', x.result_value ,'')||'' AS POVALUE					");
        query.append("FROM TAWOPOINT x, TAPMPOINT y, TAWORKORDER z										");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("AND x.comp_no = z.comp_no															");
        query.append("AND x.wkor_id = z.wkor_id															");
        query.append("	AND x.pm_point_id = y.pm_point_id												");
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", maWoResultMstrCommonDTO.getCompNo());
        query.append("UNION ALL																			");
        query.append("SELECT '','','','','','','' FROM DUAL												");

		return getJdbcTemplate().queryForList(query.toString());
	}
    /**
     * 리포트 작업설비항목
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public List findReportWoEqList(String id, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO ) {

		QueryBuffer query = new QueryBuffer();

		query.append("SELECT (SELECT item_no 								");
        query.append("			FROM TAEQUIPMENT 							");
        query.append("			WHERE comp_no = x.comp_no					");
        query.append("			AND   equip_id = x.equip_id )  itemNumber	");
        query.append("		,(SELECT description 							");
        query.append("			FROM TAEQUIPMENT 							");
        query.append("			WHERE comp_no = x.comp_no					");
        query.append("			AND   equip_id = x.equip_id )  itemDesc		");
        query.append("FROM TAWOEQUIP x										");
        query.append("WHERE 1=1												");
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", maWoResultMstrCommonDTO.getCompNo());

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * 리포트 작업필수검사항목
     * @author kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public List findReportWoStPointList(String id, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO ) {

		QueryBuffer query = new QueryBuffer();
		String lang = maWoResultMstrCommonDTO.getUserLang();

		query.append("SELECT TO_CHAR(y.step_num) AS STSEQNO,											");
        query.append("		(SELECT description															");
        query.append("		  FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND eqasmb_id = y.eqasmb_id)||'/'||										");
        query.append("		y.check_point AS STCHECKPOINT,												");
        query.append("		y.check_method||'/'||y.fit_basis AS STFITBASIS,								");
        query.append("		SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+lang+"') AS STCHECKTYPE,	");
        query.append("		y.check_min||'/'||y.check_basis_val||'/'||y.check_max||'('||y.uom||')' AS STUOM,		");
        query.append("		DECODE(z.wo_status,'C',														");
        query.append("		SFACODE_TO_DESC(x.st_point_rslt_status,'ST_POINT_RSLT_STATUS','SYS',x.comp_no,'"+lang+"'),	");
        query.append("		'')||'' AS STSTATUS,														");
        query.append("		DECODE(z.wo_status,'C', x.result_value ,'')||'' AS STVALUE					");
        query.append("FROM TAWOSTPOINT x, TASTWRKPOINT y, TAWORKORDER z									");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("AND x.comp_no = z.comp_no															");
        query.append("AND x.wkor_id = z.wkor_id															");
        query.append("	AND x.stwrk_point_id = y.stwrk_point_id											");
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", maWoResultMstrCommonDTO.getCompNo());
        query.append("UNION ALL																			");
        query.append("SELECT '','','','','','','' FROM DUAL												");

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {        
    	String lang = user.getLangId();
    	
        QueryBuffer query = new QueryBuffer();
        String startDate = maWoResultMstrCommonDTO.getFilterStartDate();
        String endDate = maWoResultMstrCommonDTO.getFilterEndDate();
        String compNo  =maWoResultMstrCommonDTO.getCompNo();
     // CommonDTO의 wkorId가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maWoResultMstrCommonDTO.getWkOrId()))
        {
            query.getAndQuery("x.wkor_id", maWoResultMstrCommonDTO.getWkOrId());
            return query.toString();
        }
        
        if(!"".equals(maWoResultMstrCommonDTO.getFilterEmgGradeDesc()) || !"".equals(maWoResultMstrCommonDTO.getFilterEqGradeDesc()))
        {
	        query.append("   AND EXISTS (SELECT 1						");
	        query.append("               FROM   eqipInfo a				");
	        query.append("               WHERE  a.wkor_id = x.wkor_id	");
	        query.getCodeLikeQuery("a.emg_grade", "a.emgGradeDesc", maWoResultMstrCommonDTO.getFilterEmgGrade(), maWoResultMstrCommonDTO.getFilterEmgGradeDesc());
	        query.getCodeLikeQuery("a.eq_grade", "a.eqGradeDesc", maWoResultMstrCommonDTO.getFilterEqGrade(), maWoResultMstrCommonDTO.getFilterEqGradeDesc());
	        query.append("              )      	                        ");
        }
        
      //작업번호
        query.getAndQuery("x.wo_no", maWoResultMstrCommonDTO.getFilterWoNo());
        //작업명
        query.getLikeQuery("x.description", maWoResultMstrCommonDTO.getFilterWkOrDesc());
        //법정설비
        if(!"".equals(maWoResultMstrCommonDTO.getFilterIsLawEq())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getAndQuery("b.is_law_eq", maWoResultMstrCommonDTO.getFilterIsLawEq());
            query.append("					)										");
        }
        //작업일자
        query.getAndDateQuery("x.wkor_date", startDate, endDate);
        //내/외자
        if(!"".equals(maWoResultMstrCommonDTO.getFilterPlfTypeId())||!"".equals(maWoResultMstrCommonDTO.getFilterPlfTypeDesc())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.plf_type", maWoResultMstrCommonDTO.getFilterPlfTypeId(), maWoResultMstrCommonDTO.getFilterPlfTypeDesc(), "PLF_TYPE", compNo,user.getLangId());
            query.append("					)										");
        }
    	//작업종류
    	query.getSysCdQuery("x.wo_type", maWoResultMstrCommonDTO.getFilterWoTypeId(), maWoResultMstrCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", compNo,user.getLangId());
        //작업형태
    	query.getSysCdQuery("x.pm_type", maWoResultMstrCommonDTO.getFilterPmTypeId(), maWoResultMstrCommonDTO.getFilterPmTypeDesc(), "x.wo_type||'_TYPE'", compNo,user.getLangId());
    	//shift
    	query.getSysCdQuery("x.shift_type", maWoResultMstrCommonDTO.getFilterShiftId(), maWoResultMstrCommonDTO.getFilterShiftDesc(), "SHIFT_TYPE", compNo,user.getLangId());
        //예방작업#
    	query.getAndQuery("(SELECT pm_no FROM TAPMLST where comp_no = '"+compNo+"' AND pm_id=x.pm_id)", maWoResultMstrCommonDTO.getFilterPmNo());
        //부서
        query.getDeptLevelQuery("x.dept_id", maWoResultMstrCommonDTO.getFilterDeptId(), maWoResultMstrCommonDTO.getFilterDeptDesc(), compNo);
        //설비
        if(!"".equals(maWoResultMstrCommonDTO.getFilterEquipId())||!"".equals(maWoResultMstrCommonDTO.getFilterEquipDesc())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.equip_id", "b.description", maWoResultMstrCommonDTO.getFilterEquipId(), maWoResultMstrCommonDTO.getFilterEquipDesc());
            query.append("					)										");
        }
        
        if(!"".equals(maWoResultMstrCommonDTO.getFilterEquipNo())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getStringEqualQuery("b.item_no", maWoResultMstrCommonDTO.getFilterEquipNo());
            query.append("					)										");
        }
        
        //제외하고....
        if(!"".equals(maWoResultMstrCommonDTO.getNotPmTypeId())){
            query.append("AND x.pm_type  NOT IN ('"+maWoResultMstrCommonDTO.getNotPmTypeId()+"') ");
        }
        
        //담당자
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.emp_id AND a.comp_no='"+compNo+"')", 
        		maWoResultMstrCommonDTO.getFilterEmpId(), maWoResultMstrCommonDTO.getFilterEmpDesc());
        
//        if(!"".equals(maWoResultMstrCommonDTO.getFilterEmpId())||!"".equals(maWoResultMstrCommonDTO.getFilterEmpDesc())){
//        	query.append(" AND x.emp_id in (select aa.emp_id from taemp aa where 1=1 ");
//        	query.getAndQuery("aa.comp_no", user.getCompNo());
//        	query.getAndQuery("aa.emp_no", maWoResultMstrCommonDTO.getFilterEmpId());
//        	query.append("                  )     ");
//        	
//        }
        
        //고장작업
        if(!"".equals(maWoResultMstrCommonDTO.getFilterCaCd())){
        	query.append("(SELECT ca_cd FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id ) = = '"+maWoResultMstrCommonDTO.getFilterCaCd()+"'  ");

        }
        
      //고장조치
        if(!"".equals(maWoResultMstrCommonDTO.getFilterReCd())){
        	query.append("(SELECT re_cd FROM TAWOFAIL y WHERE x.wkor_id=y.wkor_id ) = = '"+maWoResultMstrCommonDTO.getFilterReCd()+"'  ");

        }
        
        //관리자(정)
        if(!"".equals(maWoResultMstrCommonDTO.getFilterMainMngId())||!"".equals(maWoResultMstrCommonDTO.getFilterMainMngName())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
            		maWoResultMstrCommonDTO.getFilterMainMngId(), maWoResultMstrCommonDTO.getFilterMainMngName());
            query.append("					)										");
        }
        //관리자(부)
        if(!"".equals(maWoResultMstrCommonDTO.getFilterSubMngId())||!"".equals(maWoResultMstrCommonDTO.getFilterSubMngName())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
            		maWoResultMstrCommonDTO.getFilterSubMngId(), maWoResultMstrCommonDTO.getFilterSubMngName());
            query.append("					)										");
        }
        //설비유형
        if(!"".equals(maWoResultMstrCommonDTO.getFilterEqCtgTypeId())||!"".equals(maWoResultMstrCommonDTO.getFilterEqCtgTypeDesc())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.eqctg_type", maWoResultMstrCommonDTO.getFilterEqCtgTypeId(), maWoResultMstrCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", compNo,user.getLangId());
            query.append("					)										");
        }
        //위치
        if(!"".equals(maWoResultMstrCommonDTO.getFilterEqLocId())||!"".equals(maWoResultMstrCommonDTO.getFilterEqLocDesc())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqLocLevelQuery("b.eqloc_id", maWoResultMstrCommonDTO.getFilterEqLocId(), maWoResultMstrCommonDTO.getFilterEqLocDesc(), compNo);
            query.append("					)										");
        }
        //종류
        if(!"".equals(maWoResultMstrCommonDTO.getFilterEqCtgId())||!"".equals(maWoResultMstrCommonDTO.getFilterEqCtgDesc())){
        	query.append("AND x.wkor_id IN (SELECT a.wkor_id  						");
        	query.append("					FROM TAWOEQUIP a, TAEQUIPMENT b			");
        	query.append("					WHERE a.comp_no = b.comp_no				");
        	query.append("					AND   a.equip_id = b.equip_id			");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqCtgLevelQuery("b.eqctg_id", maWoResultMstrCommonDTO.getFilterEqCtgId(), maWoResultMstrCommonDTO.getFilterEqCtgDesc(), compNo);
            query.append("					)										");
        }
        //상태
        query.getSysCdQuery("x.wo_status", maWoResultMstrCommonDTO.getFilterWoStatus(), maWoResultMstrCommonDTO.getFilterWoStatusDesc(), "WO_STATUS", compNo,user.getLangId());
        //원인코드
        if (!"".equals(maWoResultMstrCommonDTO.getCaDesc())) {
        	query.append("AND x.wkor_id IN (										");
        	query.append("		SELECT wkor_id FROM TAWOFAIL WHERE ca_cd  = (		");
        	query.append("			SELECT aa.failure_id FROM TAFAILURE aa WHERE (select b.key_name from talang b where b.lang = '"+lang+"' and aa.key_type=b.key_type and aa.key_no = b.key_no) = '"+maWoResultMstrCommonDTO.getCaDesc()+"' AND aa.fail_type='CA')");
        	query.append("		 )													");
		}
        //원인코드가 없는 것
        if ("1".equals(maWoResultMstrCommonDTO.getNotCaCd())) {
        	query.append("AND x.wkor_id NOT IN (										");
        	query.append("		SELECT wkor_id FROM TAWOFAIL WHERE comp_no = x.comp_no  ");
        	query.append("									 AND ca_cd is not null)		");
		}
      //조치코드
        if (!"".equals(maWoResultMstrCommonDTO.getReDesc())) {
        	query.append("AND x.wkor_id IN (										");
        	query.append("		SELECT wkor_id FROM TAWOFAIL WHERE re_cd  = (		");
        	query.append("			SELECT aa.failure_id FROM TAFAILURE aa WHERE (select b.key_name from talang b where b.lang = '"+lang+"' and aa.key_type=b.key_type and aa.key_no = b.key_no) = '"+maWoResultMstrCommonDTO.getReDesc()+"' AND aa.fail_type='RE')");
        	query.append("		 )													");
		}
        //조치코드가 없는 것
        if ("1".equals(maWoResultMstrCommonDTO.getNotReCd())) {
        	query.append("AND x.wkor_id NOT IN (										");
        	query.append("		SELECT wkor_id FROM TAWOFAIL WHERE comp_no = x.comp_no  ");
        	query.append("									 AND re_cd is not null)		");
		}
        
        if (!"".equals(maWoResultMstrCommonDTO.getWkOrId()))
        {
            query.getAndQuery("x.wkor_id", maWoResultMstrCommonDTO.getWkOrId());
            return query.toString();
        }
        
        
        if (!"".equals(maWoResultMstrCommonDTO.getFilterCalCorId()))
        {
        	query.append("  AND  EXISTS (SELECT 1 FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no AND y.calib_corp='"+maWoResultMstrCommonDTO.getFilterCalCorId()+"')  	");

            return query.toString();
        }
        
        if (!"".equals(maWoResultMstrCommonDTO.getFilterCalEnv()))
        {
        	query.append("  AND  EXISTS (SELECT 1 FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no AND UPPER(y.calib_env) LIKE UPPER('%"+maWoResultMstrCommonDTO.getFilterCalEnv()+"%'))  	");

            return query.toString();
        }
        
        if (!"".equals(maWoResultMstrCommonDTO.getFilterCalRsltStatId()))
        {
        	query.append("  AND  EXISTS (SELECT 1 FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no AND y.calib_result_status='"+maWoResultMstrCommonDTO.getFilterCalRsltStatId()+"')  	");

            return query.toString();
        }
        
        
        query.getCodeLikeQuery("x.self_vendor_type", "SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"')", maWoResultMstrCommonDTO.getSelfVendorType(), maWoResultMstrCommonDTO.getSelfVendorTypeDesc());
        query.getCodeLikeQuery("x.vendor_id", "SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)", maWoResultMstrCommonDTO.getVendorId(), maWoResultMstrCommonDTO.getVendorDesc());
        

        query.getWkCtrLevelQuery("x.wkctr_id", maWoResultMstrCommonDTO.getFilterWkCtrId(), maWoResultMstrCommonDTO.getFilterWkCtrDesc(), compNo);
        //작업내용
        query.getLikeQuery("x.perform", maWoResultMstrCommonDTO.getFilterPerform());
        
        return query.toString();
    }

    public String findTotalCount(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoResultMstrCommonDTO.getCompNo();
        String woType=maWoResultMstrCommonDTO.getFilterWoTypeDesc();
        
        query.append("WITH eqipInfo AS (                                                            ");
        query.append("    SELECT a.equip_id,                                                        ");
        query.append("           a.wkor_id,                                                         ");
        query.append("           b.item_no,                                                         ");
        query.append("           a.comp_no,                                                         ");
        query.append("           b.sub_mng_id,                                                      ");
        query.append("           b.eqctg_id,                                                        ");
        query.append("           b.old_eq_no,                                                       ");
        query.append("           b.description ,                                                    ");
        query.append("           b.emg_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.emg_grade,'EMG_GRADE','SYS','','"+user.getLangId()+"') emgGradeDesc,	");
        query.append("           b.eq_grade,                                                       ");
        query.append("		     SFACODE_TO_DESC(b.eq_grade,'EQ_GRADE','SYS','','"+user.getLangId()+"') eqGradeDesc,	");
        query.append("           b.eqctg_type                                                       ");
        query.append("     FROM  TAWOEQUIP a, TAEQUIPMENT b                                         ");
        query.append("     WHERE a.comp_no = b.comp_no                                              ");
        query.append("       AND a.equip_id = b.equip_id   )                                        ");
        query.append("SELECT                                                                        ");
        query.append("      COUNT(1)                                                                ");
        query.append("FROM TAWORKORDER x                                                            ");
        query.append("WHERE 1=1                                                                     ");
        query.append("  AND  x.comp_no = '"+compNo+"'                                               ");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

	/**
	 * Emergency S/Part Issue
	 * @param wkorId
	 * @param compNo
	 * @return
	 */
	public int updateEmgPart(String wkorId, String compNo) 
	{
		QueryBuffer query = new QueryBuffer();

		query.append("UPDATE TAPTEMGISSLIST SET            			");
		query.append("       ptemg_task_status      = ?,         	");
		query.append("       wkor_id          		= ?     		");
		query.append("WHERE  comp_no      			= ?         	");
		query.append("  AND  wkor_id	       		= ?         	");

    	
    	Object[] objects = new Object[] {
    			"W",
    			"",
    			compNo,
    			wkorId
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
	}
	

	public int create4wp(String wkorId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("begin                                                          ");
    	query.append("SP_WOMAKE_4WP_BYONE(                                          ");
    	query.append("                  '"+compNo+"'          ");
    	query.append("                 ,"+wkorId+"         ");
    	query.append("                 );                                            ");
    	query.append("end;                                                           ");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
    }

	@Override
	public List findReportWoListLabel(String string, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) {
		
		QueryBuffer query = new QueryBuffer();
		String lang = maWoResultMstrCommonDTO.getUserLang();

        query.append("SELECT																	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woResultReport' AND key_type='LABEL') woResultReport,		");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='number' AND key_type='LABEL') num,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woDate' AND key_type='LABEL') workDate,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woEquip' AND key_type='LABEL') woEquip,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') equipNo,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') costTime,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkPoint' AND key_type='LABEL') checkPoint,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woName' AND key_type='LABEL') woName,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') equipName,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqLocName' AND key_type='LABEL') equipLoc,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woType' AND key_type='LABEL') woType,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmType' AND key_type='LABEL') pmType,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='action' AND key_type='LABEL') action,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woRemark' AND key_type='LABEL') woRemark,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woCraft' AND key_type='LABEL') workCraft,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='empNumber' AND key_type='LABEL') empNumber,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='name' AND key_type='LABEL') empName,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') costTime2,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') remark,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='insertPart' AND key_type='LABEL') insertPart,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNo' AND key_type='LABEL') partNumber,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') partNameSize,			");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='useQty' AND key_type='LABEL') useQty,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='seqNo' AND key_type='LABEL') seqNo,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asmbInspect' AND key_type='LABEL') asmbInspect,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkMethod' AND key_type='LABEL') checkMethod,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='fitBasis' AND key_type='LABEL') fitBasis,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkType' AND key_type='LABEL') checkType,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPointRsltStatus' AND key_type='LABEL') pmPointRsltStatus,	");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='dept' AND key_type='LABEL') dept,							");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') manager,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='reason' AND key_type='LABEL') reason,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='startDate' AND key_type='LABEL') startDate,					");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='endDate' AND key_type='LABEL') endDate,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='endDate' AND key_type='LABEL') endDate,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkValUom' AND key_type='LABEL') checkValUom,				");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPoint' AND key_type='LABEL') pmPoint,						");
        query.append("		(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='resultVal' AND key_type='LABEL') resultVal					");
        query.append("FROM DUAL;														");

		return getJdbcTemplate().queryForList(query.toString());
	}
}