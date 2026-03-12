package dream.work.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import common.util.QuerySqlBuffer;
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
public class MaWoResultMstrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoResultMstrListDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("        STUFF((SELECT ', ' + (CASE a.eqctg_type WHEN 'MD' THEN '('+a.old_eq_no+')'+a.description ELSE a.description END) ");
        query.append("         FROM 	eqipInfo a                                                  ");
        query.append("         WHERE 	a.wkor_id = x.wkor_id                                       ");
        query.append("         AND 		a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipDesc,      		 	");
        query.append("        STUFF((SELECT ',' + a.item_no                                  		");
        query.append("         FROM   eqipInfo a                                                    ");
        query.append("         WHERE  a.wkor_id = x.wkor_id                                       	");
        query.append("         AND 	  a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipNo,            		");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		 (SELECT description													");
        query.append("		  FROM TAWKCTR															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("		  AND wkctr_id = x.wkctr_id) 								wkCtrDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4)	startTime,	");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4)		endTime,	");
        query.append("		(SELECT a.lndn_start_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) prodStartTime,							");
        query.append("		(SELECT a.lndn_end_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.wkor_id = x.wkor_id) prodEndTime,								");
        query.append("		(SELECT a.lndn_work_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) lndnTime,								");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.wo_status												woStatus,		");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 								empDesc,		");
        query.append("        STUFF((SELECT ',' + c.emp_name                                		");
        query.append("          FROM 	eqipInfo b, TAEMP c                                         ");
        query.append("          WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("          AND 	b.sub_mng_id = c.emp_id                                   	");
        query.append("          AND 	b.wkor_id = x.wkor_id                                     	");
        query.append("          AND 	b.comp_no = x.comp_no                                     	");
        query.append("           FOR XML PATH('')), 1, 1, '')                		AS subMng,     	");
        query.append("        STUFF((SELECT ',' + c.description                             		");
        query.append("         FROM 	eqipInfo b, TAEQCTG c                                       ");
        query.append("         WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("         AND 		b.eqctg_id = c.eqctg_id                                   	");
        query.append("         AND 		b.wkor_id = x.wkor_id                                     	");
        query.append("         AND 		b.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')), 1, 1, '')             			AS eqCtgDesc,   ");
        query.append("		dbo.SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      dbo.SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type+'_TYPE' AND cdsysd_no=x.pm_type) param");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
    public List findWoResultPmiMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("        STUFF((SELECT ', ' + (CASE a.eqctg_type WHEN 'MD' THEN '('+a.old_eq_no+')'+a.description ELSE a.description END) ");
        query.append("         FROM 	eqipInfo a                                                  ");
        query.append("         WHERE 	a.wkor_id = x.wkor_id                                       ");
        query.append("         AND 		a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipDesc,      		 	");
        query.append("        STUFF((SELECT ',' + a.item_no                                  		");
        query.append("         FROM   eqipInfo a                                                    ");
        query.append("         WHERE  a.wkor_id = x.wkor_id                                       	");
        query.append("         AND 	  a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipNo,            		");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		 (SELECT description													");
        query.append("		  FROM TAWKCTR															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("		  AND wkctr_id = x.wkctr_id) 								wkCtrDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4)	startTime,	");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4)		endTime,	");
        query.append("		(SELECT a.lndn_start_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) prodStartTime,							");
        query.append("		(SELECT a.lndn_end_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.wkor_id = x.wkor_id) prodEndTime,								");
        query.append("		(SELECT a.lndn_work_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) lndnTime,								");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.wo_status												woStatus,		");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 								empDesc,		");
        query.append("        STUFF((SELECT ',' + c.emp_name                                		");
        query.append("          FROM 	eqipInfo b, TAEMP c                                         ");
        query.append("          WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("          AND 	b.sub_mng_id = c.emp_id                                   	");
        query.append("          AND 	b.wkor_id = x.wkor_id                                     	");
        query.append("          AND 	b.comp_no = x.comp_no                                     	");
        query.append("           FOR XML PATH('')), 1, 1, '')                		AS subMng,     	");
        query.append("        STUFF((SELECT ',' + c.description                             		");
        query.append("         FROM 	eqipInfo b, TAEQCTG c                                       ");
        query.append("         WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("         AND 		b.eqctg_id = c.eqctg_id                                   	");
        query.append("         AND 		b.wkor_id = x.wkor_id                                     	");
        query.append("         AND 		b.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')), 1, 1, '')             			AS eqCtgDesc,   ");
        query.append("		dbo.SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      dbo.SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type+'_TYPE' AND cdsysd_no=x.pm_type) param");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
    public List findWoResultTrMstrList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("        (SELECT TO_CHAR(WM_CONCAT(DECODE(a.eqctg_type,'MD','('||a.old_eq_no||')'||a.description,a.description))) ");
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
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
		
    	query.append("DELETE FROM TAWORKORDER			");
    	query.append("WHERE wkor_id	 = '"+id+"'			");
    	query.append("  AND comp_no	 = '"+compNo+"'		");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoFail(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAWOFAIL				");
    	query.append("WHERE wkor_id		= '"+id+"'		");
    	query.append("  AND comp_no		= '"+compNo+"'	");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoCraft(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAWOCRAFT				");
    	query.append("WHERE wkor_id		= '"+id+"'		");
    	query.append("  AND comp_no		= '"+compNo+"'	");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoParts(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAWOPARTS				");
    	query.append("WHERE wkor_id		= '"+id+"'		");
    	query.append("  AND comp_no		= '"+compNo+"'	");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoPoint(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAWOPOINT				");
    	query.append("WHERE wkor_id		= '"+id+"'		");
    	query.append("  AND comp_no		= '"+compNo+"'	");
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deleteWoEquip(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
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

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = maWoResultMstrCommonDTO.getUserLang();

        query.append("SELECT																	");
        query.append("		x.wo_no WONO														");
        query.append("		,(SELECT description												");
        query.append("			FROM TADEPT														");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND dept_id = x.dept_id) DEPTDESC								");
        query.append("		,(SELECT emp_name													");
        query.append("			FROM TAEMP														");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND emp_id = x.emp_id) EMPDESC								");
        query.append("		,CONVERT(VARCHAR, CONVERT(DATE, x.start_date), 120)+' '+			");
        query.append("		 SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4)+' ~ '+	");
        query.append("		 CONVERT(varchar, CONVERT(DATE, x.end_date), 120)+' '+				");
        query.append("		 SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4) WODATE		");
        query.append("		,x.work_time WORKTIME												");
        query.append("		,x.description WODESC												");
        query.append("		,STUFF((SELECT ',' + b.description									");
        query.append("			FROM 	TAWOEQUIP a, TAEQUIPMENT b								");
        query.append("			WHERE 	a.comp_no = b.comp_no									");
        query.append("			AND 	a.equip_id = b.equip_id									");
        query.append("			AND 	a.wkor_id = x.wkor_id									");
        query.append("			AND 	a.comp_no = x.comp_no									");
        query.append("			FOR XML PATH('')), 1, 1, '') 					AS EQDESC		");
        query.append("		,(SELECT full_desc													");
        query.append("			FROM TAEQLOC													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("				AND eqloc_id = x.eqloc_id	) 				AS EQLOCDESC	");
        query.append("		,dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+lang+"') WOTYPEDESC				");
        query.append("		,dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+lang+"') PMTYPEDESC	");
        query.append("		,(SELECT (SELECT (SELECT b.key_name									");
        query.append("            			FROM TALANG b										");
        query.append("            			WHERE  b.lang = '"+lang+"'							");
        query.append("            			AND aa.key_type = b.key_type						");
        query.append("            			AND aa.key_no = b.key_no)	description				");
        query.append("					FROM TAFAILURE aa										");
        query.append("					WHERE aa.comp_no = x.comp_no							");
        query.append("					  AND aa.failure_id = ca_cd 							");
        query.append("					  AND aa.fail_type='CA')								");
        query.append("			FROM TAWOFAIL													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND wkor_id = x.wkor_id) CACDDESC								");
        query.append("		,(SELECT (SELECT (SELECT b.key_name									");
        query.append("            			FROM talang b										");
        query.append("            			WHERE  b.lang = '"+lang+"'							");
        query.append("            			AND aa.key_type = b.key_type						");
        query.append("            			AND aa.key_no = b.key_no)	description				");
        query.append("					FROM TAFAILURE aa										");
        query.append("					WHERE aa.comp_no = x.comp_no							");
        query.append("					  AND aa.failure_id = re_cd								");
        query.append("					  AND aa.fail_type='RE')								");
        query.append("			FROM TAWOFAIL													");
        query.append("			WHERE comp_no = x.comp_no										");
        query.append("			  AND wkor_id = x.wkor_id) RECDDESC								");
        query.append("		,x.perform PERFORM													");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woResultReport' AND key_type='LABEL') WORESULTREPORT		");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woDate' AND key_type='LABEL') WORKDATE						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woEquip' AND key_type='LABEL') WOEQUIP						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') COSTTIME					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkPoint' AND key_type='LABEL') 'CHECKPOINT'				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woName' AND key_type='LABEL') WONAME						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='eqLocName' AND key_type='LABEL') EQUIPLOC					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woType' AND key_type='LABEL') WOTYPE						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woRemark' AND key_type='LABEL') WOREMARK					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='woCraft' AND key_type='LABEL') WORKCRAFT					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='insertPart' AND key_type='LABEL') INSERTPART				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='dept' AND key_type='LABEL') DEPT							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='manager' AND key_type='LABEL') MANAGER						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='reason' AND key_type='LABEL') REASON						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPoint' AND key_type='LABEL') PMPOINT						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='empNumber' AND key_type='LABEL') EMPNUMBER					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='name' AND key_type='LABEL') EMPNAME							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='costTime' AND key_type='LABEL') COSTTIME2					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='remark' AND key_type='LABEL') REMARK						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='startDate' AND key_type='LABEL') STARTDATE					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='endDate' AND key_type='LABEL') ENDDATE						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNo' AND key_type='LABEL') PARTNUMBER					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='partNameSize' AND key_type='LABEL') PARTNAMESIZE			");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='useQty' AND key_type='LABEL') USEQTY						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='seqNo' AND key_type='LABEL') SEQNO							");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='asmbInspect' AND key_type='LABEL') ASMBINSPECT				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkMethod' AND key_type='LABEL') CHECKMETHOD				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='fitBasis' AND key_type='LABEL') FITBASIS					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkType' AND key_type='LABEL') CHECKTYPE					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='pmPointRsltStatus' AND key_type='LABEL') PMPOINTRSLTSTATUS	");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='checkValUom' AND key_type='LABEL') CHECKVALUOM				");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='resultVal' AND key_type='LABEL') RESULTVAL					");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipNo' AND key_type='LABEL') EQUIPNO						");
        query.append("		,(SELECT key_name FROM TALANG WHERE lang='"+lang+"' AND key_no='equipName' AND key_type='LABEL') EQUIPNAME					");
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

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT																		");
        query.append("		(SELECT emp_no															");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) CRAFTEMPNO									");
        query.append("		,(SELECT emp_name														");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id) CRAFTEMPDESC								");
        query.append("		,CONVERT(VARCHAR, CONVERT(DATE, x.start_date), 120)+' '+				");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4) CRAFTSTARTDATE	");
        query.append("		,CONVERT(varchar, CONVERT(DATE, x.end_date), 120)+' '+					");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4) CRAFTENDDATE	");
        query.append("		,CONVERT(VARCHAR, x.work_time) CRAFTWORKTIME							");
        query.append("		,x.remark CRAFTREMARK													");
        query.append("FROM TAWOCRAFT x																");
        query.append("WHERE x.comp_no = '"+maWoResultMstrCommonDTO.getCompNo()+"'					");
        query.append("  AND x.wkor_id = "+id+"														");
        query.append("UNION ALL																		");
        query.append("SELECT '','','','','',''														");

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

		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT														");
        query.append("		y.part_no PARTNO										");
        query.append("		,y.description+', '+y.pt_size PARTDESC					");
        query.append("		,CONVERT(VARCHAR, x.use_qty) PARTUSEQTY					");
        query.append("FROM TAWOPARTS x, TAPARTS y									");
        query.append("WHERE x.comp_no = y.comp_no									");
        query.append("  AND x.part_id = y.part_id									");
        query.append("  AND x.comp_no = '"+maWoResultMstrCommonDTO.getCompNo()+"'	");
        query.append("  AND x.wkor_id = "+id+"										");
        query.append("UNION ALL														");
        query.append("SELECT '','',''												");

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

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = maWoResultMstrCommonDTO.getUserLang();

        query.append("SELECT CONVERT(VARCHAR, y.step_num) AS POSEQNO,									");
        query.append("		(SELECT description															");
        query.append("		  FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND eqasmb_id = y.eqasmb_id)+'/'+											");
        query.append("		y.check_point AS POCHECKPOINT,												");
        query.append("		y.check_method+'/'+y.fit_basis AS POFITBASIS,								");
        query.append("		dbo.SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+lang+"') AS POCHECKTYPE,		");
        query.append("		CONVERT(VARCHAR, y.check_min)+'/'+CONVERT(VARCHAR, y.check_basis_val)+'/'+CONVERT(VARCHAR, y.check_max)+'('+y.uom+')' AS POUOM,	");
        query.append("		CASE z.wo_status WHEN 'C' THEN												");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS',x.comp_no,'"+lang+"')	");
        query.append("		ELSE '' END +'' AS POSTATUS,												");
        query.append("		CASE z.wo_status WHEN 'C' THEN CONVERT(VARCHAR, x.result_value) ELSE '' END +'' AS POVALUE		");
        query.append("FROM TAWOPOINT x, TAPMPOINT y, TAWORKORDER z										");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("AND x.comp_no = z.comp_no															");
        query.append("AND x.wkor_id = z.wkor_id															");
        query.append("	AND x.pm_point_id = y.pm_point_id												");
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", maWoResultMstrCommonDTO.getCompNo());
        query.append("UNION ALL																			");
        query.append("SELECT '','','','','','',''														");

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

		QuerySqlBuffer query = new QuerySqlBuffer();


		query.append("SELECT (SELECT item_no 								");
        query.append("			FROM TAEQUIPMENT 							");
        query.append("			WHERE comp_no = x.comp_no					");
        query.append("			AND   equip_id = x.equip_id )  ITEMNUMBER	");
        query.append("		,(SELECT description 							");
        query.append("			FROM TAEQUIPMENT 							");
        query.append("			WHERE comp_no = x.comp_no					");
        query.append("			AND   equip_id = x.equip_id )  ITEMDESC		");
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

		QuerySqlBuffer query = new QuerySqlBuffer();
		String lang = maWoResultMstrCommonDTO.getUserLang();

		query.append("SELECT CONVERT(VARCHAR, y.step_num) AS STSEQNO,									");
        query.append("		(SELECT description															");
        query.append("		  FROM TAEQASMB																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("		  AND eqasmb_id = y.eqasmb_id)+'/'+											");
        query.append("		y.check_point AS STCHECKPOINT,												");
        query.append("		y.check_method+'/'+y.fit_basis AS STFITBASIS,								");
        query.append("		dbo.SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS',x.comp_no,'"+lang+"') AS STCHECKTYPE,		");
        query.append("		CONVERT(VARCHAR, y.check_min)+'/'+CONVERT(VARCHAR, y.check_basis_val)+'/'+CONVERT(VARCHAR, y.check_max)+'('+y.uom+')' AS STUOM,	");
        query.append("		CASE z.wo_status WHEN 'C' THEN												");
        query.append("		dbo.SFACODE_TO_DESC(x.st_point_rslt_status,'ST_POINT_RSLT_STATUS','SYS',x.comp_no,'"+lang+"')	");
        query.append("		ELSE '' END +'' AS STSTATUS,												");
        query.append("		CASE z.wo_status WHEN 'C' THEN CONVERT(VARCHAR, x.result_value) ELSE '' END+'' AS STVALUE		");
        query.append("FROM TAWOSTPOINT x, TASTWRKPOINT y, TAWORKORDER z									");
        query.append("WHERE x.comp_no = y.comp_no														");
        query.append("AND x.comp_no = z.comp_no															");
        query.append("AND x.wkor_id = z.wkor_id															");
        query.append("	AND x.stwrk_point_id = y.stwrk_point_id											");
        query.getAndQuery("x.wkor_id", id);
        query.getAndQuery("x.comp_no", maWoResultMstrCommonDTO.getCompNo());
        query.append("UNION ALL																			");
        query.append("SELECT '','','','','','',''														");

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
    	
        QuerySqlBuffer query = new QuerySqlBuffer();
        String startDate = maWoResultMstrCommonDTO.getFilterStartDate();
        String endDate = maWoResultMstrCommonDTO.getFilterEndDate();
        String compNo  =maWoResultMstrCommonDTO.getCompNo();
     // CommonDTO의 wkorId가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maWoResultMstrCommonDTO.getWkOrId()))
        {
            query.getAndQuery("x.wkor_id", maWoResultMstrCommonDTO.getWkOrId());
            return query.toString();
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
    	query.getSysCdQuery("x.pm_type", maWoResultMstrCommonDTO.getFilterPmTypeId(), maWoResultMstrCommonDTO.getFilterPmTypeDesc(), "x.wo_type+'_TYPE'", compNo,user.getLangId());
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
        	query.getCodeLikeQuery("b.equip_id", "b.description+b.item_no", 
            		maWoResultMstrCommonDTO.getFilterEquipId(), maWoResultMstrCommonDTO.getFilterEquipDesc());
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
        	query.append("			SELECT aa.failure_id FROM TAFAILURE aa WHERE (SELECT b.key_name FROM TALANG b WHERE b.lang = '"+lang+"' AND aa.key_type=b.key_type and aa.key_no = b.key_no) = '"+maWoResultMstrCommonDTO.getCaDesc()+"' AND aa.fail_type='CA')");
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
        	query.append("			SELECT aa.failure_id FROM TAFAILURE aa WHERE (SELECT b.key_name FROM TALANG b WHERE b.lang = '"+lang+"' AND aa.key_type=b.key_type AND aa.key_no = b.key_no) = '"+maWoResultMstrCommonDTO.getReDesc()+"' AND aa.fail_type='RE')");
        	query.append("		 )													");
		}
        //조치코드가 없는 것
        if ("1".equals(maWoResultMstrCommonDTO.getNotReCd())) {
        	query.append("AND x.wkor_id NOT IN (										");
        	query.append("		SELECT wkor_id FROM TAWOFAIL WHERE comp_no = x.comp_no  ");
        	query.append("									 AND re_cd is not null)		");
		}
        

        if (!"".equals(maWoResultMstrCommonDTO.getFilterCalCorId()))
        {
        	query.append("  AND  EXISTS (SELECT 1 FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no AND y.calib_corp='"+maWoResultMstrCommonDTO.getFilterCalCorId()+"')  	");

            return query.toString();
        }
        
        if (!"".equals(maWoResultMstrCommonDTO.getFilterCalEnv()))
        {
        	query.append("  AND  EXISTS (SELECT 1 FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no AND UPPER(y.calib_env) LIKE UPPER'%"+maWoResultMstrCommonDTO.getFilterCalEnv()+"%')  	");

            return query.toString();
        }
        
        if (!"".equals(maWoResultMstrCommonDTO.getFilterCalRsltStatId()))
        {
        	query.append("  AND  EXISTS (SELECT 1 FROM TAWOCALIB y WHERE x.wkor_id=y.wkor_id AND x.comp_no=y.comp_no AND y.calib_result_status='"+maWoResultMstrCommonDTO.getFilterCalRsltStatId()+"')  	");

            return query.toString();
        }
        
        query.getCodeLikeQuery("x.self_vendor_type", "dbo.SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"')", maWoResultMstrCommonDTO.getSelfVendorType(), maWoResultMstrCommonDTO.getSelfVendorTypeDesc());
        query.getCodeLikeQuery("x.vendor_id", "dbo.SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)", maWoResultMstrCommonDTO.getVendorId(), maWoResultMstrCommonDTO.getVendorDesc());
        

        query.getWkCtrLevelQuery("x.wkctr_id", maWoResultMstrCommonDTO.getFilterWkCtrId(), maWoResultMstrCommonDTO.getFilterWkCtrDesc(), compNo);
        
        return query.toString();
    }

    public String findTotalCount(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO,User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = maWoResultMstrCommonDTO.getCompNo();
        String woType=maWoResultMstrCommonDTO.getFilterWoTypeDesc();
        query.append("SELECT                                                                        ");
        query.append("      COUNT(1)                                                                ");
        query.append("FROM TAWORKORDER x                                                            ");
        query.append("WHERE 1=1                                                                     ");
        query.append("  AND  x.comp_no = '"+compNo+"'                                               ");
        query.append("  AND  x.wo_type = '"+woType+"'                                               ");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QuerySqlBuffer.listToString(resultList);
    }

	/**
	 * Emergency S/Part Issue
	 * @param wkorId
	 * @param compNo
	 * @return
	 */
	public int updateEmgPart(String wkorId, String compNo) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();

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
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	public int create4wp(String wkorId, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("EXEC dbo.SP_WOMAKE_4WP_BYONE      ");
    	query.append("                  '"+compNo+"'    ");
    	query.append("                 ,"+wkorId+"  	");
    	query.append("                 ;                ");
    	
    	this.getJdbcTemplate().execute(query.toString());
    	
    	return 0;
    }
	
	@Override
	public List findReportWoListLabel(String string, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();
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

		return getJdbcTemplate().queryForList(query.toString());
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("        STUFF((SELECT ', ' + (CASE a.eqctg_type WHEN 'MD' THEN '('+a.old_eq_no+')'+a.description ELSE a.description END) ");
        query.append("         FROM 	eqipInfo a                                                  ");
        query.append("         WHERE 	a.wkor_id = x.wkor_id                                       ");
        query.append("         AND 		a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipDesc,      		 	");
        query.append("        STUFF((SELECT ',' + a.item_no                                  		");
        query.append("         FROM   eqipInfo a                                                    ");
        query.append("         WHERE  a.wkor_id = x.wkor_id                                       	");
        query.append("         AND 	  a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipNo,            		");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		 (SELECT description													");
        query.append("		  FROM TAWKCTR															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("		  AND wkctr_id = x.wkctr_id) 								wkCtrDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4)	startTime,	");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4)		endTime,	");
        query.append("		(SELECT a.lndn_start_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) prodStartTime,							");
        query.append("		(SELECT a.lndn_end_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.wkor_id = x.wkor_id) prodEndTime,								");
        query.append("		(SELECT a.lndn_work_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) lndnTime,								");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.wo_status												woStatus,		");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 								empDesc,		");
        query.append("        STUFF((SELECT ',' + c.emp_name                                		");
        query.append("          FROM 	eqipInfo b, TAEMP c                                         ");
        query.append("          WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("          AND 	b.sub_mng_id = c.emp_id                                   	");
        query.append("          AND 	b.wkor_id = x.wkor_id                                     	");
        query.append("          AND 	b.comp_no = x.comp_no                                     	");
        query.append("           FOR XML PATH('')), 1, 1, '')                		AS subMng,     	");
        query.append("        STUFF((SELECT ',' + c.description                             		");
        query.append("         FROM 	eqipInfo b, TAEQCTG c                                       ");
        query.append("         WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("         AND 		b.eqctg_id = c.eqctg_id                                   	");
        query.append("         AND 		b.wkor_id = x.wkor_id                                     	");
        query.append("         AND 		b.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')), 1, 1, '')             			AS eqCtgDesc,   ");
        query.append("		dbo.SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      dbo.SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type+'_TYPE' AND cdsysd_no=x.pm_type) param");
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("        STUFF((SELECT ', ' + (CASE a.eqctg_type WHEN 'MD' THEN '('+a.old_eq_no+')'+a.description ELSE a.description END) ");
        query.append("         FROM 	eqipInfo a                                                  ");
        query.append("         WHERE 	a.wkor_id = x.wkor_id                                       ");
        query.append("         AND 		a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipDesc,      		 	");
        query.append("        STUFF((SELECT ',' + a.item_no                                  		");
        query.append("         FROM   eqipInfo a                                                    ");
        query.append("         WHERE  a.wkor_id = x.wkor_id                                       	");
        query.append("         AND 	  a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipNo,            		");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		 (SELECT description													");
        query.append("		  FROM TAWKCTR															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("		  AND wkctr_id = x.wkctr_id) 								wkCtrDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4)	startTime,	");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4)		endTime,	");
        query.append("		(SELECT a.lndn_start_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) prodStartTime,							");
        query.append("		(SELECT a.lndn_end_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.wkor_id = x.wkor_id) prodEndTime,								");
        query.append("		(SELECT a.lndn_work_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) lndnTime,								");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.wo_status												woStatus,		");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 								empDesc,		");
        query.append("        STUFF((SELECT ',' + c.emp_name                                		");
        query.append("          FROM 	eqipInfo b, TAEMP c                                         ");
        query.append("          WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("          AND 	b.sub_mng_id = c.emp_id                                   	");
        query.append("          AND 	b.wkor_id = x.wkor_id                                     	");
        query.append("          AND 	b.comp_no = x.comp_no                                     	");
        query.append("           FOR XML PATH('')), 1, 1, '')                		AS subMng,     	");
        query.append("        STUFF((SELECT ',' + c.description                             		");
        query.append("         FROM 	eqipInfo b, TAEQCTG c                                       ");
        query.append("         WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("         AND 		b.eqctg_id = c.eqctg_id                                   	");
        query.append("         AND 		b.wkor_id = x.wkor_id                                     	");
        query.append("         AND 		b.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')), 1, 1, '')             			AS eqCtgDesc,   ");
        query.append("		dbo.SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      dbo.SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type+'_TYPE' AND cdsysd_no=x.pm_type) param");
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("        STUFF((SELECT ', ' + (CASE a.eqctg_type WHEN 'MD' THEN '('+a.old_eq_no+')'+a.description ELSE a.description END) ");
        query.append("         FROM 	eqipInfo a                                                  ");
        query.append("         WHERE 	a.wkor_id = x.wkor_id                                       ");
        query.append("         AND 		a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipDesc,      		 	");
        query.append("        STUFF((SELECT ',' + a.item_no                                  		");
        query.append("         FROM   eqipInfo a                                                    ");
        query.append("         WHERE  a.wkor_id = x.wkor_id                                       	");
        query.append("         AND 	  a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipNo,            		");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		 (SELECT description													");
        query.append("		  FROM TAWKCTR															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("		  AND wkctr_id = x.wkctr_id) 								wkCtrDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4)	startTime,	");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4)		endTime,	");
        query.append("		(SELECT a.lndn_start_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) prodStartTime,							");
        query.append("		(SELECT a.lndn_end_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.wkor_id = x.wkor_id) prodEndTime,								");
        query.append("		(SELECT a.lndn_work_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) lndnTime,								");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.wo_status												woStatus,		");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 								empDesc,		");
        query.append("        STUFF((SELECT ',' + c.emp_name                                		");
        query.append("          FROM 	eqipInfo b, TAEMP c                                         ");
        query.append("          WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("          AND 	b.sub_mng_id = c.emp_id                                   	");
        query.append("          AND 	b.wkor_id = x.wkor_id                                     	");
        query.append("          AND 	b.comp_no = x.comp_no                                     	");
        query.append("           FOR XML PATH('')), 1, 1, '')                		AS subMng,     	");
        query.append("        STUFF((SELECT ',' + c.description                             		");
        query.append("         FROM 	eqipInfo b, TAEQCTG c                                       ");
        query.append("         WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("         AND 		b.eqctg_id = c.eqctg_id                                   	");
        query.append("         AND 		b.wkor_id = x.wkor_id                                     	");
        query.append("         AND 		b.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')), 1, 1, '')             			AS eqCtgDesc,   ");
        query.append("		dbo.SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      dbo.SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	"); 
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type+'_TYPE' AND cdsysd_no=x.pm_type) param");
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("        STUFF((SELECT ', ' + (CASE a.eqctg_type WHEN 'MD' THEN '('+a.old_eq_no+')'+a.description ELSE a.description END) ");
        query.append("         FROM 	eqipInfo a                                                  ");
        query.append("         WHERE 	a.wkor_id = x.wkor_id                                       ");
        query.append("         AND 		a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipDesc,      		 	");
        query.append("        STUFF((SELECT ',' + a.item_no                                  		");
        query.append("         FROM   eqipInfo a                                                    ");
        query.append("         WHERE  a.wkor_id = x.wkor_id                                       	");
        query.append("         AND 	  a.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')) , 1, 1, '')            AS equipNo,            		");
        query.append("		(SELECT description														");
        query.append("		   FROM TADEPT															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND dept_id = x.dept_id) 								deptDesc,	");
        query.append("		 (SELECT description													");
        query.append("		  FROM TAWKCTR															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("		  AND wkctr_id = x.wkctr_id) 								wkCtrDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') 			shiftDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') 				woTypeDesc,	");
        query.append("		dbo.SFACODE_TO_DESC(x.pm_type,x.wo_type+'_TYPE','SYS','','"+user.getLangId()+"') 		pmTypeDesc,	");
        query.append("		x.work_time 												workTime,	");
        query.append("		SUBSTRING(x.start_time,1,2)+':'+SUBSTRING(x.start_time,3,4)	startTime,	");
        query.append("		SUBSTRING(x.end_time,1,2)+':'+SUBSTRING(x.end_time,3,4)		endTime,	");
        query.append("		(SELECT a.lndn_start_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) prodStartTime,							");
        query.append("		(SELECT a.lndn_end_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no		");
        query.append("			AND a.wkor_id = x.wkor_id) prodEndTime,								");
        query.append("		(SELECT a.lndn_work_time FROM TAWOFAIL a WHERE a.comp_no = x.comp_no	");
        query.append("			AND a.wkor_id = x.wkor_id) lndnTime,								");
        query.append("		dbo.SFACODE_TO_DESC(x.wo_status,'WO_STATUS','SYS','','"+user.getLangId()+"')			woStatusDesc,	");
        query.append("		x.wo_status												woStatus,		");
        query.append("		(SELECT emp_name														");
        query.append("		   FROM TAEMP															");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND emp_id = x.emp_id) 								empDesc,		");
        query.append("        STUFF((SELECT ',' + c.emp_name                                		");
        query.append("          FROM 	eqipInfo b, TAEMP c                                         ");
        query.append("          WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("          AND 	b.sub_mng_id = c.emp_id                                   	");
        query.append("          AND 	b.wkor_id = x.wkor_id                                     	");
        query.append("          AND 	b.comp_no = x.comp_no                                     	");
        query.append("           FOR XML PATH('')), 1, 1, '')                		AS subMng,     	");
        query.append("        STUFF((SELECT ',' + c.description                             		");
        query.append("         FROM 	eqipInfo b, TAEQCTG c                                       ");
        query.append("         WHERE 	b.comp_no = c.comp_no                                       ");
        query.append("         AND 		b.eqctg_id = c.eqctg_id                                   	");
        query.append("         AND 		b.wkor_id = x.wkor_id                                     	");
        query.append("         AND 		b.comp_no = x.comp_no                                     	");
        query.append("         FOR XML PATH('')), 1, 1, '')             			AS eqCtgDesc,   ");
        query.append("		dbo.SFACODE_TO_DESC(x.self_vendor_type,'SELF_VENDOR_TYPE','SYS','','"+user.getLangId()+"') selfVendorTypeDesc,		");
        query.append("      dbo.SFAIDTODESC(x.vendor_id, '', 'VENDOR', x.comp_no)           vendorDesc,	"); 
        query.append("		x.perform 													perform,	");
        query.append("      x.wo_type													woType,		"); 
        query.append("      x.pm_type													pmType,		"); 
        query.append("      x.wo_gen_type												woGenType,	");
        query.append("      (select param1 FROM tacdsysd where list_Type= x.wo_type+'_TYPE' AND cdsysd_no=x.pm_type) param,");
        query.append("      (SELECT                             		");
        query.append("      x1.description            		");
        query.append("FROM  TACDUSRD x1  , TACDUSRM  y  		");
        query.append("WHERE x1.cdusrm_id = y.cdusrm_id  		");
        query.append("AND x1.cdusrd_id = (SELECT y1.calib_corp FROM TAWOCALIB y1 WHERE x.wkor_id=y1.wkor_id AND x1.comp_no = y1.comp_no)		");
        query.append("  AND  x1.comp_no = x.comp_no		");
        query.append("  AND  y.dir_type = 'CALIB_CORP')calibCorp,		");
        query.append("  (SELECT z.calib_env FROM tawocalib z WHERE x.wkor_id=z.wkor_id AND x.comp_no=z.comp_no)calibEnv,		");
        query.append("  (SELECT dbo.SFACODE_TO_DESC(z.calib_result_status ,'CALIB_RSLT_STATUS','SYS','','\"+user.getLangId()+\"') FROM tawocalib z WHERE x.wkor_id=z.wkor_id AND x.comp_no=z.comp_no)calResStat,		");
        query.append("  (SELECT dbo.SFACODE_TO_DESC(z.calib_type ,'CALIB_TYPE','SYS','','\"+user.getLangId()+\"') FROM tawocalib z WHERE x.wkor_id=z.wkor_id AND x.comp_no=z.comp_no)calibType		");
        query.append("FROM TAWORKORDER x															");
        query.append("WHERE 1=1																		");
        query.append("  AND  x.comp_no = '"+compNo+"'												");        
        query.append("  AND  x.wo_type='PMC'															");
        query.append(this.getWhere(maWoResultMstrCommonDTO,user));
//        query.append("ORDER by x.wo_no																");
        query.getOrderByQuery("4 DESC", maWoResultMstrCommonDTO.getOrderBy(), maWoResultMstrCommonDTO.getDirection());
        
//        return getJdbcTemplate().queryForList(query.toString());        
        return getJdbcTemplate().queryForList(query.toString(maWoResultMstrCommonDTO.getIsLoadMaxCount(), maWoResultMstrCommonDTO.getFirstRow()));
    }
}