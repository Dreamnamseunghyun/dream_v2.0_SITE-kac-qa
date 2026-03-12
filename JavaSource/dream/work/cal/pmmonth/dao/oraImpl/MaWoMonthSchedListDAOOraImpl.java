package dream.work.cal.pmmonth.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.cal.pmmonth.dao.MaWoMonthSchedListDAO;
import dream.work.cal.pmmonth.dto.MaWoMonthSchedCommonDTO;

/**
 * 월간예방일정 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoMonthSchedListDAOTarget"
 * @spring.txbn id="maWoMonthSchedListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoMonthSchedListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoMonthSchedListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthSchedCommonDTO
     * @return List
     */
    public List findSchedList(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, User user)
    {
    	String yyyymmdd    = maWoMonthSchedCommonDTO.getYyyymmdd();
        String compNo      = maWoMonthSchedCommonDTO.getCompNo();
        String deptId      = maWoMonthSchedCommonDTO.getDeptId();
        String deptDesc    = maWoMonthSchedCommonDTO.getDeptDesc();
    	String type        = maWoMonthSchedCommonDTO.getSchedType();
        String eqLocId     = maWoMonthSchedCommonDTO.getEqLocId();
        String eqLocDesc   = maWoMonthSchedCommonDTO.getEqLocDesc();
        String eqCtgId     = maWoMonthSchedCommonDTO.getEqCtgId();
        String eqCtgDesc   = maWoMonthSchedCommonDTO.getEqCtgDesc();
        String eqCtgTypeId     = maWoMonthSchedCommonDTO.getEqCtgTypeId();
        String eqCtgTypeDesc   = maWoMonthSchedCommonDTO.getEqCtgTypeDesc();
        String mainMngId   = maWoMonthSchedCommonDTO.getMainMngId();
        String mainMngName = maWoMonthSchedCommonDTO.getMainMngName();
        String subMngId    = maWoMonthSchedCommonDTO.getSubMngId();
        String subMngName  = maWoMonthSchedCommonDTO.getSubMngName();
        String isLawEq     = maWoMonthSchedCommonDTO.getIsLawEq();
        String plfTypeId   = maWoMonthSchedCommonDTO.getPlfTypeId();
        String plfTypeDesc = maWoMonthSchedCommonDTO.getPlfTypeDesc();
        String woTypeId    = maWoMonthSchedCommonDTO.getWoTypeId();
        String woTypeDesc  = maWoMonthSchedCommonDTO.getWoTypeDesc();
        String pmTypeId    = maWoMonthSchedCommonDTO.getPmTypeId();
        String pmTypeDesc  = maWoMonthSchedCommonDTO.getPmTypeDesc();
        String wkCtrId     = maWoMonthSchedCommonDTO.getWkCtrId();
        String wkCtrDesc   = maWoMonthSchedCommonDTO.getWkCtrDesc();
        String equipId     = maWoMonthSchedCommonDTO.getEquipId();
        String equipDesc   = maWoMonthSchedCommonDTO.getEquipDesc();
        String pmNo  = maWoMonthSchedCommonDTO.getPmNo();
    	if("P".equals(type)){
    		type = "";
    	}
    	
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                   															");
        query.append("       '' seqNo,																	");
        query.append("		 '' isDelCheck,																");
        query.append("       x.pmsched_id pmSchedId,      												");
        query.getDate("x.plan_date", "planDate");
        query.append(",																					");
//        query.getDate("x.sched_date", "schedDate");
//        query.append(",																					");
        query.getDate("x.actual_date", "completeDate");
        query.append(",																					");
        query.append("       x.sched_date schedDate,                                                              ");
        query.append("       y.pm_no pmNo,        														");
        query.append("       SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') pmSchedStatus,	");
        query.append("       y.description pmDesc,														");
        query.append("		(SELECT TO_CHAR(WM_CONCAT(DECODE(b.eqctg_type,'MD','('||b.old_eq_no||')'||b.description,b.description)))									");
        query.append("			FROM TAPMEQUIP a, TAEQUIPMENT b											");
        query.append("			WHERE a.comp_no = b.comp_no												");
        query.append("				AND a.equip_id = b.equip_id											");
        query.append("				AND a.pm_id = y.pm_id												");
        query.append("				AND a.comp_no = y.comp_no											");
        query.append("			GROUP By a.comp_no, a.pm_id	) AS equipDesc,								");
        query.append("       (SELECT description														");
        query.append("          FROM TADEPT																");
        query.append("         WHERE comp_no = y.comp_no												");
        query.append("           AND dept_id = y.dept_id) deptDesc,										");
        query.append("		 (SELECT description														");
        query.append("		  FROM TAWKCTR																");
        query.append("		  WHERE comp_no = y.comp_no													");
        query.append("		  AND wkctr_id = y.wkctr_id) 							wkCtrDesc,			");
        query.append("       SFACODE_TO_DESC(y.pm_type,y.wo_type||'_TYPE','SYS','','"+user.getLangId()+"') pmTypeDesc,			");
        query.append("       y.pm_type pmType,															");
        query.append("       SFACODE_TO_DESC(y.schedule_type,'SCHEDULE_TYPE','SYS','','"+user.getLangId()+"') scheduleTypeDesc,	");
        query.append("       y.cycle||y.period_type cycle,												");
        query.append("       y.USAGE USAGE,                                                             ");
        query.append("       (SELECT wo_status                                                          ");
        query.append("           FROM TAWORKORDER                                                       ");
        query.append("          WHERE comp_no = x.comp_no                                               ");
        query.append("            AND wkor_id = x.wkor_id) woStatus,                                    ");
        query.append("       x.pmsched_status pmStatusCode,                                             ");
        query.append("        y.pm_id pmId,                                                             ");
        query.append("       (SELECT param2 FROM TACDSYSD WHERE cdsysd_no=y.pm_type AND list_type= y.wo_type||'_TYPE') param,  ");
        query.append("		(SELECT (SELECT b.param1 FROM TACDSYSD b WHERE b.list_type=a.wo_type||'_TYPE' AND b.cdsysd_no= a.pm_type)	");
        query.append("		FROM TAWORKORDER a															");
        query.append("		WHERE a.comp_no = x.comp_no													");
        query.append("		AND a.wkor_id = x.wkor_id	)										woparam,");
        query.append("       x.wkor_id wkorId                                                           ");
        query.append("FROM TAPMSCHED x, TAPMLST y														");
        query.append("WHERE x.comp_no  = y.comp_no														");
        query.append("  AND x.pm_id    = y.pm_id														");
        query.append(this.getWhere(yyyymmdd,type,compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,pmNo, maWoMonthSchedCommonDTO,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
        if("S".equals(type)){
        	query.append("  AND x.wkor_id IN (SELECT wkor_id												");
        	query.append("		   FROM TAWORKORDER															");
        	query.append("		  WHERE comp_no = x.comp_no													");
        	//작업종류
        	query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
        	query.append("			)																		");
        }
        if("C".equals(type)){
        	query.append("AND (SELECT wo_status																");
        	query.append("		   FROM TAWORKORDER															");
        	query.append("		  WHERE comp_no = x.comp_no													");
        	//작업종류
        	query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo, user.getLangId());
        	query.append("			ANd wkor_id = x.wkor_id) = 'C'											");
        }
        
        
        query.getOrderByQuery("x.sched_date, y.description", maWoMonthSchedCommonDTO.getOrderBy(), maWoMonthSchedCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maWoMonthSchedCommonDTO.getIsLoadMaxCount(), maWoMonthSchedCommonDTO.getFirstRow()));
    }
    
    
    public String  findTotalCount(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoMonthSchedCommonDTO.getCompNo();
        String yyyymmdd    = maWoMonthSchedCommonDTO.getYyyymmdd();
        String deptId      = maWoMonthSchedCommonDTO.getDeptId();
        String deptDesc    = maWoMonthSchedCommonDTO.getDeptDesc();
        String type        = maWoMonthSchedCommonDTO.getSchedType();
        String eqLocId     = maWoMonthSchedCommonDTO.getEqLocId();
        String eqLocDesc   = maWoMonthSchedCommonDTO.getEqLocDesc();
        String eqCtgId     = maWoMonthSchedCommonDTO.getEqCtgId();
        String eqCtgDesc   = maWoMonthSchedCommonDTO.getEqCtgDesc();
        String eqCtgTypeId     = maWoMonthSchedCommonDTO.getEqCtgTypeId();
        String eqCtgTypeDesc   = maWoMonthSchedCommonDTO.getEqCtgTypeDesc();
        String mainMngId   = maWoMonthSchedCommonDTO.getMainMngId();
        String mainMngName = maWoMonthSchedCommonDTO.getMainMngName();
        String subMngId    = maWoMonthSchedCommonDTO.getSubMngId();
        String subMngName  = maWoMonthSchedCommonDTO.getSubMngName();
        String isLawEq     = maWoMonthSchedCommonDTO.getIsLawEq();
        String plfTypeId   = maWoMonthSchedCommonDTO.getPlfTypeId();
        String plfTypeDesc = maWoMonthSchedCommonDTO.getPlfTypeDesc();
        String woTypeId    = maWoMonthSchedCommonDTO.getWoTypeId();
        String woTypeDesc  = maWoMonthSchedCommonDTO.getWoTypeDesc();
        String pmTypeId    = maWoMonthSchedCommonDTO.getPmTypeId();
        String pmTypeDesc  = maWoMonthSchedCommonDTO.getPmTypeDesc();
        String wkCtrId     = maWoMonthSchedCommonDTO.getWkCtrId();
        String wkCtrDesc   = maWoMonthSchedCommonDTO.getWkCtrDesc();
        String equipId     = maWoMonthSchedCommonDTO.getEquipId();
        String equipDesc   = maWoMonthSchedCommonDTO.getEquipDesc();
        String pmNo  = maWoMonthSchedCommonDTO.getPmNo();
        if("P".equals(type)){
            type = "";
        }
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM TAPMSCHED x, TAPMLST y                                                        ");
        query.append("WHERE x.comp_no  = y.comp_no                                                      ");
        query.append("  AND x.pm_id    = y.pm_id                                                        ");
        query.append(this.getWhere(yyyymmdd,type,compNo,deptId,deptDesc, eqLocId, eqLocDesc
                ,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
                ,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,pmNo, maWoMonthSchedCommonDTO,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
        if("S".equals(type)){
            query.append("  AND x.wkor_id IN (SELECT wkor_id                                                ");
            query.append("         FROM TAWORKORDER                                                         ");
            query.append("        WHERE comp_no = x.comp_no                                                 ");
            //작업종류
            query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
            query.append("          )                                                                       ");
        }
        if("C".equals(type)){
            query.append("AND (SELECT wo_status                                                             ");
            query.append("         FROM TAWORKORDER                                                         ");
            query.append("        WHERE comp_no = x.comp_no                                                 ");
            //작업종류
            query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo, user.getLangId());
            query.append("          ANd wkor_id = x.wkor_id) = 'C'                                          ");
        }

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthSchedCommonDTO
     * @return List
     */
    public String[][] findSchedule(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String yyyymm      = maWoMonthSchedCommonDTO.getFilterYyyymm().substring(0, 6);
        String compNo      = maWoMonthSchedCommonDTO.getCompNo();
        String deptId      = maWoMonthSchedCommonDTO.getFilterDeptId();
        String deptDesc    = maWoMonthSchedCommonDTO.getFilterDeptDesc();
        String eqLocId     = maWoMonthSchedCommonDTO.getFilterEqLocId();
        String eqLocDesc   = maWoMonthSchedCommonDTO.getFilterEqLocDesc();
        String eqCtgId     = maWoMonthSchedCommonDTO.getFilterEqCtgId();
        String eqCtgDesc   = maWoMonthSchedCommonDTO.getFilterEqCtgDesc();
        String eqCtgTypeId     = maWoMonthSchedCommonDTO.getFilterEqCtgTypeId();
        String eqCtgTypeDesc   = maWoMonthSchedCommonDTO.getFilterEqCtgTypeDesc();
        String mainMngId   = maWoMonthSchedCommonDTO.getFilterMainMngId();
        String mainMngName = maWoMonthSchedCommonDTO.getFilterMainMngName();
        String subMngId    = maWoMonthSchedCommonDTO.getFilterSubMngId();
        String subMngName  = maWoMonthSchedCommonDTO.getFilterSubMngName();
        String isLawEq     = maWoMonthSchedCommonDTO.getFilterIsLawEq();
        String plfTypeId   = maWoMonthSchedCommonDTO.getFilterPlfTypeId();
        String plfTypeDesc = maWoMonthSchedCommonDTO.getFilterPlfTypeDesc();
        String woTypeId    = maWoMonthSchedCommonDTO.getFilterWoTypeId();
        String woTypeDesc  = maWoMonthSchedCommonDTO.getFilterWoTypeDesc();
        String pmTypeId    = maWoMonthSchedCommonDTO.getFilterPmTypeId();
        String pmTypeDesc  = maWoMonthSchedCommonDTO.getFilterPmTypeDesc();
        String wkCtrId     = maWoMonthSchedCommonDTO.getFilterWkCtrId();
        String wkCtrDesc   = maWoMonthSchedCommonDTO.getFilterWkCtrDesc();
        String equipId     = maWoMonthSchedCommonDTO.getFilterEquipId();
        String equipDesc   = maWoMonthSchedCommonDTO.getFilterEquipDesc();
        String pmNo        = maWoMonthSchedCommonDTO.getFilterPmNo();
        String planned     = "P";
        String scheduled   = "S";
        String completed   = "C";

        query.append("SELECT x.tday 								day,						");
        query.append("		 CEIL((TO_NUMBER(SUBSTRB(x.tday, -2, 2)) + 7						");
        query.append("		 - to_number(TO_CHAR(TO_DATE(x.tday,'YYYYMMDD'),'D')))/7) week,		");
        query.append("		 x.dow 									dow,						");
        query.append("		 SUM(DECODE(y.pmSchedStatus,'P',1,0)) 	pCnt,						");
        query.append("		 SUM(DECODE(y.pmSchedStatus,'S',1,0)) 	sCnt,						");
        query.append("		 SUM(DECODE(y.pmSchedStatus,'C',1,0)) 	cCnt						");
        query.append(" FROM TADAY x, (															");
        query.append("					SELECT x.plan_date				planDate,				");
        query.append("							'"+planned+"'			pmSchedStatus			");
        query.append("					FROM TAPMSCHED x, TAPMLST y								");
        query.append("					WHERE x.comp_no  = y.comp_no							");
        query.append("					  AND x.pm_id    = y.pm_id								");
        query.append(this.getWhere(yyyymm,"",compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,pmNo, maWoMonthSchedCommonDTO,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
        query.append("					UNION ALL												");
        query.append("					SELECT x.plan_date				planDate,				");
        query.append("							'"+scheduled+"'			pmSchedStatus			");
        query.append("					FROM TAPMSCHED x, TAPMLST y								");
        query.append("					WHERE x.comp_no  = y.comp_no							");
        query.append("					  AND x.pm_id    = y.pm_id								");
        query.append("					  AND x.wkor_id IN (SELECT wkor_id						");
    	query.append("		   FROM TAWORKORDER													");
    	query.append("		  WHERE comp_no = x.comp_no											");
    	//작업종류
    	query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
    	query.append("			)														");
        query.append(this.getWhere(yyyymm,scheduled,compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,pmNo, maWoMonthSchedCommonDTO,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
        query.append("					UNION ALL												");
        query.append("					SELECT x.plan_date				planDate,				");
        query.append("							'"+completed+"'			pmSchedStatus			");
        query.append("					FROM TAPMSCHED x, TAPMLST y								");
        query.append("					WHERE x.comp_no  = y.comp_no							");
        query.append("					  AND x.pm_id    = y.pm_id								");
        query.append("					  AND (SELECT wo_status									");
        query.append("							FROM TAWORKORDER								");
        query.append("							WHERE comp_no = x.comp_no						");
      //작업종류
    	query.getSysCdQuery("wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
    	query.append("							  AND wkor_id = x.wkor_id) = 'C' 				");
        query.append(this.getWhere(yyyymm,completed,compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,pmNo, maWoMonthSchedCommonDTO,wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
        query.append("				) y															");
        query.append("WHERE x.tday = y.planDate(+)												");
        query.append("  AND substr(x.tday,0,6) = '"+yyyymm+"'									");
        query.append("GROUP BY x.tday, x.week,x.dow												");
        query.append("ORDER BY x.tday															");
        
        
        List resultList = getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.toStringArray(resultList);
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param day
     * @param status
     * @param compNo
     * @param deptId
     * @param deptDesc
     * @return
     * @throws Exception
     */
    private String getWhere(String day, String status, String compNo, String deptId, String deptDesc,
    		String eqLocId, String eqLocDesc, String eqCtgId, String eqCtgDesc, String mainMngId, String mainMngName,
    		String subMngId, String subMngName,String plfTypeId, String plfTypeDesc, String isLawEq,String woTypeId, String woTypeDesc,String pmTypeId, String pmTypeDesc
    		,String equipId, String equipDesc, String pmNo, MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO
    		,String wkCtrId, String wkCtrDesc,String eqCtgTypeId, String eqCtgTypeDesc,User user)
    {        
        QueryBuffer query = new QueryBuffer();
        //날짜 전체 검색(리스트조회 사용)
        if (day.length()>6) {
        	query.append("  AND x.plan_date = '"+day+"'						");
		}
        //월검색(달력조회사용)
        else{
			query.append("  AND substr(x.plan_date,0,6) = '"+day+"'			");
		}
        //조회할때 P조건은 빈칸으로 넣어서 조회조건에서 제외
        //확정관련 쿼리에서는 P를 넣어줘야합니다.
        if (!"S".equals(status)) {
        	query.getAndQuery("x.pmsched_status", status);
		}
    	query.append("  AND x.comp_no 				= '"+compNo+"'				");
//    	query.append("  AND y.is_active = 'Y'									");
    	//법정설비여부
        if(!"".equals(isLawEq)){
        	query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getLikeQuery("b.is_law_eq", isLawEq);
            query.append("									)					");
        }
    	//예방점검기준 번호
    	query.getAndQuery("y.pm_no", pmNo);
    	//부서
    	query.getDeptLevelQuery("y.dept_id", deptId, deptDesc, compNo);
    	//위치
    	if(!"".equals(eqLocId)||!"".equals(eqLocDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqLocLevelQuery("b.eqloc_id", eqLocId, eqLocDesc, compNo);
            query.append("									)					");
        }
    	//종류
    	if(!"".equals(eqCtgId)||!"".equals(eqCtgDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getEqCtgLevelQuery("b.eqctg_id", eqCtgId, eqCtgDesc, compNo);
            query.append("									)					");
        }
    	//담당자(정)
    	if(!"".equals(mainMngId)||!"".equals(mainMngName)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
        			mainMngId, mainMngName);
            query.append("									)					");
        }
    	//담당자(부)
    	if(!"".equals(subMngId)||!"".equals(subMngName)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
        			subMngId, subMngName);
            query.append("									)					");
        }
    	//설비
    	if(!"".equals(equipId)||!"".equals(equipDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("b.equip_id", "b.description", equipId, equipDesc);
            query.append("									)					");
        }
    	
    	//내/외자 구분
    	if(!"".equals(plfTypeId)||!"".equals(plfTypeDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.plf_type", plfTypeId, plfTypeDesc, "PLF_TYPE", compNo,user.getLangId());
            query.append("									)					");
        }
    	//설비유형
    	if(!"".equals(eqCtgTypeId)||!"".equals(eqCtgTypeDesc)){
    		query.append("AND y.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getSysCdQuery("b.eqctg_type", eqCtgTypeId, eqCtgTypeDesc, "EQCTG_TYPE", compNo,user.getLangId());
            query.append("									)					");
        }
    	//작업형태
    	query.getSysCdQuery("y.pm_type", pmTypeId, pmTypeDesc, "y.wo_type||'_TYPE'", compNo,user.getLangId());
    	//작업형태
    	query.getSysCdQuery("y.wo_type", woTypeId, woTypeDesc, "WO_TYPE", compNo,user.getLangId());
    	
        query.getAndQuery("y.cycle", maWoMonthSchedCommonDTO.getCycle());
        query.getAndQuery("y.period_type", maWoMonthSchedCommonDTO.getPeriodType());
        //작업그룹 
        query.getWkCtrLevelQuery("y.wkctr_id", wkCtrId, wkCtrDesc, compNo);
        
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	String pmSchedId = id;

    	query.append("DELETE FROM TAPMSCHED					");
    	query.append("WHERE 1=1								");
        query.getStringEqualQuery("comp_no", compNo);
        query.getAndNumKeyQuery("pmsched_id", pmSchedId);
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    /**
     * 다음 스케쥴 생성할 리스트
     * @author kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthSchedCommonDTO
     * @return
     */
    public String[] nextSchedList(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        String yyyymm     = maWoMonthSchedCommonDTO.getFilterYyyymm().substring(0, 6);
        String compNo     = maWoMonthSchedCommonDTO.getCompNo();
        String deptId     = maWoMonthSchedCommonDTO.getFilterDeptId();
        String deptDesc   = maWoMonthSchedCommonDTO.getFilterDeptDesc();
        String eqLocId     = maWoMonthSchedCommonDTO.getFilterEqLocId();
        String eqLocDesc   = maWoMonthSchedCommonDTO.getFilterEqLocDesc();
        String eqCtgId     = maWoMonthSchedCommonDTO.getFilterEqCtgId();
        String eqCtgDesc   = maWoMonthSchedCommonDTO.getFilterEqCtgDesc();
        String eqCtgTypeId     = maWoMonthSchedCommonDTO.getFilterEqCtgTypeId();
        String eqCtgTypeDesc   = maWoMonthSchedCommonDTO.getFilterEqCtgTypeDesc();
        String mainMngId   = maWoMonthSchedCommonDTO.getFilterMainMngId();
        String mainMngName = maWoMonthSchedCommonDTO.getFilterMainMngName();
        String subMngId    = maWoMonthSchedCommonDTO.getFilterSubMngId();
        String subMngName  = maWoMonthSchedCommonDTO.getFilterSubMngName();
        String isLawEq     = maWoMonthSchedCommonDTO.getFilterIsLawEq();
        String plfTypeId   = maWoMonthSchedCommonDTO.getFilterPlfTypeId();
        String plfTypeDesc = maWoMonthSchedCommonDTO.getFilterPlfTypeDesc();
        String woTypeId    = maWoMonthSchedCommonDTO.getFilterWoTypeId();
        String woTypeDesc  = maWoMonthSchedCommonDTO.getFilterWoTypeDesc();
        String pmTypeId    = maWoMonthSchedCommonDTO.getFilterPmTypeId();
        String pmTypeDesc  = maWoMonthSchedCommonDTO.getFilterPmTypeDesc();
        String wkCtrId     = maWoMonthSchedCommonDTO.getFilterWkCtrId();
        String wkCtrDesc   = maWoMonthSchedCommonDTO.getFilterWkCtrDesc();
        String equipId     = maWoMonthSchedCommonDTO.getFilterEquipId();
        String equipDesc   = maWoMonthSchedCommonDTO.getFilterEquipDesc();
        String pmNo        = maWoMonthSchedCommonDTO.getFilterPmNo();
        String planned     = "P";

    	query.append("SELECT x.pmsched_id pmsched_id				");
        query.append("FROM TAPMSCHED x, TAPMLST y					");
        query.append("WHERE x.comp_no  = y.comp_no					");
        query.append("  AND x.pm_id    = y.pm_id					");
        query.getStringEqualQuery("y.is_active", "Y");
        query.append(this.getWhere(yyyymm,planned,compNo,deptId,deptDesc, eqLocId, eqLocDesc
        		,eqCtgId, eqCtgDesc, mainMngId, mainMngName, subMngId, subMngName
        		,plfTypeId,plfTypeDesc, isLawEq,woTypeId,woTypeDesc,pmTypeId,pmTypeDesc,equipId,equipDesc,pmNo, maWoMonthSchedCommonDTO, wkCtrId,wkCtrDesc,eqCtgTypeId, eqCtgTypeDesc,user));
    	
    	return QueryBuffer.toStringSingleArray(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * W/O 생성
     * @author kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthSchedCommonDTO
     * @param type
     * @param id
     * @return
     */
    public int createWorkOrder(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, String id)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAWORKORDER(															");
    	query.append("		comp_no,		wkor_id,		wo_no,										");
    	query.append("		description,	wo_status,		wo_type,	pm_type,						");
    	query.append("		pm_id,			pmsched_id,		start_date,	end_date,						");
    	query.append("		dept_id,		emp_id,			wo_gen_type,wkor_date,						");
    	query.append("		wkctr_id																	");
    	query.append("		)																			");
    	query.append("SELECT a.comp_no,		SQAWKOR_ID.nextval, SQAWKOR_ID.CURRVAL, 					");
    	query.append("		'['||DECODE(a.pm_type,'INS','PMI','PMW')||']'||a.description,	'P',		DECODE(a.pm_type,'INS','PMI','PMW'),				a.pm_type,			");
    	query.append("		a.pm_id,		a.pmsched_id,		a.sched_date,		a.sched_date,		");
    	query.append("		a.dept_id,		a.main_mng_id,		'PMPLAN',		a.wkor_date,			");
    	query.append("		a.wkctr_id																	");
    	query.append("FROM ( SELECT x.comp_no comp_no,													");
    	query.append("				y.description description,											");
    	query.append("				y.pm_type pm_type,													");
    	query.append("				y.pm_id pm_id,														");
    	query.append("				x.pmsched_id pmsched_id,											");
    	query.append("				y.dept_id dept_id,													");
    	query.append("				x.sched_date sched_date,											");
    	query.append("				x.sched_date wkor_date,												");
        query.append("				(SELECT MIN(b.main_mng_id)											");
        query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b									");
        query.append("					WHERE a.comp_no = b.comp_no										");
        query.append("						AND a.equip_id = b.equip_id									");
        query.append("						AND a.pm_id = y.pm_id										");
        query.append("					GROUP By a.comp_no, a.pm_id	) AS main_mng_id,					");
    	query.append("				x.sched_date plan_date,												");
    	query.append("				y.wkctr_id wkctr_id													");
        query.append("		FROM TAPMSCHED x, TAPMLST y													");
        query.append("		WHERE x.comp_no  = y.comp_no												");
        query.append("		  AND x.pm_id    = y.pm_id													");
    	query.append("		  AND x.wkor_id is null														");
        query.getStringEqualQuery("y.is_active", "Y");
        query.getStringEqualQuery("x.pmsched_status", "P");
        query.getAndNumKeyQuery("x.pmsched_id", id);
    	query.append("		) a																			");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();

    	query.append("INSERT INTO TAWOEQUIP(comp_no,woequip_id,wkor_id,equip_id)			");
    	query.append("SELECT a.comp_no,SQAWOEQUIP_ID.nextval,a.wkor_id,b.equip_id			");
    	query.append("FROM TAWORKORDER a, TAPMEQUIP b										");
    	query.append("WHERE a.comp_no = b.comp_no											");
    	query.append("AND a.pm_id = b.pm_id													");
        query.getStringEqualQuery("a.wo_status", "P");
    	query.append("AND a.wo_type IN ('PMI','PMW')										");
    	query.append("AND a.pmsched_id IN													");
    	query.append("	( SELECT x.pmsched_id												");
        query.append("		FROM TAPMSCHED x, TAPMLST y										");
        query.append("		WHERE x.comp_no  = y.comp_no									");
        query.append("		  AND x.pm_id    = y.pm_id										");
        query.getStringEqualQuery("y.is_active", "Y");
        query.getAndNumKeyQuery("x.pmsched_id", id);
    	query.append("		) 																");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    
    /**
     * 작업자 생성
     * @author kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthSchedCommonDTO
     * @param type
     * @param id
     * @return
     */
    public int createWoCraft(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, String id)
    {
    	QueryBuffer query = new QueryBuffer();
        String compNo      = maWoMonthSchedCommonDTO.getCompNo();

    	query.append("INSERT INTO TAWOCRAFT(																");
    	query.append("		comp_no,		wocraft_id,		wkor_id,										");
    	query.append("		emp_id,			start_date,		end_date										");
    	query.append("		)																				");
    	query.append("SELECT x.comp_no,		SQAWOCRAFT_ID.NEXTVAL, x.wkor_id,								");
        query.append("				(SELECT MIN(b.main_mng_id)												");
        query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b										");
        query.append("					WHERE a.comp_no = b.comp_no											");
        query.append("						AND a.equip_id = b.equip_id										");
        query.append("						AND a.pm_id = y.pm_id											");
        query.append("						AND a.comp_no = y.comp_no										");
        query.append("					GROUP By a.comp_no, a.pm_id	) AS main_mng_id,						");
    	query.append("		x.sched_date,																	");
    	query.append("		x.sched_date																	");
    	query.append("FROM TAPMSCHED x, TAPMLST y															");
    	query.append("WHERE x.comp_no = y.comp_no															");
    	query.append("  AND x.pm_id = y.pm_id																");
        query.getStringEqualQuery("x.comp_no", compNo);
        query.getAndNumKeyQuery("x.pmsched_id", id);
    	query.append("  AND   (SELECT MIN(b.main_mng_id)                                                           ");
    	query.append("                    FROM TAPMEQUIP a, TAEQUIPMENT b                                               ");
    	query.append("                    WHERE a.comp_no = b.comp_no                                                   ");
    	query.append("                        AND a.equip_id = b.equip_id                                               ");
    	query.append("                        AND a.pm_id = y.pm_id                                                 ");
    	query.append("                        AND a.comp_no = y.comp_no                                             ");
    	query.append("                    GROUP BY a.comp_no, a.pm_id    ) is not null      ");

    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    /**
     * 작업자재 생성
     * @author kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthSchedCommonDTO
     * @param type
     * @param id
     * @return
     */
    public int createWoPart(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, String id)
    {
    	QueryBuffer query = new QueryBuffer();
        String compNo      = maWoMonthSchedCommonDTO.getCompNo();

    	query.append("INSERT INTO TAWOPARTS(																");
    	query.append("		comp_no,		wopart_id,		wkor_id,										");
    	query.append("		wcode_id,		part_id,		use_qty											");
    	query.append("		)																				");
    	query.append("SELECT x.comp_no,		SQAWOPART_ID.NEXTVAL, x.wkor_id,								");
    	query.append("		(SELECT wcode_id FROM TADEPT WHERE dept_id = 									");
    	query.append("			(SELECT dept_id FROM TAPMLST WHERE comp_no = x.comp_no AND pm_id=x.pm_id)	");
    	query.append("			AND comp_no = x.comp_no),													");
    	query.append("		y.part_id,																		");
    	query.append("		y.use_qty																		");
    	query.append("FROM TAPMSCHED x, TAPMPART y															");
    	query.append("WHERE x.comp_no = y.comp_no															");
    	query.append("  AND x.pm_id = y.pm_id																");
        query.getStringEqualQuery("x.comp_no", compNo);
        query.getAndNumKeyQuery("x.pmsched_id", id);
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    /**
     * 점검내용 생성
     * @author kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthSchedCommonDTO
     * @param type
     * @param id
     * @return
     */
    public int createWoPoint(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, String id)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo      = maWoMonthSchedCommonDTO.getCompNo();

        query.append("INSERT INTO TAWOPOINT(                                                                ");
        query.append("      comp_no,        wopoint_id,             wkor_id,                                ");
        query.append("      pm_point_id,    pm_point_rslt_status,   pm_point_rep_status                     ");
        query.append("      )                                                                               ");
        query.append("SELECT x.comp_no,     SQAWOPOINT_ID.NEXTVAL,  x.wkor_id,                              ");
        query.append("       y.pm_point_id, (select cdsysd_no from 											");
        query.append("                (select * from tacdsysd												");
        query.append("                where list_type='PM_POINT_RSLT_STATUS'								");
        query.append("                order by ord_no)														");
        query.append("                where rownum=1),              'GD'                                    ");
        query.append("FROM TAPMSCHED x, TAPMPOINT y                                                         ");
        query.append("WHERE x.comp_no = y.comp_no                                                           ");
        query.append("  AND x.pm_id = y.pm_id                                                               ");
        query.getStringEqualQuery("x.comp_no", compNo);
        query.getAndNumKeyQuery("x.pmsched_id", id);
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
    /**
     * 작업 설비 생성
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoMonthSchedCommonDTO
     * @param id
     * @return
     */
    public int createWoEquip(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, String id)
    {   
        QueryBuffer query = new QueryBuffer();
        String compNo      = maWoMonthSchedCommonDTO.getCompNo();

        query.append("INSERT INTO TAWOEQUIP(                                                                ");
        query.append("      comp_no,        woequip_id,             wkor_id,                                ");
        query.append("      equip_id,       description                         ");
        query.append("      )                                                                               ");
        query.append("SELECT x.comp_no,     SQAWOEQUIP_ID.NEXTVAL,  x.wkor_id,                              ");
        query.append("       y.equip_id,    y.description                       ");
        query.append("FROM TAPMSCHED x, TAPMEQUIP y                                                         ");
        query.append("WHERE x.comp_no = y.comp_no                                                           ");
        query.append("  AND x.pm_id = y.pm_id                                                               ");
        query.getStringEqualQuery("x.comp_no", compNo);
        query.getAndNumKeyQuery("x.pmsched_id", id);
        
        return this.getJdbcTemplate().update(query.toString());
    }
    
    /**
     * 작업일정계획상태 변경
     * @author kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmschedList
     * @param maWoMonthSchedCommonDTO
     * @param type
     * @param id
     * @return
     */
    public int updatePmSchedStatus(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, String id)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAPMSCHED x SET x.pmsched_status = 'S'								");
    	query.append("						,x.wkor_id = (SELECT wkor_id						");
    	query.append("										FROM TAWORKORDER					");
    	query.append("									   WHERE comp_no = x.comp_no			");
    	query.append("									     AND pmsched_id = x.pmsched_id)		");
    	query.append("WHERE 1=1 																");
        query.getAndNumKeyQuery("x.pmsched_id", id);
        query.getStringEqualQuery("x.comp_no", maWoMonthSchedCommonDTO.getCompNo());
    	query.append("  AND (SELECT is_active 													");
    	query.append("		   FROM TAPMLST														");
    	query.append("		   WHERE comp_no = x.comp_no										");
    	query.append("			 AND pm_id = x.pm_id) = 'Y'										");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    /**
     * 주기에 의한 다음 계획 생성
     * @author kim21017
     * @version $Id: MaWoMonthSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmschedList
     * @param maWoMonthSchedCommonDTO
     * @param type
     * @param id
     * @return
     */
    public int updateLastSchDate(MaWoMonthSchedCommonDTO maWoMonthSchedCommonDTO, String id)
    {
    	QueryBuffer query = new QueryBuffer();
        String compNo     = maWoMonthSchedCommonDTO.getCompNo();
        
    	query.append("UPDATE TAPMLST a SET a.last_sch_date = 															");
    	query.append("		DECODE(a.period_type,																		");
    	query.append("			'Y',to_char(add_months(to_date(a.last_sch_date,'yyyymmdd'), 1*a.cycle*12), 'yyyymmdd'),	");
    	query.append("			'M',to_char(add_months(to_date(a.last_sch_date,'yyyymmdd'), a.cycle*1), 'yyyymmdd'),	");
    	query.append("			'W',to_char(to_date(a.last_sch_date,'yyyymmdd')+1*a.cycle*7, 'yyyymmdd'),				");
    	query.append("			'D',to_char(to_date(a.last_sch_date,'yyyymmdd')+a.cycle*1, 'yyyymmdd'))					");
    	query.append("WHERE 1=1																							");
        query.getStringEqualQuery("a.comp_no", compNo);
        query.getStringEqualQuery("a.is_active", "Y");
    	query.append("  AND a.pm_id IN (SELECT pm_id																	");
    	query.append("					FROM TAPMSCHED																	");
    	query.append("					WHERE comp_no = a.comp_no														");
        query.getAndNumKeyQuery("pmsched_id", id);
    	query.append("		)																							");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    public String pmSchedStatus(String id, String compNo){
    	
    	QueryBuffer query = new QueryBuffer(); 
    	
    	query.append("SELECT pmsched_status				");
        query.append("FROM TAPMSCHED					");
        query.append("WHERE 1=1							");
        query.getAndNumKeyQuery("pmsched_id", id);
        query.getStringEqualQuery("comp_no", compNo);
        
    	return QueryBuffer.listToString(this.getJdbcTemplate().queryForList(query.toString()));
    }
    
    public void SP_PM_MAKE_WO_BYONE(String compNo, String userNo, String pmschedId) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("begin                                                 ");
        query.append("SP_PM_MAKE_TO_WO('"+compNo+"',"+pmschedId+"); ");
//        query.append("SP_PM_MAKE_WO_BYONE('"+compNo+"',"+pmschedId+"); ");
        query.append("end;                                                  ");
        
        this.getJdbcTemplate().execute(query.toString());
    }
}