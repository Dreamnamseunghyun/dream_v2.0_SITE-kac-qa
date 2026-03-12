package intf.enhance.dymos.pda.mapmschedlist.dao.sqlImpl;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.pda.mapmschedlist.dao.IfPmSchedListDAO;
import intf.enhance.dymos.pda.mapmschedlist.dto.IfPmSchedCommonDTO;

/**
 * 월간예방일정 - 목록 dao
 * @author  kim21017
 * @version $Id: IfPmSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="ifPmSchedListDAOTarget"
 * @spring.txbn id="ifPmSchedListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfPmSchedListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfPmSchedListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: IfPmSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param ifPmSchedCommonDTO
     * @return List
     */
    public List findSchedList(IfPmSchedCommonDTO ifPmSchedCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT													");
        query.append("        x.wkor_id                        as wkOrId,		");
        query.append("        x.description                    as woTitle,		");
        query.append("        x.wkor_date                      as planDate,	   	");
        query.append("        (SELECT a.dept_no									");
        query.append("         FROM TADEPT a									");
        query.append("         WHERE a.dept_id = x.dept_id)    as deptNo,	    ");
        query.append("        (SELECT a.period_type								");
        query.append("         FROM TAPMLST a									");
        query.append("         WHERE a.pm_id = x.pm_id)        as periodType,	");
        query.append("         (SELECT a.cycle									");
        query.append("          FROM TAPMLST a									");
        query.append("         WHERE a.pm_id = x.pm_id)        as cycle			");
        query.append("FROM TAWORKORDER x										");
        query.append("WHERE  1 = 1												");
        query.getStringEqualQuery("x.comp_no", ifPmSchedCommonDTO.getCompNo());
        query.getStringEqualQuery("x.wo_status", "P");  //작업대기
        query.append("    and  (x.pm_type = 'INS' or x.wo_type = 'PMI')         ");
        query.getAndDateQuery("x.wkor_date", ifPmSchedCommonDTO.getPlanFromDate(), ifPmSchedCommonDTO.getPlanToDate());
      
        if (!ifPmSchedCommonDTO.getDeptNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getDeptNo()) )
        {
	        query.append("AND x.dept_id IN (SELECT b.dept_id                            			");
	        query.append("                  FROM   TADEPT  b                                		");
	        query.append("                  WHERE comp_no = x.comp_no                 				");
	        query.append("                  START wITH dept_no = '"+ifPmSchedCommonDTO.getDeptNo()+"'       ");
	        query.append("                  CONNECT BY PRIOR dept_id = p_dept_id         			");
	        query.append("                 )         												");
        }
        
        if (!ifPmSchedCommonDTO.getWkctrNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getWkctrNo()) )
        {
	        query.append("AND ISNULL(x.wkctr_id,'1') IN (SELECT CASE x.wkctr_id WHEN NULL THEN '1' ELSE b.wkctr_id END 	");
	        query.append("                   FROM   TAWKCTR  b                                		");
	        query.append("                   WHERE  comp_no = x.comp_no                 			");
	        query.append("                   START  WITH wkctr_no = '"+ifPmSchedCommonDTO.getWkctrNo()+"'       ");
	        query.append("                   CONNECT BY PRIOR wkctr_id = p_wkctr_id         		");
	        query.append("                  )         												");
        }
        
//        query.getStringEqualQuery("(SELECT a.dept_no FROM TADEPT a WHERE a.comp_no = x.comp_no and a.dept_id = x.dept_id)", ifPmSchedCommonDTO.getDeptNo());
//        query.getStringEqualQuery("(SELECT a.wkctr_no FROM TAWKCTR a WHERE a.comp_no = x.comp_no and a.wkctr_id = x.wkctr_id)", ifPmSchedCommonDTO.getWkctrNo());
        if (!ifPmSchedCommonDTO.getEqCtgType().equals("null") && !"".equals(ifPmSchedCommonDTO.getEqCtgType()) )
        {
        	query.append(" and x.wkor_id in (select aa.wkor_id   												");
        	query.append("                   from tawoequip aa, taequipment bb 									");
        	query.append("                   where aa.comp_no = bb.comp_no                                  	");
        	query.append("                         and aa.equip_id=bb.equip_id      	                        ");
        	query.getStringEqualQuery("bb.eqctg_type", ifPmSchedCommonDTO.getEqCtgType());
        	query.append("                   )                                      	                        ");
        }
        
        if (!ifPmSchedCommonDTO.getEqLocNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getEqLocNo()) )
        {
        	query.append("and x.wkor_id in (                                                                    ");
        	query.append("           select aa.wkor_id from tawoequip aa, taequipment bb, taeqloc cc            ");
        	query.append("           where aa.comp_no = bb.comp_no                                              ");
        	query.append("               and aa.equip_id = bb.equip_id                                          ");
        	query.append("               and bb.comp_no = cc.comp_no                                            ");
        	query.append("               and bb.eqloc_id = cc.eqloc_id                                          ");
        	query.append("               and cc.eqloc_id in ( SELECT eqloc_id                                   ");
        	query.append("                                            FROM TAEQLOC                              ");
        	query.append("                                            WHERE 1=1                                 ");
        	query.getStringEqualQuery("comp_no", ifPmSchedCommonDTO.getCompNo());
        	query.append("                                            START wITH eqloc_no = '"+ifPmSchedCommonDTO.getEqLocNo()+"' ");
        	query.append("                                            CONNECT BY PRIOR eqloc_id = p_eqloc_id    ");
        	query.append("                                          )                                           ");
        	query.append("               )                                                                      ");
        }
        
        return getJdbcTemplate().queryForList(query.toString());
        
    }
    
    public List findAllSchedList(IfPmSchedCommonDTO ifPmSchedCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("SELECT                                                                                                               ");
    	query.append("         a.wkor_id                                                                                      as wkorId    ");
    	query.append("        ,a.description                                                                                  as woTitle   ");
    	query.append("        ,e.item_no                                                                                      as itemNo    ");
    	query.append("        ,e.description                                                                                  as itemDesc  ");
    	query.append("        ,(SELECT aa.dept_no                                                                                          ");
    	query.append("         FROM TADEPT aa                                                                                              ");
    	query.append("         WHERE a.comp_no = aa.comp_no                                                                                ");
    	query.append("             and a.dept_id = aa.dept_id)                                                                as deptNo    ");
    	query.append("        ,g.cycle                                                                                                     ");
    	query.append("        ,dbo.SFACODETODESC(g.period_type,'PERIOD_TYPE','SYS',a.comp_no)     as periodType                                ");
    	query.append("        ,a.wkor_date                                                                                    as planDate  ");
    	query.append("        ,b.wopoint_id                                                                                   as woPointId ");
    	query.append("        ,c.step_num                                                                                     as stepNum   ");
    	query.append("        ,c.check_point                                                                                  as checkPoint    ");
    	query.append("        ,c.eqasmb_id                                                                                    as eqAsmb        ");
    	query.append("        ,c.fit_basis                                                                                    as fitBasis      ");
    	query.append("        ,c.check_method                                                                                 as checkMethod   ");
    	query.append("        ,c.check_type                                                                                   as checkType     ");
    	query.append("        ,c.check_basis_val                                                                              as checkBasisVal ");
    	query.append("        ,c.check_min                                                                                    as checkMin      ");
    	query.append("        ,c.check_max                                                                                    as checkMax      ");
    	query.append("        ,c.uom                                                                                          as uom           ");
    	query.append("        ,h.result_status1                                          as PMPOINTRSLTSTATUS1                                 ");
    	query.append("        ,h.result_status2                                          as PMPOINTRSLTSTATUS2                                 ");
    	query.append("        ,h.result_status3                                          as PMPOINTRSLTSTATUS3                                 ");
    	query.append("        ,h.result_value1                                           as RESULTVALUE1                                       ");
    	query.append("        ,h.result_value2                                           as RESULTVALUE2                                       ");
    	query.append("        ,h.result_value3                                           as RESULTVALUE3                                       ");
    	query.append("        ,h.work_date1                                              as RESULTDATE1                                        ");
    	query.append("        ,h.work_date2                                              as RESULTDATE2                                        ");
    	query.append("        ,h.work_date3                                              as RESULTDATE3                                        ");
    	query.append("from taworkorder a ,tawopoint b, tawoequip d, taequipment e, tapmlst g, tapmpoint c LEFT OUTER JOIN tapmpointhist h                  ");
    	query.append("   ON c.comp_no = h.comp_no                                                                                        ");
    	query.append("  and c.pm_point_id = h.pm_point_id                                                                                ");
    	query.append("where 1=1                                                                                                               ");
    	query.append("    and a.comp_no = b.comp_no                                                                                           ");
    	query.append("    and b.comp_no = c.comp_no                                                                                           ");
    	query.append("    and c.comp_no = d.comp_no                                                                                           ");
    	query.append("    and d.comp_no = e.comp_no                                                                                           ");
    	query.append("    and e.comp_no = g.comp_no                                                                                           ");
    	query.append("    and a.wkor_id = d.wkor_id                                                                                           ");
    	query.append("    and a.wkor_id = b.wkor_id                                                                                           ");
    	query.append("    and c.pm_id = g.pm_id                                                                                               ");
    	query.append("    and d.equip_id = e.equip_id                                                                                         ");
    	query.append("    and b.pm_point_id = c.pm_point_id                                                                                   ");
    	query.append("    and a.wo_type = 'PMI'                                                                      ");
    	
//    	query.append("SELECT                                                                                                               ");
//    	query.append("         a.wkor_id                                                                                      as wkorId    ");
//    	query.append("        ,a.description                                                                                  as woTitle   ");
//    	query.append("        ,e.item_no                                                                                      as itemNo    ");
//    	query.append("        ,e.description                                                                                  as itemDesc  ");
//    	query.append("        ,(SELECT aa.dept_no                                                                                          ");
//    	query.append("         FROM TADEPT aa                                                                                              ");
//    	query.append("         WHERE a.comp_no = aa.comp_no                                                                                ");
//    	query.append("             and a.dept_id = aa.dept_id)                                                                as deptNo    ");
//    	query.append("        ,g.cycle                                                                                                     ");
//    	query.append("        ,dbo.SFACODETODESC(g.period_type,'PERIOD_TYPE','SYS',a.comp_no)     as periodType                                ");
//    	query.append("        ,a.wkor_date                                                                                    as planDate  ");
//    	query.append("        ,b.wopoint_id                                                                                   as woPointId ");
//    	query.append("        ,c.step_num                                                                                     as stepNum   ");
//    	query.append("        ,c.check_point                                                                                  as checkPoint    ");
//    	query.append("        ,c.eqasmb_id                                                                                    as eqAsmb        ");
//    	query.append("        ,c.fit_basis                                                                                    as fitBasis      ");
//    	query.append("        ,c.check_method                                                                                 as checkMethod   ");
//    	query.append("        ,c.check_type                                                                                   as checkType     ");
//    	query.append("        ,c.check_basis_val                                                                              as checkBasisVal ");
//    	query.append("        ,c.check_min                                                                                    as checkMin      ");
//    	query.append("        ,c.check_max                                                                                    as checkMax      ");
//    	query.append("        ,c.uom                                                                                          as uom           ");
//    	query.append("        ,''                                          as PMPOINTRSLTSTATUS1                                 ");
//    	query.append("        ,''                                          as PMPOINTRSLTSTATUS2                                 ");
//    	query.append("        ,''                                          as PMPOINTRSLTSTATUS3                                 ");
//    	query.append("        ,''                                           as RESULTVALUE1                                       ");
//    	query.append("        ,''                                           as RESULTVALUE2                                       ");
//    	query.append("        ,''                                           as RESULTVALUE3                                       ");
//    	query.append("        ,''                                              as RESULTDATE1                                        ");
//    	query.append("        ,''                                              as RESULTDATE2                                        ");
//    	query.append("        ,''                                              as RESULTDATE3                                        ");
//    	query.append("from taworkorder a ,tawopoint b,  tapmpoint c, tawoequip d, taequipment e, tapmlst g                  ");
//    	query.append("where 1=1                                                                                                               ");
//    	query.append("    and a.comp_no = b.comp_no                                                                                           ");
//    	query.append("    and a.wkor_id = b.wkor_id                                                                                           ");
//    	query.append("    and b.comp_no = c.comp_no                                                                                           ");
//    	query.append("    and b.pm_point_id = c.pm_point_id                                                                                   ");
//    	query.append("    and c.comp_no = d.comp_no                                                                                           ");
//    	query.append("    and a.wkor_id = d.wkor_id                                                                                           ");
//    	query.append("    and d.comp_no = e.comp_no                                                                                           ");
//    	query.append("    and d.equip_id = e.equip_id                                                                                         ");
//    	query.append("    and c.comp_no = g.comp_no                                                                                           ");
//    	query.append("    and c.pm_id = g.pm_id                                                                                               ");
//    	query.append("    and a.wo_type = 'PMI'                                                                      ");
    	
    	
    	query.getStringEqualQuery("a.comp_no", ifPmSchedCommonDTO.getCompNo());
    	query.getStringEqualQuery("a.wo_status", "P");  //작업대기
    	
    	//Y, M인경우 매월 1일부터 , W이면 매주 월요일 부터 검색을 진행함.. 모든 작업을  현재 1달 범위에서 진행한다는 조건임.
    	//query.append("  and a.wkor_date >= (case when g.period_type = 'Y' then  to_char(trunc(to_date('"+ifPmSchedCommonDTO.getPlanFromDate()+"','yyyymmdd'),'year'),'yyyymmdd')                ");
    	
    	query.append("  and a.wkor_date >= (case when g.period_type in('Y', 'M') then  to_char(trunc(to_date('"+ifPmSchedCommonDTO.getPlanFromDate()+"','yyyymmdd'),'month'),'yyyymmdd') ");
    	query.append("                           when g.period_type = 'W' then  to_char(trunc(to_date('"+ifPmSchedCommonDTO.getPlanFromDate()+"','yyyymmdd'), 'iw'),'yyyymmdd')   ");
    	query.append("                           when g.period_type = 'D'  then '"+ifPmSchedCommonDTO.getPlanFromDate()+"'                                                        ");
    	query.append("                      end)                                                                                                                                     ");
//    	query.append("  and a.wkor_date >=  '"+ifPmSchedCommonDTO.getPlanFromDate()+"'                                                                                                            ");

    	query.append("  and a.wkor_date <=  '"+ifPmSchedCommonDTO.getPlanToDate()+"'                                                                                                            ");

    	
        //query.getAndDateQuery("a.wkor_date", ifPmSchedCommonDTO.getPlanFromDate(), ifPmSchedCommonDTO.getPlanToDate());
        /*하위부서포함하여 데이타 조회..*/
        
        if (!ifPmSchedCommonDTO.getDeptNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getDeptNo()) )
        {
        	query.append("   and a.dept_id in ( select kk.dept_id                                      ");
        	query.append("                             from tadept kk                                  ");
        	query.append("                             where 1=1                                       ");
        	query.getStringEqualQuery("kk.comp_no", ifPmSchedCommonDTO.getCompNo());
        	query.append("                              start with kk.dept_no = '"+ifPmSchedCommonDTO.getDeptNo()+"' ");
        	query.append("                              connect by prior kk.dept_id = kk.p_dept_id     ");
        	query.append("                          )                                                  ");
        }
//        
////        query.getStringEqualQuery("(SELECT aa.dept_no FROM TADEPT aa WHERE aa.comp_no = a.comp_no and aa.dept_id = a.dept_id) ", ifPmSchedCommonDTO.getDeptNo());
//        
//        /*하위부서포함하여 데이타 조회..*/
//        
        if (!ifPmSchedCommonDTO.getWkctrNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getWkctrNo()) )
        {
        	query.append("   and ISNULL(a.wkctr_id,'1') in ( select CASE a.wkctr_id WHEN NULL THEN '1' ELSE kk.wkctr_id END                                      ");
        	query.append("                             from TAWKCTR kk                                   ");
        	query.append("                             where 1=1                                         ");
        	query.getStringEqualQuery("kk.comp_no", ifPmSchedCommonDTO.getCompNo());
        	query.append("                              start with kk.wkctr_no = '"+ifPmSchedCommonDTO.getWkctrNo()+"' ");
        	query.append("                              connect by prior kk.wkctr_id = kk.p_wkctr_id     ");
        	query.append("                          )                                                    ");
        	
        	
        }
        
//        query.getStringEqualQuery("(SELECT aa.wkctr_no FROM TAWKCTR aa WHERE aa.comp_no = a.comp_no and aa.wkctr_id = a.wkctr_id)", ifPmSchedCommonDTO.getWkctrNo());
        
        query.getStringEqualQuery("e.eqctg_type", ifPmSchedCommonDTO.getEqCtgType());
        
        if (!ifPmSchedCommonDTO.getEqLocNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getEqLocNo()) )
        {
        	query.append("and a.wkor_id in (                                                                    ");
        	query.append("           select aa.wkor_id from tawoequip aa, taequipment bb, taeqloc cc            ");
        	query.append("           where aa.comp_no = bb.comp_no                                              ");
        	query.append("               and aa.equip_id = bb.equip_id                                          ");
        	query.append("               and bb.comp_no = cc.comp_no                                            ");
        	query.append("               and bb.eqloc_id = cc.eqloc_id                                          ");
        	query.append("               and cc.eqloc_id in ( SELECT kk.eqloc_id                                ");
        	query.append("                                            FROM TAEQLOC kk                           ");
        	query.append("                                            WHERE 1=1                                 ");
        	query.getStringEqualQuery("kk.comp_no", ifPmSchedCommonDTO.getCompNo());
        	query.append("                                            START wITH kk.eqloc_no = '"+ifPmSchedCommonDTO.getEqLocNo()+"' ");
        	query.append("                                            CONNECT BY PRIOR kk.eqloc_id = kk.p_eqloc_id    ");
        	query.append("                                          )                                                 ");
        	query.append("               )                                                                            ");
        }
        
    	
    	return getJdbcTemplate().queryForList(query.toString());
    }
    

    public int updatePoint(Map<String,String> map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAWOPOINT SET              ");
        query.append("  pm_point_rslt_status    = ?,    ");
        query.append("  pm_point_rep_status     = ?,    ");
        query.append("  result_value            = ?,    ");
        query.append("  remark                  = ?     ");
        query.append("WHERE wopoint_id      = ?         ");
        query.append("  AND comp_no         = ?         ");
        
        objects = new Object[] {
                convertString(map.get("pmPointRsltStatus"))
                ,convertString(map.get("pmPointRsltStatus"))
                ,convertString(map.get("resultValue"))
                ,convertString(map.get("remark"))
                ,convertString(map.get("woPointId"))
                ,convertString(map.get("compNo"))
        };

        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    public List findPointList(Map objMap, IfPmSchedCommonDTO ifPmSchedCommonDTO ) {

        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                                                    					");
        query.append("        pm_point_id,                                      					");
        query.append("        MIN(CASE rk WHEN 1 THEN woPointId END) woPointId,          			");
        query.append("        MIN(CASE rk WHEN 1 THEN stepNum END) stepNum,              			");
        query.append("        MIN(CASE rk WHEN 1 THEN eqAsmb END) eqAsmb,                			");
        query.append("        MIN(CASE rk WHEN 1 THEN CHECKPOINT END) CHECKPOINT,        			");
        query.append("        MIN(CASE rk WHEN 1 THEN checkMethod END) checkMethod,      			");
        query.append("        MIN(CASE rk WHEN 1 THEN fitBasis END) fitBasis,            			");
        query.append("        MIN(CASE rk WHEN 1 THEN checkType END) checkType,          			");
        query.append("        MIN(CASE rk WHEN 1 THEN checkMin END) checkMin,            			");
        query.append("        MIN(CASE rk WHEN 1 THEN checkBasisVal END) checkBasisVal,  			");
        query.append("        MIN(CASE rk WHEN 1 THEN checkMax END) checkMax,            			");
        query.append("        MIN(CASE rk WHEN 1 THEN uom END) uom,                      			");
        query.append("        MIN(CASE rk WHEN 1 THEN REMARK END) REMARK,                			");
        query.append("        MIN(CASE rk WHEN 1 THEN wkor_id END) wkorId,                          ");
        query.append("        MIN(CASE rk WHEN 1 THEN startDate END) startDate,                  	");
        query.append("        MIN(CASE rk WHEN 2 THEN startDate END) resultDate3,            		");
        query.append("        MIN(CASE rk WHEN 2 THEN resultValue END) resultValue3,     			");
        query.append("        MIN(CASE rk WHEN 2 THEN pmPointRsltStatus END)  pmPointRsltStatus3,   ");
        query.append("        MIN(CASE rk WHEN 3 THEN startDate END) resultDate2,            		");
        query.append("        MIN(CASE rk WHEN 3 THEN resultValue END) resultValue2,     			");
        query.append("        MIN(CASE rk WHEN 3 THEN pmPointRsltStatus END)  pmPointRsltStatus2,   ");
        query.append("        MIN(CASE rk WHEN 4 THEN startDate END) resultDate1,            		");
        query.append("        MIN(CASE rk WHEN 4 THEN resultValue END) resultValue1,     			");
        query.append("        MIN(CASE rk WHEN 4 THEN pmPointRsltStatus END)  pmPointRsltStatus1	");
        query.append("FROM (                                                    ");
        query.append("SELECT                                                    ");
        query.append("         x.wopoint_id woPointId,                          ");
        query.append("         y.step_num stepNum,                              ");
        query.append("         (SELECT description                              ");
        query.append("          FROM   TAEQASMB                                 ");
        query.append("          WHERE  eqasmb_id = y.eqasmb_id) eqAsmb,         ");
        query.append("         y.check_point CHECKPOINT,                        ");
        query.append("         y.check_method checkMethod,                      ");
        query.append("         y.fit_basis fitBasis,                            ");
        query.append("         y.check_type checkType,                          ");
//        query.append("         dbo.SFACODETODESC(y.check_type,'CHECK_TYPE','SYS','') checkType, ");
        query.append("         y.check_min checkMin,                            ");
        query.append("         y.check_basis_val checkBasisVal,                 ");
        query.append("         y.check_max checkMax,                            ");
        query.append("         y.uom,                                           ");
        query.append("         y.REMARK ,                                       ");
        query.append("         x.wkor_id,                                       ");
        query.append("         x.result_value resultValue,                      ");
        query.append("         x.pm_point_rslt_status pmPointRsltStatus,        ");
//        query.append("         dbo.SFACODETODESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','') pmPointRsltStatus,");
        query.append("         (SELECT a.start_date FROM TAWORKORDER a WHERE a.wkor_id = x.wkor_id) startDate,      ");
        query.append("         RANK() OVER (PARTITION BY y.pm_point_id ORDER BY  (SELECT a.start_date FROM TAWORKORDER a WHERE a.wkor_id = x.wkor_id) DESC) rk,     ");
        query.append("         x.pm_point_id                                    ");
        query.append("FROM     TAWOPOINT x, TAPMPOINT y                         ");
        query.append("WHERE    x.comp_no = y.comp_no                            ");
        query.append("  AND    x.pm_point_id = y.pm_point_id                    ");
//        query.getAndQuery("(SELECT a.start_date FROM TAWORKORDER a WHERE a.wkor_id = x.wkor_id)", String.valueOf(objMap.get("planDate")));
        query.append("  AND  (SELECT a.start_date FROM TAWORKORDER a WHERE a.wkor_id = x.wkor_id) <= '"+String.valueOf(objMap.get("planDate"))+"'       ");
        query.append(")        ");
        query.append("WHERE pm_point_id IN (SELECT a.pm_point_id                 ");
        query.append("                     FROM   TAWOPOINT a                   ");
        query.append("                     WHERE  1= 1                          ");
        query.getAndQuery("a.wkor_id", convertString(objMap.get("wkorId")));
        query.append("                    )                                     ");
        query.append("GROUP BY pm_point_id                                      ");

        return getJdbcTemplate().queryForList(query.toString());
    }

    public List findEquipList(Map map, IfPmSchedCommonDTO ifPmSchedCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                                                ");
        query.append("       b.item_no itemNo,                              ");
        query.append("       b.description itemName                         ");
        query.append("FROM   TAWOEQUIP a, TAEQUIPMENT b                     ");
        query.append("WHERE  a.comp_no = b.comp_no                          ");
        query.append("  AND  a.equip_id = b.equip_id                        ");
        query.getAndQuery("a.wkor_id", convertString(map.get("wkOrId")));

        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public String convertString(Object obj)
    {
        String result = String.valueOf(obj);
        if(result == "null") result = "";
        
        return result;
    }


    /**
     * PDA Point LOG
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @return 
     */
    public int insertPdaWoPoint(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXPDAWOPOINT                                                  ");
        query.append("  (cre_date,       pdawopoint_id,                                         ");
        query.append("   cre_time,       pm_point_rslt_status,                                  ");
        query.append("   result_value,   remark,                                                ");
        query.append("   wopoint_id,     comp_no,                                               ");
        query.append("   emp_no,         scan_date,                                             ");
        query.append("   scan_time,      actual_date,                                           ");
        query.append("   actual_time, user_no                                                    ");
        query.append("  )   VALUES                                                              ");
        query.append("  (CONVERT(VARCHAR, GETDATE(), 112), NEXT VALUE FOR SQAPDAWOPOINT_ID,                ");
        query.append("   REPLACE(CONVERT(VARCHAR,getdate(),108),':',''),   ?,                                       ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?,              ?,                                                     ");
        query.append("   ?, ?                                                                   ");
        query.append("  )                                                                       ");


        objects = new Object[] {
                convertString(map.get("pmPointRsltStatus")),
                convertString(map.get("resultValue")),
                convertString(map.get("remark")),
                convertString(map.get("woPointId")),
                convertString(map.get("compNo")),
                convertString(map.get("empNo")),
                convertString(map.get("scanDate")),
                convertString(map.get("scanTime")),
                convertString(map.get("actualDate")),
                convertString(map.get("actualTime")),
                convertString(map.get("userNo"))
        };
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public String getUserId(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("SELECT user_id       ");
        query.append("FROM TAUSER          ");
        query.append("WHERE comp_no = ?    ");
        query.append("AND user_no   = ?    ");


        objects = new Object[] {
                convertString(map.get("compNo")),
                convertString(map.get("userNo"))
        };

        List resultList=  getJdbcTemplate().queryForList(query.toString(),objects);
        return QuerySqlBuffer.listToString(resultList);
    }

    public int updateWorkOrder(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAWORKORDER SET                    ");
        query.append("  start_date       = ?,                   ");
        query.append("  start_time       = ?,                   ");
        query.append("  end_date         = ?,                   ");
        query.append("  end_time         = ?,                   ");
        query.append("  shift_type       = ?,                   ");
        query.append("  emp_id           = (SELECT a.emp_id FROM TAEMP a WHERE a.emp_no = ? AND a.comp_no = ? ),  ");
        query.append("  work_time        = ?                    ");
        query.append("WHERE wkor_id      = ?                    ");
        query.append("    and comp_no    = ?                    ");

        
        objects = new Object[] {
        		convertString(map.get("startDate")),
        		convertString(map.get("startTime")),
        		convertString(map.get("endDate")),
        		convertString(map.get("endTime")),
                convertString(map.get("shiftType")),
                convertString(map.get("empNo")),
                convertString(map.get("compNo")),
                convertString(map.get("workTime")),
                convertString(map.get("wkOrId")),
                convertString(map.get("compNo"))
        };

        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
//    public static void main(String[] args) throws Exception {
//        String workTime = "";
//        String startDate = "";
//        String startTime = ""; //5분전 없을경우
//        String endDate = "20160102";
//        String endTime = "1103";
//        
//        if(endDate.length() == 8 && endTime.length() == 4) 
//        {
//            //끝나는 시간
//            Calendar endDay = new GregorianCalendar( ); 
//            endDay.set(Integer.parseInt(endDate.substring(0, 4)), Integer.parseInt(endDate.substring(4,6)), 
//                    Integer.parseInt(endDate.substring(6,8)), Integer.parseInt(endTime.substring(0,2)), 
//                    Integer.parseInt(endTime.substring(2,4)));
//
//            //시작시간
//            GregorianCalendar today = new GregorianCalendar( ); 
//            
//            if("".equals(startTime))
//            {
//                GregorianCalendar today2 = new GregorianCalendar( );   
//                today2 = (GregorianCalendar)endDay.clone();
//                
//                today2.add(today2.MINUTE, -5);
//                
//                today = today2;
//            }
//            else
//            {
//                //시작시간
//                today.set(Integer.parseInt(startDate.substring(0, 4)), Integer.parseInt(startDate.substring(4,6)), 
//                        Integer.parseInt(startDate.substring(6,8)), Integer.parseInt(startTime.substring(0,2)), 
//                        Integer.parseInt(startTime.substring(2,4)));
//            }
//
//            workTime = (endDay.getTimeInMillis()- today.getTimeInMillis())/60000 + "";
//
//            String eYear = endDay.get(Calendar.YEAR)+"";
//            String eMonth = (endDay.get(Calendar.MONTH)+"").length() ==1?"0"+endDay.get(Calendar.MONTH):endDay.get(Calendar.MONTH)+"";
//            String eDay = (endDay.get(Calendar.DATE)+"").length()==1?"0"+endDay.get(Calendar.DATE):endDay.get(Calendar.DATE)+"";
//            String eHour =(endDay.get(Calendar.HOUR_OF_DAY )+"").length()==1?"0"+endDay.get(Calendar.HOUR_OF_DAY):endDay.get(Calendar.HOUR_OF_DAY)+"";
//            String eMinute = (endDay.get(Calendar.MINUTE)+"").length()==1?"0"+endDay.get(Calendar.MINUTE):endDay.get(Calendar.MINUTE)+"";
//            
//            String sYear = today.get(Calendar.YEAR)+"";
//            String sMonth = (today.get(Calendar.MONTH)+"").length() ==1?"0"+today.get(Calendar.MONTH):today.get(Calendar.MONTH)+"";
//            String sDay = (today.get(Calendar.DATE)+"").length()==1?"0"+today.get(Calendar.DATE):today.get(Calendar.DATE)+"";
//            String sHour =(today.get(Calendar.HOUR_OF_DAY)+"").length()==1?"0"+today.get(Calendar.HOUR_OF_DAY):today.get(Calendar.HOUR_OF_DAY)+"";
//            String sMinute = (today.get(Calendar.MINUTE)+"").length()==1?"0"+today.get(Calendar.MINUTE):today.get(Calendar.MINUTE)+"";
//         
//            System.out.println(sHour+"  "+sMinute+"  "+eHour+"  "+eMinute+ "   "+workTime);
//            
//        }
//        
//        
//    }


	public int updateWoCraft(Map map) 
	{
		/*QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects;

        query.append("UPDATE TAWOCRAFT SET                      ");
        query.append("  start_date       = ?,                   ");
        query.append("  start_time       = ?,                   ");
        query.append("  end_date         = ?,                   ");
        query.append("  end_time         = ?,                   ");
        query.append("  work_time        = ?                    ");
        query.append("WHERE wkor_id      = ?                    ");
        query.append("  AND emp_id       = (SELECT a.emp_id FROM TAEMP a WHERE a.emp_no = ? AND a.comp_no = ?)     ");

        
        objects = new Object[] {
        		convertString(map.get("startDate")),
        		convertString(map.get("startTime")),
        		convertString(map.get("endDate")),
        		convertString(map.get("endTime")),
                convertString(map.get("workTime")),
                convertString(map.get("wkOrId")),
                convertString(map.get("empNo")),
                convertString(map.get("compNo"))
        };

        
        return getJdbcTemplate().update(query.toString(), getObject(objects));*/
	    QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
        
        query.append("DECLARE @t1 TABLE( 																					");
        query.append("	compNo NVARCHAR(1000), 																				");
        query.append("	wkorId NVARCHAR(1000), 																				");
        query.append("	empId NVARCHAR(1000), 																				");
        query.append("	empNo NVARCHAR(1000), 																				");
        query.append("	startDate NVARCHAR(1000), 																			");
        query.append("	startTime NVARCHAR(1000), 																			");
        query.append("	endDate NVARCHAR(1000), 																			");
        query.append("	endTime NVARCHAR(1000), 																			");
        query.append("	workTime NVARCHAR(1000), 																			");
        query.append("	remark NVARCHAR(1000) 																				");
        query.append(") 																									");
        query.append(" 																										");
        query.append("INSERT INTO @t1 VALUES(?,?,(SELECT a.emp_id FROM TAEMP a WHERE a.emp_no = ? AND a.comp_no = ?),?,?,?,?,?,?,?) ");
        query.append(" 																										");
        query.append("IF EXISTS( 																							");
        query.append("SELECT 1 																								");
        query.append("  FROM TAWOCRAFT a JOIN @t1 b 																		");
        query.append("    ON a.comp_no = b.compNo             																");
        query.append("   AND a.wkor_id = b.wkOrId             																");
        query.append("   AND a.emp_id  = b.empId  																			");
        query.append(") 																									");
        query.append("    BEGIN 																							");
        query.append("        UPDATE TAWOCRAFT SET  																		");
        query.append("              start_date = b.startDate,                                                  				");
        query.append("              end_date = b.endDate,                                                      				");
        query.append("              start_time = b.startTime,                                                  				");
        query.append("              end_time = b.endTime,                                                     	 			");
        query.append("              work_time = b.workTime,                                                    				");
        query.append("              remark = b.remark  																		");
        query.append("          FROM TAWOCRAFT a JOIN @t1 b 																");
        query.append("            ON a.comp_no = b.compNo             														");
        query.append("           AND a.wkor_id = b.wkOrId             														");
        query.append("           AND a.emp_id  = b.empId       																");
        query.append("    END 																								");
        query.append("ELSE 																									");
        query.append("    BEGIN 																							");
        query.append("        INSERT INTO TAWOCRAFT(comp_no,          wocraft_id,        wkor_id,           emp_id,         ");
        query.append("                              start_date,       start_time,        end_date,          end_time,       ");
        query.append("                              remark,           work_time                                           )	");
        query.append("        SELECT  b.compNo,     NEXT VALUE FOR SQAWOCRAFT_ID,    b.wkOrId,            b.empId,          ");
        query.append("                b.startDate,  b.startTime,                    b.endDate,           b.endTime,         ");
        query.append("                b.remark,     b.workTime 																");
        query.append("          FROM @t1 b 																					");
        query.append("    END 																								");
        
        objects = new Object[] {
                convertString(map.get("compNo")),
                convertString(map.get("wkOrId")),
                convertString(map.get("empNo")),
                convertString(map.get("compNo")),
                convertString(map.get("empNo")),
                convertString(map.get("startDate")),
                convertString(map.get("startTime")),
                convertString(map.get("endDate")),
                convertString(map.get("endTime")),
                convertString(map.get("workTime")),
                convertString(map.get("remark"))
        };
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
	}


	public List findPointList(String wkorStr, IfPmSchedCommonDTO ifPmSchedCommonDTO) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                                                    ");
        query.append("        MAX(wkor_id) wkorId,                              ");
        query.append("        pm_point_id,                                      ");
        query.append("        MIN(CASE rk WHEN 1 THEN woPointId END) woPointId,          ");
        query.append("        MIN(CASE rk WHEN 1 THEN stepNum END) stepNum,              ");
        query.append("        MIN(CASE rk WHEN 1 THEN eqAsmb END) eqAsmb,                ");
        query.append("        MIN(CASE rk WHEN 1 THEN CHECKPOINT END) CHECKPOINT,        ");
        query.append("        MIN(CASE rk WHEN 1 THEN checkMethod END) checkMethod,      ");
        query.append("        MIN(CASE rk WHEN 1 THEN fitBasis END) fitBasis,            ");
        query.append("        MIN(CASE rk WHEN 1 THEN checkType END) checkType,          ");
        query.append("        MIN(CASE rk WHEN 1 THEN checkMin END) checkMin,            ");
        query.append("        MIN(CASE rk WHEN 1 THEN checkBasisVal END) checkBasisVal,  ");
        query.append("        MIN(CASE rk WHEN 1 THEN checkMax END) checkMax,            ");
        query.append("        MIN(CASE rk WHEN 1 THEN uom END) uom,                      ");
        query.append("        MIN(CASE rk WHEN 1 THEN REMARK END) REMARK,                ");
        query.append("        MIN(CASE rk WHEN 1 THEN wkor_id END) wkorId,               ");
        query.append("        MIN(CASE rk WHEN 1 THEN startDate END) startDate,          ");
        query.append("        MIN(CASE rk WHEN 2 THEN startDate END) resultDate3,        ");
        query.append("        MIN(CASE rk WHEN 2 THEN resultValue END) resultValue3,     ");
        query.append("        MIN(CASE rk WHEN 2 THEN pmPointRsltStatus END)  pmPointRsltStatus3,	");
        query.append("        MIN(CASE rk WHEN 3 THEN startDate END) resultDate2,        ");
        query.append("        MIN(CASE rk WHEN 3 THEN resultValue END) resultValue2,     ");
        query.append("        MIN(CASE rk WHEN 3 THEN pmPointRsltStatus END)  pmPointRsltStatus2,	");
        query.append("        MIN(CASE rk WHEN 4 THEN startDate END) resultDate1,        ");
        query.append("        MIN(CASE rk WHEN 4 THEN resultValue END) resultValue1,     ");
        query.append("        MIN(CASE rk WHEN 4 THEN pmPointRsltStatus END)  pmPointRsltStatus1	");
        query.append("FROM (                                                    ");
        query.append("SELECT                                                    ");
        query.append("         x.wopoint_id woPointId,                          ");
        query.append("         y.step_num stepNum,                              ");
        query.append("         (SELECT description                              ");
        query.append("          FROM   TAEQASMB                                 ");
        query.append("          WHERE  eqasmb_id = y.eqasmb_id) eqAsmb,         ");
        query.append("         y.check_point CHECKPOINT,                        ");
        query.append("         y.check_method checkMethod,                      ");
        query.append("         y.fit_basis fitBasis,                            ");
        query.append("         y.check_type checkType,                          ");
//        query.append("         dbo.SFACODETODESC(y.check_type,'CHECK_TYPE','SYS','') checkType, ");
        query.append("         y.check_min checkMin,                            ");
        query.append("         y.check_basis_val checkBasisVal,                 ");
        query.append("         y.check_max checkMax,                            ");
        query.append("         y.uom,                                           ");
        query.append("         y.REMARK ,                                       ");
        query.append("         x.wkor_id,                                       ");
        query.append("         x.result_value resultValue,                      ");
        query.append("         x.pm_point_rslt_status pmPointRsltStatus,        ");
//        query.append("         dbo.SFACODETODESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','') pmPointRsltStatus,");
        query.append("         (SELECT a.start_date FROM TAWORKORDER a WHERE a.wkor_id = x.wkor_id) startDate,      ");
        query.append("         RANK() OVER (PARTITION BY y.pm_point_id ORDER BY  (SELECT a.start_date FROM TAWORKORDER a WHERE a.wkor_id = x.wkor_id) DESC) rk,     ");
        query.append("         x.pm_point_id                                    ");
        query.append("FROM     TAWOPOINT x, TAPMPOINT y                         ");
        query.append("WHERE    x.comp_no = y.comp_no                            ");
        query.append("  AND    x.pm_point_id = y.pm_point_id                    ");
        query.append("  AND    x.wkor_id IN ("+wkorStr+")");
//        query.getAndQuery("(SELECT a.start_date FROM TAWORKORDER a WHERE a.wkor_id = x.wkor_id)", String.valueOf(objMap.get("planDate")));
//        query.append("  AND  (SELECT a.start_date FROM TAWORKORDER a WHERE a.wkor_id = x.wkor_id) <= '"+String.valueOf(objMap.get("planDate"))+"'       ");
        query.append(")        ");
//        query.append("WHERE pm_point_id IN (SELECT a.pm_point_id                 ");
//        query.append("                     FROM   TAWOPOINT a                   ");
//        query.append("                     WHERE  1= 1                          ");
//        query.append("a.wkor_id", convertString(objMap.get("wkorId")));
//        query.append("                    )                                     ");
        query.append("GROUP BY pm_point_id                                      ");

        return getJdbcTemplate().queryForList(query.toString());
	}


	public List findEquipList(String wkorStr, IfPmSchedCommonDTO ifPmSchedCommonDTO) {
		QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT                                                ");
        query.append("       a.wkor_id wkorId,                              ");
        query.append("       b.item_no itemNo,                              ");
        query.append("       b.description itemName                         ");
        query.append("FROM   TAWOEQUIP a, TAEQUIPMENT b                     ");
        query.append("WHERE  a.comp_no = b.comp_no                          ");
        query.append("  AND  a.equip_id = b.equip_id                        ");
        query.append("  AND  a.wkor_id IN ("+wkorStr+")");
//        query.getAndQuery("a.wkor_id", convertString(map.get("wkOrId")));

        return getJdbcTemplate().queryForList(query.toString());
	}

	public void updatePmSched(Map map) 
	{
		QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMSCHED	 SET								");
    	query.append("	pmsched_status		= 'C'							");
    	query.append("	,actual_date		= ?								");
    	query.append("	,actual_time		= ?								");
    	query.append("	,check_by			= (SELECT a.emp_id FROM TAEMP a WHERE a.emp_no = ? AND a.comp_no = ? )");
    	query.append("WHERE wkor_id	 		= ?								");
    	query.append("  AND comp_no			= ?								");
    	
    	Object[] objects = new Object[] {
    			convertString(map.get("startDate")),
                convertString(map.get("startTime")),
                convertString(map.get("empNo")),
                convertString(map.get("compNo")),
                convertString(map.get("wkOrId")),
                convertString(map.get("compNo"))
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public List findAll4WoSchedList(IfPmSchedCommonDTO ifPmSchedCommonDTO) {

		QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT                                                                                                               ");
    	query.append("         a.wkor_id                                                                                      as wkorId    ");
    	query.append("        ,a.description                                                                                  as woTitle   ");
    	query.append("        ,e.item_no                                                                                      as itemNo    ");
    	query.append("        ,e.description                                                                                  as itemDesc  ");
    	query.append("        ,(SELECT aa.dept_no                                                                                          ");
    	query.append("         FROM TADEPT aa                                                                                              ");
    	query.append("         WHERE a.comp_no = aa.comp_no                                                                                ");
    	query.append("             and a.dept_id = aa.dept_id)                                                                as deptNo    ");
    	query.append("        ,g.cycle                                                                                                     ");
    	query.append("        ,dbo.SFACODETODESC(g.period_type,'PERIOD_TYPE','SYS',a.comp_no)     as periodType                            ");
    	query.append("        ,a.wkor_date                                                                                    as planDate  ");
    	query.append("        ,b.wopoint_id                                                                                   as woPointId ");
    	query.append("        ,c.step_num                                                                                     as stepNum   ");
    	query.append("        ,c.check_point                                                                                  as checkPoint    ");
    	query.append("        ,c.eqasmb_id                                                                                    as eqAsmb        ");
    	query.append("        ,c.fit_basis                                                                                    as fitBasis      ");
    	query.append("        ,c.check_method                                                                                 as checkMethod   ");
    	query.append("        ,c.check_type                                                                                   as checkType     ");
    	query.append("        ,c.check_basis_val                                                                              as checkBasisVal ");
    	query.append("        ,c.check_min                                                                                    as checkMin      ");
    	query.append("        ,c.check_max                                                                                    as checkMax      ");
    	query.append("        ,c.uom                                                                                          as uom           ");
    	query.append("        ,h.result_status1                                          as PMPOINTRSLTSTATUS1                                 ");
    	query.append("        ,h.result_status2                                          as PMPOINTRSLTSTATUS2                                 ");
    	query.append("        ,h.result_status3                                          as PMPOINTRSLTSTATUS3                                 ");
    	query.append("        ,h.result_value1                                           as RESULTVALUE1                                       ");
    	query.append("        ,h.result_value2                                           as RESULTVALUE2                                       ");
    	query.append("        ,h.result_value3                                           as RESULTVALUE3                                       ");
    	query.append("        ,h.work_date1                                              as RESULTDATE1                                        ");
    	query.append("        ,h.work_date2                                              as RESULTDATE2                                        ");
    	query.append("        ,h.work_date3                                              as RESULTDATE3                                        ");
    	query.append("from taworkorder4wp a ,tawopoint4wp b, tawoequip4wp d, taequipment e, tapmlst g, tapmpoint c LEFT OUTER JOIN tapmpointhist h                  ");
    	query.append("    ON c.comp_no = h.comp_no                                                                                       ");
    	query.append("    and c.pm_point_id = h.pm_point_id                                                                                ");
    	query.append("where 1=1                                                                                                               ");
    	query.append("    and a.comp_no = b.comp_no                                                                                           ");
    	query.append("    and b.comp_no = c.comp_no                                                                                           ");
    	query.append("    and c.comp_no = d.comp_no                                                                                           ");
    	query.append("    and d.comp_no = e.comp_no                                                                                           ");
    	query.append("    and e.comp_no = g.comp_no                                                                                           ");
    	query.append("    and a.wkor_id = d.wkor_id                                                                                           ");
    	query.append("    and a.wkor_id = b.wkor_id                                                                                           ");
    	query.append("    and c.pm_id = g.pm_id                                                                                               ");
    	query.append("    and d.equip_id = e.equip_id                                                                                         ");
    	query.append("    and b.pm_point_id = c.pm_point_id                                                                                   ");
    	query.append("    and a.wo_type = 'PMI'                                                                      ");
    	
//    	query.append("SELECT                                                                                                               ");
//    	query.append("         a.wkor_id                                                                                      as wkorId    ");
//    	query.append("        ,a.description                                                                                  as woTitle   ");
//    	query.append("        ,e.item_no                                                                                      as itemNo    ");
//    	query.append("        ,e.description                                                                                  as itemDesc  ");
//    	query.append("        ,(SELECT aa.dept_no                                                                                          ");
//    	query.append("         FROM TADEPT aa                                                                                              ");
//    	query.append("         WHERE a.comp_no = aa.comp_no                                                                                ");
//    	query.append("             and a.dept_id = aa.dept_id)                                                                as deptNo    ");
//    	query.append("        ,g.cycle                                                                                                     ");
//    	query.append("        ,SFACODETODESC(g.period_type,'PERIOD_TYPE','SYS',a.comp_no)     as periodType                                ");
//    	query.append("        ,a.wkor_date                                                                                    as planDate  ");
//    	query.append("        ,b.wopoint_id                                                                                   as woPointId ");
//    	query.append("        ,c.step_num                                                                                     as stepNum   ");
//    	query.append("        ,c.check_point                                                                                  as checkPoint    ");
//    	query.append("        ,c.eqasmb_id                                                                                    as eqAsmb        ");
//    	query.append("        ,c.fit_basis                                                                                    as fitBasis      ");
//    	query.append("        ,c.check_method                                                                                 as checkMethod   ");
//    	query.append("        ,c.check_type                                                                                   as checkType     ");
//    	query.append("        ,c.check_basis_val                                                                              as checkBasisVal ");
//    	query.append("        ,c.check_min                                                                                    as checkMin      ");
//    	query.append("        ,c.check_max                                                                                    as checkMax      ");
//    	query.append("        ,c.uom                                                                                          as uom           ");
//    	query.append("        ,''                                          as PMPOINTRSLTSTATUS1                                 ");
//    	query.append("        ,''                                          as PMPOINTRSLTSTATUS2                                 ");
//    	query.append("        ,''                                          as PMPOINTRSLTSTATUS3                                 ");
//    	query.append("        ,''                                           as RESULTVALUE1                                       ");
//    	query.append("        ,''                                           as RESULTVALUE2                                       ");
//    	query.append("        ,''                                           as RESULTVALUE3                                       ");
//    	query.append("        ,''                                              as RESULTDATE1                                        ");
//    	query.append("        ,''                                              as RESULTDATE2                                        ");
//    	query.append("        ,''                                              as RESULTDATE3                                        ");
//    	query.append("from taworkorder a ,tawopoint b,  tapmpoint c, tawoequip d, taequipment e, tapmlst g                  ");
//    	query.append("where 1=1                                                                                                               ");
//    	query.append("    and a.comp_no = b.comp_no                                                                                           ");
//    	query.append("    and a.wkor_id = b.wkor_id                                                                                           ");
//    	query.append("    and b.comp_no = c.comp_no                                                                                           ");
//    	query.append("    and b.pm_point_id = c.pm_point_id                                                                                   ");
//    	query.append("    and c.comp_no = d.comp_no                                                                                           ");
//    	query.append("    and a.wkor_id = d.wkor_id                                                                                           ");
//    	query.append("    and d.comp_no = e.comp_no                                                                                           ");
//    	query.append("    and d.equip_id = e.equip_id                                                                                         ");
//    	query.append("    and c.comp_no = g.comp_no                                                                                           ");
//    	query.append("    and c.pm_id = g.pm_id                                                                                               ");
//    	query.append("    and a.wo_type = 'PMI'                                                                      ");
    	
    	
    	query.getStringEqualQuery("a.comp_no", ifPmSchedCommonDTO.getCompNo());
    	query.getStringEqualQuery("a.wo_status", "P");  //작업대기
    	
    	//Y, M인경우 매월 1일부터 , W이면 매주 월요일 부터 검색을 진행함.. 모든 작업을  현재 1달 범위에서 진행한다는 조건임.
    	//query.append("  and a.wkor_date >= (case when g.period_type = 'Y' then  to_char(trunc(to_date('"+ifPmSchedCommonDTO.getPlanFromDate()+"','yyyymmdd'),'year'),'yyyymmdd')                ");
    	
    	query.append("  and a.wkor_date >= (case when g.period_type in('Y', 'M') then  to_char(trunc(to_date('"+ifPmSchedCommonDTO.getPlanFromDate()+"','yyyymmdd'),'month'),'yyyymmdd') ");
    	query.append("                           when g.period_type = 'W' then  to_char(trunc(to_date('"+ifPmSchedCommonDTO.getPlanFromDate()+"','yyyymmdd'), 'iw'),'yyyymmdd')   ");
    	query.append("                           when g.period_type = 'D'  then '"+ifPmSchedCommonDTO.getPlanFromDate()+"'                                                        ");
    	query.append("                      end)                                                                                                                                     ");
//    	query.append("  and a.wkor_date >=  '"+ifPmSchedCommonDTO.getPlanFromDate()+"'                                                                                                            ");

    	query.append("  and a.wkor_date <=  '"+ifPmSchedCommonDTO.getPlanToDate()+"'                                                                                                            ");

    	
        //query.getAndDateQuery("a.wkor_date", ifPmSchedCommonDTO.getPlanFromDate(), ifPmSchedCommonDTO.getPlanToDate());
        /*하위부서포함하여 데이타 조회..*/
        
        if (!ifPmSchedCommonDTO.getDeptNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getDeptNo()) )
        {
        	query.append("   and a.dept_id in ( select kk.dept_id                                      ");
        	query.append("                             from tadept kk                                  ");
        	query.append("                             where 1=1                                       ");
        	query.getStringEqualQuery("kk.comp_no", ifPmSchedCommonDTO.getCompNo());
        	query.append("                              start with kk.dept_no = '"+ifPmSchedCommonDTO.getDeptNo()+"' ");
        	query.append("                              connect by prior kk.dept_id = kk.p_dept_id     ");
        	query.append("                          )                                                  ");
        }
//        
////        query.getStringEqualQuery("(SELECT aa.dept_no FROM TADEPT aa WHERE aa.comp_no = a.comp_no and aa.dept_id = a.dept_id) ", ifPmSchedCommonDTO.getDeptNo());
//        
//        /*하위부서포함하여 데이타 조회..*/
//        
        if (!ifPmSchedCommonDTO.getWkctrNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getWkctrNo()) )
        {
        	query.append("   and ISNULL(a.wkctr_id,'1') in ( select CASE a.wkctr_id WHEN NULL THEN '1' ELSE kk.wkctr_id END                                      ");
        	query.append("                             from TAWKCTR kk                                   ");
        	query.append("                             where 1=1                                         ");
        	query.getStringEqualQuery("kk.comp_no", ifPmSchedCommonDTO.getCompNo());
        	query.append("                              start with kk.wkctr_no = '"+ifPmSchedCommonDTO.getWkctrNo()+"' ");
        	query.append("                              connect by prior kk.wkctr_id = kk.p_wkctr_id     ");
        	query.append("                          )                                                    ");
        	
        	
        }
        
//        query.getStringEqualQuery("(SELECT aa.wkctr_no FROM TAWKCTR aa WHERE aa.comp_no = a.comp_no and aa.wkctr_id = a.wkctr_id)", ifPmSchedCommonDTO.getWkctrNo());
        
        query.getStringEqualQuery("e.eqctg_type", ifPmSchedCommonDTO.getEqCtgType());
        
        if (!ifPmSchedCommonDTO.getEqLocNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getEqLocNo()) )
        {
        	query.append("and a.wkor_id in (                                                                    ");
        	query.append("           select aa.wkor_id from tawoequip aa, taequipment bb, taeqloc cc            ");
        	query.append("           where aa.comp_no = bb.comp_no                                              ");
        	query.append("               and aa.equip_id = bb.equip_id                                          ");
        	query.append("               and bb.comp_no = cc.comp_no                                            ");
        	query.append("               and bb.eqloc_id = cc.eqloc_id                                          ");
        	query.append("               and cc.eqloc_id in ( SELECT kk.eqloc_id                                ");
        	query.append("                                            FROM TAEQLOC kk                           ");
        	query.append("                                            WHERE 1=1                                 ");
        	query.getStringEqualQuery("kk.comp_no", ifPmSchedCommonDTO.getCompNo());
        	query.append("                                            START wITH kk.eqloc_no = '"+ifPmSchedCommonDTO.getEqLocNo()+"' ");
        	query.append("                                            CONNECT BY PRIOR kk.eqloc_id = kk.p_eqloc_id    ");
        	query.append("                                          )                                                 ");
        	query.append("               )                                                                            ");
        }
        
    	
    	return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public List find4WoSchedList(IfPmSchedCommonDTO ifPmSchedCommonDTO) {

		QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT													");
        query.append("        x.wkor_id                        as wkOrId,		");
        query.append("        x.description                    as woTitle,		");
        query.append("        x.wkor_date                      as planDate,	   	");
        query.append("        (SELECT a.dept_no									");
        query.append("         FROM TADEPT a									");
        query.append("         WHERE a.dept_id = x.dept_id)    as deptNo,	    ");
        query.append("        (SELECT a.period_type								");
        query.append("         FROM TAPMLST a									");
        query.append("         WHERE a.pm_id = x.pm_id)        as periodType,	");
        query.append("         (SELECT a.cycle									");
        query.append("          FROM TAPMLST a									");
        query.append("         WHERE a.pm_id = x.pm_id)        as cycle			");
        query.append("FROM taworkorder4wp x										");
        query.append("WHERE  1 = 1												");
        query.getStringEqualQuery("x.comp_no", ifPmSchedCommonDTO.getCompNo());
        query.getStringEqualQuery("x.wo_status", "P");  //작업대기
        query.append("    and  (x.pm_type = 'INS' or x.wo_type = 'PMI')         ");
        query.getAndDateQuery("x.wkor_date", ifPmSchedCommonDTO.getPlanFromDate(), ifPmSchedCommonDTO.getPlanToDate());
      
        if (!ifPmSchedCommonDTO.getDeptNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getDeptNo()) )
        {
	        query.append("AND x.dept_id IN (SELECT b.dept_id                            			");
	        query.append("                  FROM   TADEPT  b                                		");
	        query.append("                  WHERE comp_no = x.comp_no                 				");
	        query.append("                  START wITH dept_no = '"+ifPmSchedCommonDTO.getDeptNo()+"'       ");
	        query.append("                  CONNECT BY PRIOR dept_id = p_dept_id         			");
	        query.append("                 )         												");
        }
        
        if (!ifPmSchedCommonDTO.getWkctrNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getWkctrNo()) )
        {
	        query.append("AND ISNULL(x.wkctr_id,'1') IN (SELECT CASE x.wkctr_id WHEN NULL THEN '1' ELSE b.wkctr_id END	");
	        query.append("                   FROM   TAWKCTR  b                                		");
	        query.append("                   WHERE  comp_no = x.comp_no                 			");
	        query.append("                   START  WITH wkctr_no = '"+ifPmSchedCommonDTO.getWkctrNo()+"'       ");
	        query.append("                   CONNECT BY PRIOR wkctr_id = p_wkctr_id         		");
	        query.append("                  )         												");
        }
        
//        query.getStringEqualQuery("(SELECT a.dept_no FROM TADEPT a WHERE a.comp_no = x.comp_no and a.dept_id = x.dept_id)", ifPmSchedCommonDTO.getDeptNo());
//        query.getStringEqualQuery("(SELECT a.wkctr_no FROM TAWKCTR a WHERE a.comp_no = x.comp_no and a.wkctr_id = x.wkctr_id)", ifPmSchedCommonDTO.getWkctrNo());
        if (!ifPmSchedCommonDTO.getEqCtgType().equals("null") && !"".equals(ifPmSchedCommonDTO.getEqCtgType()) )
        {
        	query.append(" and x.wkor_id in (select aa.wkor_id   												");
        	query.append("                   from tawoequip aa, taequipment bb 									");
        	query.append("                   where aa.comp_no = bb.comp_no                                  	");
        	query.append("                         and aa.equip_id=bb.equip_id      	                        ");
        	query.getStringEqualQuery("bb.eqctg_type", ifPmSchedCommonDTO.getEqCtgType());
        	query.append("                   )                                      	                        ");
        }
        
        if (!ifPmSchedCommonDTO.getEqLocNo().equals("null") && !"".equals(ifPmSchedCommonDTO.getEqLocNo()) )
        {
        	query.append("and x.wkor_id in (                                                                    ");
        	query.append("           select aa.wkor_id from tawoequip aa, taequipment bb, taeqloc cc            ");
        	query.append("           where aa.comp_no = bb.comp_no                                              ");
        	query.append("               and aa.equip_id = bb.equip_id                                          ");
        	query.append("               and bb.comp_no = cc.comp_no                                            ");
        	query.append("               and bb.eqloc_id = cc.eqloc_id                                          ");
        	query.append("               and cc.eqloc_id in ( SELECT eqloc_id                                   ");
        	query.append("                                            FROM TAEQLOC                              ");
        	query.append("                                            WHERE 1=1                                 ");
        	query.getStringEqualQuery("comp_no", ifPmSchedCommonDTO.getCompNo());
        	query.append("                                            START wITH eqloc_no = '"+ifPmSchedCommonDTO.getEqLocNo()+"' ");
        	query.append("                                            CONNECT BY PRIOR eqloc_id = p_eqloc_id    ");
        	query.append("                                          )                                           ");
        	query.append("               )                                                                      ");
        }
        
        return getJdbcTemplate().queryForList(query.toString());
	}

	@Override
	public int mergeAbnormalRslt(Map map) {

		QueryBuffer query = new QueryBuffer();
    	
    	query.append("MERGE INTO TAWONGPOINT a																						");
    	query.append("USING(	SELECT 	? woPointId,																				");
    	query.append("					? wkor_id,																					");
    	query.append("					(select TOP 1 pm_point_id  from tawopoint where wopoint_id = ?) pm_point_id,	    		");
    	query.append("					? pm_point_rslt_status,																		");
    	query.append("					? result_value,																				");
    	query.append("					? remark,																					");
    	query.append("					? compNo																					");
    	query.append("		) b																										");
    	query.append("ON(	a.comp_no = b.compNo																					");
    	query.append("	AND a.wopoint_id = b.woPointId	)																			");
    	query.append("WHEN MATCHED THEN																								");
    	query.append("	UPDATE SET 	a.pm_point_rslt_status = b.pm_point_rslt_status,												");
    	query.append("				a.pm_point_rep_status = b.pm_point_rslt_status,													");
    	query.append("				a.result_value = b.result_value,																");
    	query.append("				a.remark = b.remark																				");
    	query.append("WHEN NOT MATCHED THEN																							");
    	query.append("	INSERT (comp_no,				wopoint_id,	wkor_id,		pm_point_id, 		pm_point_rslt_status,		");
    	query.append("			pm_point_rep_status, 	result_value,				remark									)		");
    	query.append("	VALUES (b.compNo,			b.woPointId,		b.wkor_id,			b.pm_point_id,		b.pm_point_rslt_status,	");
    	query.append("			b.pm_point_rslt_status,	b.result_value,	b.remark								               );	");
    	
    	Object[] objects = new Object[] {
    			convertString(map.get("woPointId")),
    			convertString(map.get("wkOrId")),
    			convertString(map.get("woPointId")),
    			convertString(map.get("pmPointRsltStatus")),
    			convertString(map.get("resultValue"))
    			,convertString(map.get("remark"))
    			,convertString(map.get("compNo"))
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
	}

	@Override
	public void deleteAbnormalRslt(Map map) {
		// TODO Auto-generated method stub
		
	}
    
}