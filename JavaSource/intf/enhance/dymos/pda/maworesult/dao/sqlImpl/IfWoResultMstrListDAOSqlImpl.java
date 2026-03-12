package intf.enhance.dymos.pda.maworesult.dao.sqlImpl;

import intf.enhance.dymos.pda.maworesult.dao.IfWoResultMstrListDAO;

import java.util.List;
import java.util.Map;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;

/**
 * 작업결과 - 목록 dao
 * @author  kim21017
 * @version $Id: IfWoResultMstrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="ifWoResultMstrListDAOTarget"
 * @spring.txbn id="ifWoResultMstrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfWoResultMstrListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfWoResultMstrListDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();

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
        query.append("FROM   TAWORKORDER x LEFT OUTER JOIN TAWOFAIL z			");
        query.append("  ON   x.comp_no = z.comp_no                				");
        query.append("  AND  x.wkor_id = z.wkor_id                				");
        query.append("WHERE  1=1												");
        query.append("  AND  x.wo_type NOT IN ('PMI')                           ");    //점검이 아닌 모든 Work Order
        query.append("  AND  x.pm_type NOT IN ('INS')                           ");    //점검이 아닌 모든 Work Order
        query.getStringEqualQuery("x.comp_no", convertString(map.get("compNo")));
        query.getStringEqualQuery("x.wo_status", "P");                                 //작업대기
        query.getAndDateQuery("x.wkor_date",convertString(map.get("woFromDate")), convertString(map.get("woToDate")));
        
        if (!convertString(map.get("wkCtrNo")).equals("null") && !"".equals(convertString(map.get("wkCtrNo"))) )
        {
	        query.append("AND ISNULL(x.wkctr_id, '1') IN (SELECT CASE x.wkctr_id WHEN NULL THEN '1' ELSE b.wkctr_id END	");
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

		QuerySqlBuffer query = new QuerySqlBuffer();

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

		QuerySqlBuffer query = new QuerySqlBuffer();

		query.append("SELECT                                                                     ");
		query.append("        x.wopart_id                                      as wopartId,      ");
		query.append("        y.part_no                                        as partNo,        ");
		query.append("        x.part_grade                                     as partGrade,     ");
		query.append("       dbo.SFACODETODESC(x.part_grade,'PART_GRADE','SYS','') as partGradeName, ");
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
		query.append("        y.pt_size+','+y.model                          as partSize       ");
		query.append("FROM TAWOPARTS x, TAPARTS y                                                ");
		query.append("WHERE x.comp_no = y.comp_no                                                ");
		query.append("  AND x.part_id = y.part_id                                                ");
        query.getAndQuery("x.comp_no", convertString(map.get("compNo")));
        query.getAndQuery("x.wkor_id", convertString(map.get("wkOrId")));
        query.append("  AND 'C' <> (ISNULL((SELECT FIRST_VALUE(a.ptiss_status) OVER(PARTITION BY a.wopart_id ORDER BY a.ptisslist_id DESC)             ");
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
        QuerySqlBuffer query = new QuerySqlBuffer();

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

        return getJdbcTemplate().update(query.toString(), getObject(objects));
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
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
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
        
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("INSERT INTO TAWOEQUIP(comp_no, woequip_id,wkor_id,equip_id)               ");
        query.append("VALUES(?,NEXT VALUE FOR SQAWOEQUIP_ID,?,                                         ");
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT NEXT VALUE FOR SQAWKOR_ID	");
        
		String wkorId = QuerySqlBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
		query = new QuerySqlBuffer();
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
            	query = new QuerySqlBuffer();
            	
            	query.append("INSERT INTO TAWOEQUIP(comp_no, woequip_id,wkor_id,equip_id)				");
        		query.append("VALUES(?,NEXT VALUE FOR SQAWOEQUIP_ID,?,											");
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
            	query = new QuerySqlBuffer();
            	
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        
        query.append("DECLARE @t1 TABLE( 				");
        query.append("	caCd NVARCHAR(1000),          	");
        query.append("	caDesc NVARCHAR(1000),        	");
        query.append("	reCd NVARCHAR(1000),          	");
        query.append("	reDesc NVARCHAR(1000),        	");
        query.append("	eqDnStartDate NVARCHAR(1000), 	");
        query.append("	eqDnStartTime NVARCHAR(1000), 	");
        query.append("	eqDnEndDate NVARCHAR(1000),   	");
        query.append("	eqDnEndTime NVARCHAR(1000),   	");
        query.append("	eqdnWorkTime NVARCHAR(1000),  	");
        query.append("	moCd NVARCHAR(1000),          	");
        query.append("	moDesc NVARCHAR(1000),        	");
        query.append("	wkOrId NVARCHAR(1000),        	");
        query.append("	compNo NVARCHAR(1000) 			");
        query.append(") 								");
        query.append(" 																												");
        query.append("INSERT INTO @t1 VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?) 															");
        query.append(" 																												");
        query.append("IF EXISTS( 																									");
        query.append("SELECT 1 																										");
        query.append("  FROM TAWOFAIL a JOIN @t1 b 																					");
        query.append("    ON a.comp_no = b.compNo                                                                                   ");
        query.append("   AND a.wkor_id = b.wkOrId  																					");
        query.append(") 																											");
        query.append("    BEGIN 																									");
        query.append("        UPDATE TAWOFAIL SET  																					");
        query.append("              ca_cd = (SELECT failure_id FROM TAFAILURE  WHERE fail_type ='CA' AND failure_no= ? ),           ");
        query.append("              ca_desc = b.caDesc,                                                                             ");
        query.append("              re_cd =(SELECT failure_id FROM TAFAILURE  WHERE fail_type ='RE' AND failure_no= ? ),            ");
        query.append("              re_desc = reDesc,                                                                               ");
        query.append("              eqdn_start_date = b.eqDnStartDate,                                                              ");
        query.append("              eqdn_start_time = b.eqDnStartTime,                                                              ");
        query.append("              eqdn_end_date = b.eqDnEndDate,                                                                  ");
        query.append("              eqdn_end_time = b.eqDnEndTime,                                                                  ");
        query.append("              eqdn_work_time = b.eqdnWorkTime,                                                                ");
        query.append("              lndn_start_date = ?,                                                                            ");
        query.append("              lndn_start_time = ?,                                                                            ");
        query.append("              lndn_end_date = ?,                                                                              ");
        query.append("              lndn_end_time = ?,                                                                              ");
        query.append("              lndn_work_time = ?,                                                                             ");
        query.append("              mo_cd = (SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='MO' AND failure_no= ? ),         ");
        query.append("              mo_desc = b.moDesc  																			");
        query.append("          FROM TAWOFAIL a JOIN @t1 b 																			");
        query.append("            ON a.comp_no = b.compNo                                                                          	");
        query.append("           AND a.wkor_id = b.wkOrId       																	");
        query.append("    END 																										");
        query.append("ELSE 																											");
        query.append("    BEGIN 																									");
        query.append("        INSERT INTO TAWOFAIL 																					");
        query.append("         (comp_no,          wofail_id,        wkor_id,          ca_cd,                                        ");
        query.append("          ca_desc,          re_cd,            re_desc,          eqdn_start_date,  eqdn_start_time,           	");
        query.append("          eqdn_end_date,    eqdn_end_time,    mo_cd,            mo_desc,          eqdn_work_time,            	");
        query.append("          lndn_start_date,  lndn_start_time,  lndn_end_date,    lndn_end_time,    lndn_work_time  )           ");
        query.append("        SELECT   																								");
        query.append("          b.compNo,           NEXT VALUE FOR SQAWOFAIL_ID,b.wkOrId,  (SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='CA' AND failure_no= ? ),                             		");
        query.append("          b.caDesc,           (SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='RE' AND failure_no= ? ) ,              b.reDesc,          b.eqDnStartDate,    b.eqDnStartTime,	");
        query.append("          b.eqDnEndDate,      b.eqDnEndTime,       (SELECT failure_id FROM   TAFAILURE  WHERE fail_type ='MO' AND failure_no= ? ) ,            b.moDesc,           b.eqdnWorkTime,	");
        query.append("          ?,                  ?,                  ?,                  ?,                  ?           		");
        query.append("          FROM @t1 b 																							");
        query.append("    END 																										");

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
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertWoPart(Map map, String wkorId, String woPartId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TAWOPARTS                         ");
        query.append("  (comp_no,       wopart_id,                  ");
        query.append("   wkor_id,       part_id,                    ");
        query.append("   wcode_id,      use_qty,                    ");
        query.append("   unit_price,    tot_price,                  ");
        query.append("   remark,        part_grade                  ");
        query.append("  )   VALUES                                  ");
        query.append("  (?,             ?,                          ");
        query.append("   ?,             (SELECT a.part_id FROM TAPARTS a WHERE LTRIM(RTRIM(a.part_no)) = LTRIM(RTRIM(?)) AND a.comp_no = ? ),                          ");
        query.append("   (SELECT wcode_id FROM TAWAREHOUSE WHERE wcode = ? AND comp_no = ? ),             ?,                          ");
        query.append("   (SELECT ISNULL(last_price,0) FROM TAPARTS     ");
        query.append("    WHERE comp_no = ?                         ");
        query.append("      AND part_no = LTRIM(RTRIM(?))),                 ");
        query.append("   (SELECT ISNULL(last_price,0) FROM TAPARTS     ");
        query.append("    WHERE comp_no = ?                         ");
        query.append("      AND part_no = LTRIM(RTRIM(?)))*ISNULL(?,0),        ");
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
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    
    public int updateWoPart(Map map)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;

        query.append("UPDATE TAWOPARTS SET              ");
        query.append("  part_id                 = (SELECT a.part_id FROM TAPARTS a WHERE a.part_no = LTRIM(RTRIM(?)) AND a.comp_no = ? ),    ");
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

        return getJdbcTemplate().update(query.toString(), getObject(objects));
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
        QuerySqlBuffer query = new QuerySqlBuffer();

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
        
        return getJdbcTemplate().update(query.toString(), getObject(objects));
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
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("  SELECT FIRST_VALUE(ptiss_status) OVER(PARTITION BY wopart_id ORDER BY ptisslist_id DESC) ptissStatus                    ");
        query.append("         ,FIRST_VALUE(ptisslist_id) OVER(PARTITION BY wopart_id ORDER BY ptisslist_id DESC) ptisslistId                   ");
        query.append("  FROM TAPTISSLIST                                ");
        query.append("  WHERE 1 = 1                                     ");
        query.getAndQuery("wopart_id", woPartId);
        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        
        return QuerySqlBuffer.singleRowToStringArray(resultList);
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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

        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertPtIssList(Map map, String wkorId, String woPartId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("  (?,             NEXT VALUE FOR SQAPTISSLIST_ID,        ");
        query.append("   ?,             ?,                              ");
        query.append("   (SELECT wcode_id FROM TAWAREHOUSE WHERE wcode = ? AND comp_no = ? ),  ?,                          ");
        query.append("   ?,             (SELECT part_id FROM TAPARTS WHERE part_no = ? AND comp_no = ?),                   ");
        query.append("   ?,(SELECT ISNULL(last_price,0) FROM TAPARTS       ");
        query.append("      WHERE comp_no = ?                           ");
        query.append("        AND part_no = ?),                         ");
        query.append("   (SELECT ISNULL(last_price,0) FROM TAPARTS         ");
        query.append("    WHERE comp_no = ?                             ");
        query.append("      AND part_no = ?)*ISNULL(?,0), ?,               ");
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
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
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
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("  (?,             NEXT VALUE FOR SQATXPDAWORKORDER_ID,               ");
        query.append("   CONVERT(VARCHAR, GETDATE(), 112), TO_CHAR(sysdate,'HHMMSS'),    ");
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
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxPart(Map map, String wkorId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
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
        query.append("  (?,             NEXT VALUE FOR SQApdawopart_id,                    ");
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
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    public int insertTxCraft(Map map, String wkorId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        Object[] objects = null;
 
        query.append("INSERT INTO TXPDAWOCRAFT                                   ");
        query.append("  (comp_no,       pdawocraft_id,                           ");
        query.append("   wkor_id,       emp_no,                                  ");
        query.append("   start_date,    start_time,                              ");
        query.append("   end_date,      end_time                                 ");
        query.append("  )   VALUES                                               ");
        query.append("  (?,             NEXT VALUE FOR SQApdawocraft_id,                ");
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
            
        return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

}