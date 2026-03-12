package intf.enhance.dymos.pda.maworesult.dao.oraImpl;

import intf.enhance.dymos.pda.maworesult.dao.IfWoResultMstrListDAO;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;

/**
 * 작업결과 - 목록 dao
 * @author  kim21017
 * @version $Id: IfWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="ifWoResultMstrListDAOTarget"
 * @spring.txbn id="ifWoResultMstrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfWoResultMstrListDAOOraImpl extends BaseJdbcDaoSupportOra implements IfWoResultMstrListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: IfWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param map
     * @return List
     */
    public List findWoResultMstrList(Map map)
    {
        QueryBuffer query = new QueryBuffer();

        String woType = convertString(map.get("woType"));
        
        query.append("SELECT													");
        query.append("        x.comp_no                        as compNo,       ");
        query.append("        x.wkor_id                        as wkOrId,		");
        query.append("        x.wo_no                          as woNo,			");
        query.append("        x.description                    as woTitle,		");
        query.append("        x.wo_type                        as woType,       ");
        query.append("        x.pm_type                        as pmType,       ");
        query.append("       (SELECT dept_no									");
        query.append("        FROM   TADEPT										");
        query.append("        WHERE  comp_no = x.comp_no						");
        query.append("          AND  dept_id = x.dept_id)      as deptNo,		");
        query.append("        (SELECT description								");
        query.append("         FROM   TADEPT									");
        query.append("         WHERE  comp_no = x.comp_no						");
        query.append("           AND  dept_id = x.dept_id)     as deptName,  	");
        query.append("        (SELECT a.emp_no                                  ");
        query.append("         FROM   TAEMP a                                   ");
        query.append("         WHERE  a.emp_id = x.emp_id)     as empNo,        ");
        query.append("         (SELECT a.emp_name                               ");
        query.append("          FROM   TAEMP a                                  ");
        query.append("          WHERE  a.emp_id = x.emp_id)    as empName,      ");
        query.append("        x.start_date                     as startDate,	");
        query.append("        x.start_time                     as startTime,	");
        query.append("        x.end_date                       as endDate,		");
        query.append("        x.end_time                       as endTime,		");
        query.append("        z.ca_cd                          as caCode,		");
        query.append("        z.ca_desc                        as caName,		");
        query.append("        z.mo_cd                          as moCode,		");
        query.append("        z.mo_desc                        as moName,		");
        query.append("        z.re_cd                          as reCode,		");
        query.append("        z.re_desc                        as \"RENAME\",   ");
        query.append("        x.perform          			   as perform	    ");
        query.append("FROM   TAWORKORDER x, TAWOFAIL z							");
        query.append("WHERE  1=1												");
        query.append("  AND  x.comp_no = z.comp_no(+)                			");
        query.append("  AND  x.wkor_id = z.wkor_id(+)                 			");
        query.append("  AND  x.wo_type NOT IN ('PMI')                           ");    //점검이 아닌 모든 Work Order
        query.append("  AND  x.pm_type NOT IN ('INS')                           ");    //점검이 아닌 모든 Work Order
        query.getStringEqualQuery("x.comp_no", convertString(map.get("compNo")));
        query.getStringEqualQuery("x.wo_status", "P");                                 //작업대기
        query.getAndDateQuery("x.wkor_date",convertString(map.get("woFromDate")), convertString(map.get("woToDate")));
        
        if (!convertString(map.get("wkCtrNo")).equals("null") && !"".equals(convertString(map.get("wkCtrNo"))) )
        {
	        query.append("AND NVL(x.wkctr_id, '1') IN (SELECT NVL2(x.wkctr_id,b.wkctr_id, '1')                            			");
	        query.append("                   FROM   TAWKCTR  b                                		");
	        query.append("                   WHERE  comp_no = x.comp_no                 			");
	        query.append("                   START  WITH wkctr_no = '"+convertString(map.get("wkCtrNo"))+"'       ");
	        query.append("                   CONNECT BY PRIOR wkctr_id = p_wkctr_id         		");
	        query.append("                  )         												");
        }
        
        if (!convertString(map.get("deptNo")).equals("null") && !"".equals(convertString(map.get("deptNo"))) )
        {
	        query.append("AND x.dept_id IN (SELECT b.dept_id                            			");
	        query.append("                  FROM   TADEPT  b                                		");
	        query.append("                  WHERE comp_no = x.comp_no                 				");
	        query.append("                  START wITH dept_no =  '"+convertString(map.get("deptNo"))+"'       ");
	        query.append("                  CONNECT BY PRIOR dept_id = p_dept_id         			");
	        query.append("                 )         												");
        }
        
//        query.getAndQuery("(SELECT a.dept_no FROM TADEPT a WHERE a.dept_id = x.dept_id)", convertString(map.get("deptNo")));
//        query.getAndQuery("(SELECT a.wkctr_no FROM TAWKCTR a WHERE a.wkctr_id = x.wkctr_id)", convertString(map.get("wkCtrNo")));
        query.getAndQuery(" (SELECT bb.eqctg_type FROM tawoequip aa, taequipment bb WHERE aa.comp_no = bb.comp_no and aa.equip_id = bb.equip_id and x.comp_no = aa.comp_no and x.wkor_id = aa.wkor_id)", convertString(map.get("eqCtgType")));
        
        if (!convertString(map.get("eqLocNo")).equals("null") && !"".equals(convertString(map.get("eqLocNo"))) )
        {
        	query.append(" and x.wkor_id in (                                                                   ");
        	query.append("           select aa.wkor_id from tawoequip aa, taequipment bb, taeqloc cc            ");
        	query.append("           where aa.comp_no = bb.comp_no                                              ");
        	query.append("               and aa.equip_id = bb.equip_id                                          ");
        	query.append("               and bb.comp_no = cc.comp_no                                            ");
        	query.append("               and bb.eqloc_id = cc.eqloc_id                                          ");
        	query.append("               and cc.eqloc_id in ( SELECT eqloc_id                                   ");
        	query.append("                                            FROM TAEQLOC                              ");
        	query.append("                                            WHERE 1=1                                 ");
        	query.getStringEqualQuery("comp_no", convertString(map.get("compNo")));
        	query.append("                                            START wITH eqloc_no = '"+convertString(map.get("eqLocNo"))+"'          ");
        	query.append("                                            CONNECT BY PRIOR eqloc_id = p_eqloc_id    ");
        	query.append("                                          )                                           ");
        	query.append("                                                                                      ");
        	query.append("               )                                                                      ");
        }
        
        
        
        query.append("  AND x.wo_type IN (SELECT y.cdsysd_no                    ");
        query.append("                    FROM   TACDSYSM x, TACDSYSD y         ");
        query.append("                    WHERE  x.cdsysm_id = y.cdsysm_id      ");
        query.append("                      AND x.list_type ='WO_TYPE'          ");
        if(woType != "")
        {
            String[] woTypeArr = woType.split(",");
            woType = "";
            for(String wType : woTypeArr)
            {
                if(woType == "") woType = "'"+wType+"'";
                else woType = woType + ", '"+wType+"'";
            }
            query.append("                  AND y.cdsysd_no IN ("+woType+")"     );            
        }
        else
        {
            query.append("                  AND y.cdsysd_no IN ('^XYZKRKO^')"     );            
        }
        query.append("                      AND y.is_use = 'Y')                 "); //사용하는 것만 다운로드 가능
        
      

        return getJdbcTemplate().queryForList(query.toString());
    }

    /**
     * 리포트 작업자
     * @author kim21017
     * @version $Id: IfWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param ifWoResultMstrCommonDTO
     * @return
     */
    public List findWoCraftList(Map map) {

		QueryBuffer query = new QueryBuffer();

        query.append("SELECT																		");
        query.append("		(SELECT emp_no															");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id)           as empNo							");
        query.append("		,(SELECT emp_name														");
        query.append("			FROM TAEMP															");
        query.append("			WHERE comp_no = x.comp_no											");
        query.append("			  AND emp_id = x.emp_id)           as empName						");
        query.append("FROM TAWOCRAFT x																");
        query.append("WHERE 1 = 1																	");
        query.getStringEqualQuery("x.comp_no", convertString(map.get("compNo")));
        query.getAndQuery("x.wkor_id", convertString(map.get("wkOrId")));

		return getJdbcTemplate().queryForList(query.toString());
	}

    /**
     * 리포트 투입부품
     * @author kim21017
     * @version $Id: IfWoResultMstrListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param ifWoResultMstrCommonDTO
     * @return
     */
    public List findWoPartList(Map map) {

		QueryBuffer query = new QueryBuffer();

		query.append("SELECT                                                                     ");
		query.append("        x.wopart_id                                      as wopartId,      ");
		query.append("        y.part_no                                        as partNo,        ");
		query.append("        x.part_grade                                     as partGrade,     ");
		query.append("       SFACODETODESC(x.part_grade,'PART_GRADE','SYS','') as partGradeName, ");
		query.append("        x.use_qty                                        as useQty,        ");
		query.append("        y.description                                    as partName,      ");
		query.append("       (SELECT wcode                                                       ");
        query.append("          FROM TAWAREHOUSE                                                 ");
        query.append("         WHERE comp_no = x.comp_no                                         ");
        query.append("           AND wcode_id = x.wcode_id)                    as wcode,         ");
		query.append("       (SELECT wname                                                       ");
		query.append("          FROM TAWAREHOUSE                                                 ");
		query.append("         WHERE comp_no = x.comp_no                                         ");
		query.append("           AND wcode_id = x.wcode_id)                    as wcodeName,     ");
		query.append("        y.uom                                            as uom,           ");
		query.append("        y.pt_size||','||y.model                          as partSize       ");
		query.append("FROM TAWOPARTS x, TAPARTS y                                                ");
		query.append("WHERE x.comp_no = y.comp_no                                                ");
		query.append("  AND x.part_id = y.part_id                                                ");
        query.getAndQuery("x.comp_no", convertString(map.get("compNo")));
        query.getAndQuery("x.wkor_id", convertString(map.get("wkOrId")));
        query.append("  AND 'C' <> (NVL((SELECT FIRST_VALUE(a.ptiss_status) OVER(PARTITION BY a.wopart_id ORDER BY a.ptisslist_id DESC)             ");
        query.append("              FROM   TAPTISSLIST a                                                                                    ");
        query.append("              WHERE  a.wopart_id = x.wopart_id),'W'))             ");

		return getJdbcTemplate().queryForList(query.toString());
	}
    
    
   

    /**
     * Work Order 입력
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param wkorId
     * @return
     */
    public int insertWoResult(Map map, String wkorId)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("INSERT INTO TAWORKORDER                           ");
        query.append("  (comp_no,       wkor_id,        wo_status,      ");
        query.append("   wkor_date,     description,    wo_type,        ");
        query.append("   dept_id,       pm_type,        emp_id,         ");
        query.append("   start_date,    start_time,     end_date,       ");
        query.append("   end_time,      work_time,      perform,        ");
        query.append("   wo_no,         vendor_id,      self_vendor_type,");
        query.append("   wo_gen_type,   p_wkor_id,      shift_type,     ");
        query.append("   wkctr_id                                       ");
        query.append("  )   VALUES                                      ");
        query.append("  (?,             ?,              ?,              ");
        query.append("   ?,             ?,              ?,              ");
        query.append("   (SELECT dept_id FROM TADEPT WHERE dept_no = ?),     ?,     (SELECT emp_id FROM TAEMP WHERE emp_no = ?),              ");
        query.append("   ?,             ?,              ?,              ");
        query.append("   ?,             ?,              ?,              ");
        query.append("   ?,             ?,              ?,              ");
        query.append("   ?,             ?,              ?,              ");
        query.append("   (select a.wkctr_id from taemp a where a.comp_no = ? and a.emp_no = ?)");
        query.append("  )                                               ");
        
        Object[] objects = new Object[] {
                convertString(map.get("compNo")),
                wkorId,
                "P",                                    //작업대기, C:작업완료
                convertString(map.get("startDate")),
                convertString(map.get("woTitle")),
                convertString(map.get("woType")),
                convertString(map.get("deptNo")),
                convertString(map.get("pmType")), //"RPL", // 수리 (INS:점검, RPR:수리, RPL:교체, OIL윤활, CLN:청소, CLB:검교정) :PM_TYPE
                convertString(map.get("empNo")),
                convertString(map.get("startDate")),
                convertString(map.get("startTime")),
                convertString(map.get("endDate")),
                convertString(map.get("endTime")),
                convertString(map.get("workTime")),
                convertString(map.get("perform")),
                wkorId,//convertString(map.get("woNo")),
                "",
                "",
                "WORSLT", //작업결과 , WOPOINT : 이상점검, PMPLAN : 예방작업일정 
                "",
                convertString(map.get("shiftType")),
                convertString(map.get("compNo")),
                convertString(map.get("empNo"))
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }
 
    /**
     * Work Order Update
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @return
     */
    public int updateWoResult(Map map)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAWORKORDER SET        ");
        query.append("  description         = ?,    ");
        query.append("  dept_id             = (SELECT dept_id FROM TADEPT WHERE dept_no = ?),    ");
        query.append("  start_date          = ?,    ");
        query.append("  wkor_date           = ?,    ");
        query.append("  start_time          = ?,    ");
        query.append("  end_date            = ?,    ");
        query.append("  end_time            = ?,    ");
        query.append("  work_time           = ?,    ");
        query.append("  shift_type          = ?,    ");
        query.append("  emp_id              = (SELECT emp_id FROM TAEMP WHERE emp_no = ? AND comp_no = ?),    ");
        query.append("  perform             = ?     ");
        query.append("WHERE wkor_id         = ?     ");
        query.append("  AND comp_no         = ?     ");
        
        Object[] objects = null;
        objects = new Object[] {
                convertString(map.get("woTitle")),
                convertString(map.get("deptNo")),
                convertString(map.get("startDate")),
                convertString(map.get("startDate")),
                convertString(map.get("startTime")),
                convertString(map.get("endDate")),
                convertString(map.get("endTime")),
                convertString(map.get("workTime")),
                convertString(map.get("shiftType")),
                convertString(map.get("empNo")),
                convertString(map.get("compNo")),
                convertString(map.get("perform")),
                convertString(map.get("wkOrId")),
                convertString(map.get("compNo"))
            };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }

    
    /**
     * 작업 설비 입력
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param wkorId
     * @return
     */
    public int insertEquip(Map map, String wkorId)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TAWOEQUIP(comp_no, woequip_id,wkor_id,equip_id)               ");
        query.append("VALUES(?,SQAWOEQUIP_ID.NEXTVAL,?,                                         ");
        query.append("      (SELECT equip_id FROM TAEQUIPMENT WHERE comp_no=? AND item_no = ?)) ");
        
        Object[] objects1 = new Object[] {
                convertString(map.get("compNo")),
                wkorId,
                convertString(map.get("compNo")),
                convertString(map.get("itemNo"))
        };
        
        return  this.getJdbcTemplate().update(query.toString(), objects1);
    }
    
    
    
    public int saveWoResult(Map map)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT SQAWKOR_ID.nextval	");
        query.append("FROM DUAL					");
        
		String wkorId = QueryBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
		query = new QueryBuffer();
        int rtnValue  = 0;
        
        //PDA에서 Work Order 생성여부 
        if(convertString(map.get("mobinsYn")).equals("Y"))
        {
            query.append("INSERT INTO TAWORKORDER                           ");
            query.append("  (comp_no,       wkor_id,        wo_status,      ");
            query.append("                  description,    wo_type,        ");
            query.append("   dept_id,       pm_type,        emp_id,         ");
            query.append("   start_date,    start_time,     end_date,       ");
            query.append("   end_time,      work_time,      perform,        ");
            query.append("   wo_no,         vendor_id,      self_vendor_type,");
            query.append("   wo_gen_type,   p_wkor_id                       ");
            query.append("  )   VALUES                                      ");
            query.append("  (?,             ?,              ?,             ");
            query.append("                  ?,              ?,              ");
            query.append("   (SELECT dept_id FROM TADEPT WHERE dept_no = ?),             ?,              (SELECT emp_id FROM TAEMP WHERE emp_no = ?),              ");
            query.append("   ?,             ?,              ?,              ");
            query.append("   ?,             ?,              ?,              ");
            query.append("   ?,             ?,              ?,              ");
            query.append("   ?,             ?                               ");
            query.append("  )                                               ");
            
            Object[] objects = new Object[] {
                    convertString(map.get("compNo")),
                    wkorId,
                    "P",                                    //작업대기, C:작업완료
                    convertString(map.get("woTitle")),
                    "BM", 									//고장작업?  :WO_TYPE
                    convertString(map.get("deptNo")),
                    "RPR", // 수리 (INS:점검, RPR:수리, RPL:교체, OIL윤활, CLN:청소, CLB:검교정) :PM_TYPE
                    convertString(map.get("empNo")),
                    convertString(map.get("startDate")),
                    convertString(map.get("startTime")),
                    convertString(map.get("endDate")),
                    convertString(map.get("endTime")),
                    "",
                    convertString(map.get("perform")),
                    convertString(map.get("woNo")),
                    "",
                    "",
                    "WORSLT", //작업결과 , WOPOINT : 이상점검, PMPLAN : 예방작업일정 
                    ""
            };
            rtnValue = getJdbcTemplate().update(query.toString(), objects);
            
            //TAWOEQUIP에 설비저장하기
            if(!"".equals(convertString(map.get("itemNo")))){
            	query = new QueryBuffer();
            	
            	query.append("INSERT INTO TAWOEQUIP(comp_no, woequip_id,wkor_id,equip_id)				");
        		query.append("VALUES(?,SQAWOEQUIP_ID.NEXTVAL,?,											");
        		query.append("		(SELECT equip_id FROM TAEQUIPMENT WHERE comp_no=? AND item_no = ?))	");
        		
        		Object[] objects1 = new Object[] {
        				convertString(map.get("compNo")),
        				wkorId,
        				convertString(map.get("compNo")),
        				convertString(map.get("itemNo"))
            	};
            	rtnValue = this.getJdbcTemplate().update(query.toString(), objects1);
            	
            }
            return rtnValue;
        }
        else
        {
            query.append("UPDATE TAWORKORDER SET        ");
            query.append("  description         = ?,    ");
            query.append("  dept_id             = (SELECT dept_id FROM TADEPT WHERE dept_no = ?),    ");
            query.append("  start_date          = ?,    ");
            query.append("  start_time          = ?,    ");
            query.append("  end_date            = ?,    ");
            query.append("  end_time            = ?,    ");
            query.append("  perform             = ?     ");
            query.append("WHERE wkor_id         = ?     ");
            query.append("  AND comp_no         = ?     ");
            
            Object[] objects = new Object[] {
            		convertString(map.get("woTitle")),
            		convertString(map.get("deptNo")),
            		convertString(map.get("startDate")),
                    convertString(map.get("startTime")),
                    convertString(map.get("endDate")),
                    convertString(map.get("endTime")),
                    convertString(map.get("perform")),
                    convertString(map.get("wkOrId")),
                    convertString(map.get("compNo"))
            };
            
            rtnValue = getJdbcTemplate().update(query.toString(), objects);
            
            //TAWOEQUIP에 설비저장하기
            if(!"".equals(convertString(map.get("itemNo")))){
            	query = new QueryBuffer();
            	
            	query.append("UPDATE TAWOEQUIP SET equip_id =				");
        		query.append("		(SELECT equip_id FROM TAEQUIPMENT WHERE comp_no=? AND item_no = ?)	");
        		query.append("WHERE comp_no = ? 							");
        		query.append("  AND wkor_id = ?								");
        		Object[] objects1 = new Object[] {
        				convertString(map.get("compNo")),
        				convertString(map.get("itemNo")),
        				convertString(map.get("compNo")),
        				convertString(map.get("wkOrId"))
            	};
            	rtnValue = this.getJdbcTemplate().update(query.toString(), objects1);
            	
            }
            
            return rtnValue;
        }
    }
    
    public int saveWoFail(Map map, String wkorId)
    {
        QueryBuffer query = new QueryBuffer();
        String lnDnStartDate = "";
        String lnDnStartTime = "";
        String lnDnEndDate = "";
        String lnDnEndTime = "";
        String lnDnWorkTime = "";
      //다이모스 조지아 공장 BM - RPL,RPR의 경우 라인고장시간 정보도 넣어준다.
        if("150".equals(convertString(map.get("compNo")))&&"BM".equals(convertString(map.get("woType")))){
        	if("RPR".equals(convertString(map.get("pmType")))||"RPL".equals(convertString(map.get("pmType")))){
	        		lnDnStartDate = convertString(map.get("startDate"));
	                lnDnStartTime = convertString(map.get("startTime"));
	                lnDnEndDate = convertString(map.get("endDate"));
	                lnDnEndTime = convertString(map.get("endTime"));
	                lnDnWorkTime = convertString(map.get("workTime"));
        		}
        }
        
        query.append("MERGE INTO TAWOFAIL a                                                                                         ");
        query.append("USING(    SELECT                                                                                              ");
        query.append("                  ? caCd,                                                                                     "); 
        query.append("                  ? caDesc,                                                                                   ");
        query.append("                  ? reCd,                                                                                     "); 
        query.append("                  ? reDesc,                                                                                   "); 
        query.append("                  ? eqDnStartDate,                                                                            ");  
        query.append("                  ? eqDnStartTime,                                                                            ");  
        query.append("                  ? eqDnEndDate,                                                                              ");  
        query.append("                  ? eqDnEndTime,                                                                              "); 
        query.append("                  ? eqdnWorkTime,                                                                             "); 
        query.append("                  ? moCd,                                                                                     "); 
        query.append("                  ? moDesc,                                                                                   ");
        query.append("                  ? wkOrId,                                                                                   ");
        query.append("                  ? compNo                                                                                    ");
        query.append("          FROM DUAL) b                                                                                        ");
        query.append("ON(   a.comp_no = b.compNo                                                                                    ");
        query.append("  AND a.wkor_id = b.wkOrId    )                                                                               ");
        query.append("WHEN MATCHED THEN                                                                                             ");
        query.append("  UPDATE SET                                                                                                  ");
        query.append("              a.ca_cd = (SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='CA' AND failure_no= ? ),               ");
        query.append("              a.ca_desc = b.caDesc,                                                                                   ");
        query.append("              a.re_cd =(SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='RE' AND failure_no= ? ),                ");
        query.append("              a.re_desc = reDesc,                                                                                     ");
        query.append("              a.eqdn_start_date = b.eqDnStartDate,                                                                    ");
        query.append("              a.eqdn_start_time = b.eqDnStartTime,                                                                    ");
        query.append("              a.eqdn_end_date = b.eqDnEndDate,                                                                        ");
        query.append("              a.eqdn_end_time = b.eqDnEndTime,                                                                        ");
        query.append("              a.eqdn_work_time = b.eqdnWorkTime,                                                                      ");
        query.append("              a.lndn_start_date = ?,                                                                                  ");
        query.append("              a.lndn_start_time = ?,                                                                                  ");
        query.append("              a.lndn_end_date = ?,                                                                                    ");
        query.append("              a.lndn_end_time = ?,                                                                                    ");
        query.append("              a.lndn_work_time = ?,                                                                                   ");
        query.append("              a.mo_cd = (SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='MO' AND failure_no= ? ),               ");
        query.append("              a.mo_desc = b.moDesc                                                                                    ");
        query.append("WHEN NOT MATCHED THEN                                                                                                 ");
        query.append("  INSERT (a.comp_no,          a.wofail_id,        a.wkor_id,          a.ca_cd,                                        ");
        query.append("          a.ca_desc,          a.re_cd,            a.re_desc,          a.eqdn_start_date,  a.eqdn_start_time,          ");
        query.append("          a.eqdn_end_date,    a.eqdn_end_time,    a.mo_cd,            a.mo_desc,          a.eqdn_work_time,           ");
        query.append("          a.lndn_start_date,  a.lndn_start_time,  a.lndn_end_date,    a.lndn_end_time,    a.lndn_work_time        )   ");
        query.append("  VALUES (b.compNo,           SQAWOFAIL_ID.NEXTVAL,b.wkOrId,              (SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='CA' AND failure_no= ? ),                                     ");
        query.append("          b.caDesc,            (SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='RE' AND failure_no= ? ) ,             b.reDesc,          b.eqDnStartDate,    b.eqDnStartTime,           ");
        query.append("          b.eqDnEndDate,      b.eqDnEndTime,       (SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='MO' AND failure_no= ? ) ,            b.moDesc,           b.eqdnWorkTime,            ");
        query.append("          ?,                  ?,                  ?,                  ?,                  ?                                                                                                   ");
        query.append("			)																																													");
        
        Object[] objects = new Object[] {
        		convertString(map.get("caCode")),
        		convertString(map.get("caName")),
        		convertString(map.get("reCode")),
        		convertString(map.get("reName")),
        		convertString(map.get("startDate")),
        		convertString(map.get("startTime")),
        		convertString(map.get("endDate")),
        		convertString(map.get("endTime")),
        		convertString(map.get("workTime")),
        		convertString(map.get("moCode")),
        		convertString(map.get("moName")),
        		wkorId,
                convertString(map.get("compNo")),
                convertString(map.get("caCode")),
                convertString(map.get("reCode")),
                lnDnStartDate,
                lnDnStartTime,
                lnDnEndDate,
                lnDnEndTime,
                lnDnWorkTime,
                convertString(map.get("moCode")),
                convertString(map.get("caCode")),
                convertString(map.get("reCode")),
                convertString(map.get("moCode")),
                lnDnStartDate,
                lnDnStartTime,
                lnDnEndDate,
                lnDnEndTime,
                lnDnWorkTime
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertWoPart(Map map, String wkorId, String woPartId)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TAWOPARTS                         ");
        query.append("  (comp_no,       wopart_id,                  ");
        query.append("   wkor_id,       part_id,                    ");
        query.append("   wcode_id,      use_qty,                    ");
        query.append("   unit_price,    tot_price,                  ");
        query.append("   remark,        part_grade                  ");
        query.append("  )   VALUES                                  ");
        query.append("  (?,             ?,                          ");
        query.append("   ?,             (SELECT a.part_id FROM TAPARTS a WHERE TRIM(a.part_no) = TRIM(?) AND a.comp_no = ? ),                          ");
        query.append("   (SELECT wcode_id FROM TAWAREHOUSE WHERE wcode = ? AND comp_no = ? ),             ?,                          ");
        query.append("   (SELECT NVL(last_price,0) FROM TAPARTS     ");
        query.append("    WHERE comp_no = ?                         ");
        query.append("      AND part_no = TRIM(?)),                 ");
        query.append("   (SELECT NVL(last_price,0) FROM TAPARTS     ");
        query.append("    WHERE comp_no = ?                         ");
        query.append("      AND part_no = TRIM(?))*NVL(?,0),        ");
        query.append("   ?,             ?                           ");
        query.append("  )                                           ");
        
        objects = new Object[] {
                convertString(map.get("compNo")),
                woPartId,
                wkorId,
                convertString(map.get("partNo")),
                convertString(map.get("compNo")),
                
                convertString(map.get("wcode")),
                convertString(map.get("compNo")),
                
                convertString(map.get("useQty")),
                convertString(map.get("compNo")),
                convertString(map.get("partNo")),
                convertString(map.get("compNo")),
                convertString(map.get("partNo")),
                convertString(map.get("useQty")),
                convertString(map.get("remark")),
                convertString(map.get("partGrade"))
                
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }

    
    public int updateWoPart(Map map)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;

        query.append("UPDATE TAWOPARTS SET              ");
        query.append("  part_id                 = (SELECT a.part_id FROM TAPARTS a WHERE a.part_no = TRIM(?) AND a.comp_no = ? ),    ");
        query.append("  use_qty                 = ?,    ");
        query.append("  part_grade              = ?,    ");
        query.append("  wcode_id                = (SELECT b.wcode_id FROM TAWAREHOUSE b WHERE b.wcode = ? AND b.comp_no = ? ),    ");
        query.append("  remark                  = ?     ");
        query.append("WHERE wopart_id       = ?         ");
        query.append("  AND comp_no         = ?         ");
        
        objects = new Object[] {
                convertString(map.get("partNo")),
                convertString(map.get("compNo")),
                convertString(map.get("useQty")),
                "A",
                convertString(map.get("wcode")),
                convertString(map.get("compNo")),
                convertString(map.get("remark")),
                convertString(map.get("wopartId")),
                convertString(map.get("compNo"))
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * 작업지시서 설비 조회
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param objMap
     * @return
     */
    public List findWoEquipList(Map map)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                ");
        query.append("       b.item_no             as itemNo,               ");
        query.append("       b.description         as itemName              ");
        query.append("FROM   TAWOEQUIP a, TAEQUIPMENT b                     ");
        query.append("WHERE  a.comp_no = b.comp_no                          ");
        query.append("  AND  a.equip_id = b.equip_id                        ");
        query.getStringEqualQuery("a.comp_no", convertString(map.get("compNo")));
        query.getAndQuery("a.wkor_id", convertString(map.get("wkOrId")));

        return getJdbcTemplate().queryForList(query.toString());
    }

    /**
     * Craft Save
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param woMap 
     * @param wkorId
     * @return
     */
    public int saveWoCraft(Map map, Map woMap, String wkorId)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
        
        query.append("MERGE INTO TAWOCRAFT a                ");
        query.append("USING(    SELECT                      ");                                                                      
        query.append("                  ? compNo,           ");                                                                           
        query.append("                  ? wkorId,           ");                                                                          
        query.append("                  (SELECT a.emp_id FROM TAEMP a WHERE a.emp_no = ? AND a.comp_no = ? ) empId,            ");                                                                   
        query.append("                  ? empNo,            "); 
        query.append("                  ? startDate,        ");                                                              
        query.append("                  ? startTime,        ");                                                                  
        query.append("                  ? endDate,          ");                                                                      
        query.append("                  ? endTime,          ");                                                                 
        query.append("                  ? workTime,         ");                                                              
        query.append("                  ? remark            ");                                                                 
        query.append("          FROM DUAL) b                ");
        query.append("ON(   a.comp_no = b.compNo            ");
        query.append("  AND a.wkor_id = b.wkOrId            ");
        query.append("  AND a.emp_id  = b.empId    )        ");
        query.append("WHEN MATCHED THEN                     ");
        query.append("  UPDATE SET                          ");
        query.append("              a.start_date = b.startDate,                                                 ");
        query.append("              a.end_date = b.endDate,                                                     ");
        query.append("              a.start_time = b.startTime,                                                 ");
        query.append("              a.end_time = b.endTime,                                                     ");
        query.append("              a.work_time = b.workTime,                                                   ");
        query.append("              a.remark = b.remark                                                         ");
        query.append("WHEN NOT MATCHED THEN                                                                     ");
        query.append("  INSERT (a.comp_no,          a.wocraft_id,        a.wkor_id,           a.emp_id,         ");
        query.append("          a.start_date,       a.start_time,        a.end_date,          a.end_time,       ");
        query.append("          a.remark,           a.work_time                                           )     ");
        query.append("  VALUES (b.compNo,           SQAWOCRAFT_ID.nextval,b.wkOrId,           b.empId,          ");
        query.append("          b.startDate,        b.startTime,         b.endDate,           b.endTime,        ");
        query.append("          b.remark,           b.workTime                                            )     ");
        
        objects = new Object[] {
                convertString(map.get("compNo")),
                wkorId,
                convertString(map.get("empNo")),
                convertString(map.get("compNo")),
                convertString(map.get("empNo")),
                convertString(woMap.get("startDate")),
                convertString(woMap.get("startTime")),
                convertString(woMap.get("endDate")),
                convertString(woMap.get("endTime")),
                convertString(woMap.get("workTime")),
                convertString(map.get("remark"))
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }

    /**
     * 출고자재인지 확인
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param woPartId
     * @return
     */
    public String[] checkPtIss(String woPartId)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("  SELECT FIRST_VALUE(ptiss_status) OVER(PARTITION BY wopart_id ORDER BY ptisslist_id DESC) ptissStatus                    ");
        query.append("         ,FIRST_VALUE(ptisslist_id) OVER(PARTITION BY wopart_id ORDER BY ptisslist_id DESC) ptisslistId                   ");
        query.append("  FROM TAPTISSLIST                                ");
        query.append("  WHERE 1 = 1                                     ");
        query.getAndQuery("wopart_id", woPartId);
        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        
        return QueryBuffer.singleRowToStringArray(resultList);
    }

    /**
     * 자재출고 대기 업데이트
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param ptisslistId
     * @return
     */
    public int updatePtIssList(Map map, String ptisslistId)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;

        query.append("UPDATE TAPTISSLIST SET                ");
        query.append("  part_id                 = (SELECT a.part_id FROM TAPARTS a WHERE a.part_no = ? AND a.comp_no = ? ),         ");
        query.append("  issue_qty               = ?,        ");
        query.append("  part_grade              = ?,        ");
        query.append("  wcode_id                = (SELECT b.wcode_id FROM TAWAREHOUSE b WHERE b.wcode = ? AND b.comp_no = ? ),      ");
        query.append("  issue_date              = ?         ");
        query.append("WHERE ptisslist_id       =  ?         ");
        
        objects = new Object[] {
                convertString(map.get("partNo")),
                convertString(map.get("compNo")),
                convertString(map.get("useQty")),
                "A",
                convertString(map.get("wcode")),
                convertString(map.get("compNo")),
                convertString(map.get("issDate")),
                ptisslistId
        };

        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertPtIssList(Map map, String wkorId, String woPartId)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TAPTISSLIST                           ");
        query.append("  (comp_no,       ptisslist_id,                   ");
        query.append("   wopart_id,     wkor_id,                        ");
        query.append("   wcode_id,      part_grade,                     ");
        query.append("   issue_date,    part_id,                        ");
        query.append("   issue_qty,     unit_price,                     ");
        query.append("   tot_price,     ptiss_status,                   ");
        query.append("   issue_dept,    issue_by,                       ");
        query.append("   rec_by,        ptiss_type                      ");
        query.append("  )   VALUES                                      ");
        query.append("  (?,             SQAPTISSLIST_ID.nextval,        ");
        query.append("   ?,             ?,                              ");
        query.append("   (SELECT wcode_id FROM TAWAREHOUSE WHERE wcode = ? AND comp_no = ? ),  ?,                          ");
        query.append("   ?,             (SELECT part_id FROM TAPARTS WHERE part_no = ? AND comp_no = ?),                   ");
        query.append("   ?,(SELECT NVL(last_price,0) FROM TAPARTS       ");
        query.append("      WHERE comp_no = ?                           ");
        query.append("        AND part_no = ?),                         ");
        query.append("   (SELECT NVL(last_price,0) FROM TAPARTS         ");
        query.append("    WHERE comp_no = ?                             ");
        query.append("      AND part_no = ?)*NVL(?,0), ?,               ");
        query.append("   (SELECT a.dept_id FROM TAEMP a WHERE a.emp_no = ? AND a.comp_no = ?), (SELECT a.emp_id FROM TAEMP a WHERE a.emp_no = ? AND a.comp_no=? ),");
        query.append("   (SELECT a.emp_id FROM TAEMP a WHERE a.emp_no = ? AND a.comp_no=? ),  ?                           ");
        query.append("  )                                               ");
        
        objects = new Object[] {
                convertString(map.get("compNo")),
                woPartId,
                wkorId,
                convertString(map.get("wcode")),
                convertString(map.get("compNo")),
                convertString(map.get("partGrade")),
                convertString(map.get("issDate")),
                
                convertString(map.get("partNo")),
                convertString(map.get("compNo")),
                
                convertString(map.get("useQty")),//issueQty
                
                convertString(map.get("compNo")),
                convertString(map.get("partNo")), 
                
                convertString(map.get("compNo")),
                convertString(map.get("partNo")),
                convertString(map.get("useQty")),
                "W",
                
                convertString(map.get("empNo")),
                convertString(map.get("compNo")),
                convertString(map.get("issBy")),
                convertString(map.get("compNo")),
                convertString(map.get("recBy")),
                convertString(map.get("compNo")),
                "" //ptIssType      
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public enum Str {

        StartHere;

        public static String valueOf(Object obj)
        {
            String rtnValue = String.valueOf(obj);
            if(rtnValue == "null") rtnValue = "";
            return rtnValue;
        }
    }
    
    public String convertString(Object obj)
    {
        String result = String.valueOf(obj);
        if(result == "null") result = "";
        
        return result;
    }

    /**
     * Work Order LOG
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param wkorId 
     * @return 
     */
    public int insertTxWorkOrder(Map map, String wkorId)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXPDAWORKORDER                                    ");
        query.append("  (comp_no,       txpdaworkorder_id,                          ");
        query.append("   cre_date,      cre_time,                                   ");
        query.append("   mobins_yn,     mobins_wkor_id,                             ");
        query.append("   wkor_id,       wo_no,                                      ");
        query.append("   wo_title,      dept_no,                                    ");
        query.append("   dept_name,     emp_no,                                     ");
        query.append("   emp_name,      item_no,                                    ");
        query.append("   item_name,     start_date,                                 ");
        query.append("   start_time,    end_date,                                   ");
        query.append("   end_time,      ca_code,                                    ");
        query.append("   ca_name,       mo_code,                                    ");
        query.append("   mo_name,       re_code,                                    ");
        query.append("   re_name,       perform, user_no ,wo_type, pm_type          ");
        query.append("  )   VALUES                                                  ");
        query.append("  (?,             SQATXPDAWORKORDER_ID.nextval,               ");
        query.append("   TO_CHAR(sysdate,'YYYYMMDD'), TO_CHAR(sysdate,'HHMMSS'),    ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?, ? ,?,?                                   ");
        query.append("  )                                                           ");
        
        objects = new Object[] {
                convertString(map.get("compNo")),
                convertString(map.get("mobinsYn")),
                convertString(map.get("mobinsWkOrId")),
                wkorId,
                convertString(map.get("woNo")),
                convertString(map.get("woTitle")),
                convertString(map.get("deptNo")),
                convertString(map.get("deptName")),
                convertString(map.get("empNo")),
                convertString(map.get("empName")),
                convertString(map.get("itemNo")),
                convertString(map.get("itemName")),
                convertString(map.get("startDate")),
                convertString(map.get("startTime")),
                convertString(map.get("endDate")),
                convertString(map.get("endTime")),
                convertString(map.get("caCode")),
                convertString(map.get("caName")),
                convertString(map.get("moCode")),
                convertString(map.get("moName")),
                convertString(map.get("reCode")),
                convertString(map.get("reName")),
                convertString(map.get("perform")),
                convertString(map.get("userNo")),
                convertString(map.get("woType")),
                convertString(map.get("pmType"))
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertTxPart(Map map, String wkorId)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXPDAWOPARTS                                      ");
        query.append("  (comp_no,       pdawopart_id,                               ");
        query.append("   mobins_yn,     mobins_iss_no,                              ");
        query.append("   wkor_id,       wopart_id,                                  ");
        query.append("   part_no,       part_grade,                                 ");
        query.append("   wcode,         use_qty,                                    ");
        query.append("   iss_by,        rec_by,                                     ");
        query.append("   iss_date                                                   ");
        query.append("  )   VALUES                                                  ");
        query.append("  (?,             SQApdawopart_id.NEXTVAL,                    ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?,             ?,                                          ");
        query.append("   ?                                                          ");
        query.append("  )                                                           ");

        
        objects = new Object[] {
                convertString(map.get("compNo")),
                convertString(map.get("mobinsYn")),
                convertString(map.get("mobinsIssNo")),
                wkorId,
                convertString(map.get("wopartId")),
                convertString(map.get("partNo")),
                convertString(map.get("partGrade")),
                convertString(map.get("wcode")),
                convertString(map.get("useQty")),
                convertString(map.get("issBy")),
                convertString(map.get("recBy")),
                convertString(map.get("issDate"))
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertTxCraft(Map map, String wkorId)
    {
        QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXPDAWOCRAFT                                   ");
        query.append("  (comp_no,       pdawocraft_id,                           ");
        query.append("   wkor_id,       emp_no,                                  ");
        query.append("   start_date,    start_time,                              ");
        query.append("   end_date,      end_time                                 ");
        query.append("  )   VALUES                                               ");
        query.append("  (?,             SQApdawocraft_id.NEXTVAL,                ");
        query.append("   ?,             ?,                                       ");
        query.append("   ?,             ?,                                       ");
        query.append("   ?,             ?                                        ");
        query.append("  )                                                        ");

        
        objects = new Object[] {
                convertString(map.get("compNo")),
                wkorId,
                convertString(map.get("empNo")),
                convertString(map.get("startDate")),
                convertString(map.get("startTime")),
                convertString(map.get("endDate")),
                convertString(map.get("endTime"))
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }

}