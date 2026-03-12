package dream.work.pmi.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pmi.list.dao.WorkPmiListDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;

/**
 * 점검작업 - 목록 dao
 * @author  kim21017
 * @version $Id: WorkPmiListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmiListDAOTarget"
 * @spring.txbn id="workPmiListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkPmiListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @return List
     */
    public List findList(WorkPmiCommonDTO workPmiCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workPmiCommonDTO.getCompNo();
        
        query.append("SELECT																		");
        query.append("		''															seqNo		");
        query.append("		,''															isDelCheck	");
        query.append("      ,x.description         													");
        query.append("		,x.wkor_date												wkorDate	");
        query.append("		,(SELECT item_no														");
        query.append("		   FROM TAEQUIPMENT														");
        query.append("		  WHERE comp_no = x.comp_no												");
        query.append("			AND equip_id = x.equip_id) 								equipNo		");
        query.append("       ,(SELECT MAX(aa.eqasmb_desc) 					                        ");
        query.append("       	 FROM TAPMPOINT aa                          					    ");
        query.append("          WHERE x.comp_no = aa.comp_no                                        ");
        query.append("            AND x.pm_id = aa.pm_id)			              		eqasmbDesc  ");
        query.append("       ,(SELECT cc.description                                        					");
        query.append("       	 FROM TACDSYSD cc                                         						");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             ");
        query.append("         	  AND cc.cdsysd_no = (SELECT bb.airport_code                                    ");
        query.append("       	 						FROM TAEQUIPMENT aa, TAEQLOC bb                         ");
        query.append("          					   WHERE aa.comp_no = bb.comp_no                            ");
        query.append("            						 AND aa.eqloc_id = bb.eqloc_id			    			");
        query.append("            						 AND aa.equip_id = x.equip_id))		as airportDesc      ");
        query.append("       ,(SELECT bb.full_desc                                           					");
        query.append("       	 FROM TAEQUIPMENT aa, TAEQLOC bb                                          		");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id			    									");
        query.append("            AND aa.equip_id = x.equip_id)          	                  as eqlocDesc	    ");
        query.append("		,(SELECT description													");
        query.append("		    FROM TAEQUIPMENT													");
        query.append("		   WHERE comp_no = x.comp_no											");
        query.append("			 AND equip_id = x.equip_id) 							equipDesc	");
        query.append("		,(SELECT SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"')	FROM DUAL) shiftType				");
        query.append("		,(SELECT description													");
        query.append("		    FROM TADEPT															");
        query.append("		   WHERE comp_no = x.comp_no											");
        query.append("			 AND dept_id = x.dept_id) 								deptDesc	");
        query.append("		,(SELECT SFACODE_TO_DESC(x.pm_type, x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"') FROM DUAL)	pmType			");
        query.append("		,(SELECT SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"') FROM DUAL) 		workKind			");
        query.append("		,x.pmsched_status										PMSCHEDSTATUS	");
        query.append("		,(SELECT SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getLangId()+"') FROM DUAL)	PMSCHEDSTATUSDESC	");
        query.append("		,x.work_time												workTime	");
        query.append("		,(SELECT a.emp_name														");
        query.append("		   FROM TAEMP a															");
        query.append("		  WHERE a.comp_no = x.comp_no											");
        query.append("			AND a.emp_id = x.emp_id) 								empDesc		");
        query.append("		,x.remark																");
        query.append("		,x.pminslist_id												pminslistId	");
        query.append("		,(SELECT a.param2 FROM TACDSYSD a WHERE a.list_type = 'WORK_KIND' AND a.cdsysd_no = y.work_kind) param 	");
        query.append("		,y.work_kind												workKindId	");
        query.append("		,z.examiner																");
        query.append("		,z.aircraft																");
        query.append("		,z.fly_time													flyTime		");
        query.append("       ,(SELECT                                                                               ");
	    query.append("               NVL((SELECT                                                                    ");
	    query.append("                          bb.key_name                                                         ");
	    query.append("                    FROM TALANG bb                                                            ");
	    query.append("                    WHERE 1=1                                                                 ");
	    query.append("                    AND   bb.lang='"+user.getLangId()+"'                                      ");
	    query.append("                    AND   bb.key_type = 'CODESET'			                                    ");
	    query.append("                    AND   bb.key_no = 'CYCLE_TYPE.'||y.cycle 	                                ");
	    query.append("                   ), aa.description)                                                         ");
	    query.append("         FROM  TACDSYSD aa                                                                    ");
	    query.append("         WHERE 1=1                                                                            ");
	    query.append("         AND   aa.is_use = 'Y'                                                                ");
	    query.append("         AND   aa.cdsysd_no = y.cycle                                              		    ");
	    query.append("         AND   aa.list_type = 'CYCLE_TYPE'                                            		");
	    query.append("       )                                                                 	AS cycle     	");
        query.append("		,(SELECT c.description  												");
        query.append("			FROM TACDSYSD c  													");
        query.append("         WHERE c.list_type = 'AIRPORT_CODE' 									");
        query.append("        	 AND c.cdsysd_no = (SELECT b.airport_code  							");
        query.append("                              FROM TAEQUIPMENT A INNER JOIN TAEQLOC b 		");
        query.append("                                ON A.comp_no = b.comp_no 						");
        query.append("                               AND A.eqloc_id = b.eqloc_id 					");
        query.append("                             WHERE A.comp_no = '"+user.getCompNo()+"' 		");
        query.append("                               AND A.equip_id = x.equip_id 					");
        query.append("                            ) 												");
        query.append("       ) 															airport		");
        query.append("       , (SELECT SFACODE_TO_DESC(x.pm_point_rslt_status, 'PM_POINT_RSLT_STATUS','SYS','','"+user.getLangId()+"') FROM DUAL)	rsltStatus	");        
        query.append("       , NVL(x.is_datachanged, 'N')		AS isDataChanged						");
        query.append("       , x.appr_date                                              apprDate    ");
        query.append("       , x.appr_by                                                apprBy      ");
        query.append("       , x.review_date                                            reviewDate  ");
        query.append("       , x.review_by                                              reviewBy    ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.appr_by) apprByName   ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.review_by) reviewByName    ");
        query.append("FROM  TAPMINSLIST x INNER JOIN TAPMLST y										");
        query.append("		ON x.comp_no = y.comp_no												");
        query.append("  	AND x.pm_id = y.pm_id													");
        query.append(" 	 LEFT OUTER JOIN TAPMFINSLIST z												");
        query.append("		ON x.comp_no = z.comp_no												");
        query.append("  	AND x.pminslist_id = z.pminslist_id										");
        query.append("WHERE 1=1																								");
        query.append("  AND x.comp_no = '"+compNo+"'																		");
        query.append(this.getWhere(workPmiCommonDTO,user));
        query.getOrderByQuery("x.wkor_date", workPmiCommonDTO.getOrderBy(), workPmiCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmiCommonDTO.getIsLoadMaxCount(), workPmiCommonDTO.getFirstRow()));
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkPmiListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
		
    	query.append("DELETE FROM TAPMINSLIST				");
    	query.append("WHERE pminslist_id	= '"+id+"'		");
    	query.append("  AND comp_no	 		= '"+compNo+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
    public int deletePoint(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("DELETE FROM TAPMINSPOINT				");
    	query.append("WHERE pminslist_id	= '"+id+"'		");
    	query.append("  AND comp_no			= '"+compNo+"'	");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }

    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkPmiListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkPmiCommonDTO workPmiCommonDTO, User user)
    {        
    	String lang = user.getLangId();
    	
        QueryBuffer query = new QueryBuffer();
        String startDate = workPmiCommonDTO.getFilterStartDate();
        String endDate = workPmiCommonDTO.getFilterEndDate();
        String compNo  =workPmiCommonDTO.getCompNo();
        
        if (!"".equals(workPmiCommonDTO.getPminslistId()))
        {
            query.getAndQuery("x.pminslist_id", workPmiCommonDTO.getPminslistId());
            return query.toString();
        }
        //작업명
        query.getLikeQuery("y.description",workPmiCommonDTO.getFilterWkOrDesc() );
        //점검일자
        query.getAndDateQuery("x.wkor_date", startDate, endDate);
        //법정설비
        if(!"".equals(workPmiCommonDTO.getFilterIsLawEq())){
        	query.append("AND EXISTS (SELECT 1  					");
        	query.append("				FROM TAEQUIPMENT a			");
        	query.append("			   WHERE 1=1					");
        	query.append("			   	 AND a.comp_no = x.comp_no AND a.equip_id = x.equip_id	");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getAndQuery("a.is_law_eq", workPmiCommonDTO.getFilterIsLawEq());
        	query.append("			  )								");
        }
    	//작업종류
    	query.getSysCdQuery("x.wo_type", workPmiCommonDTO.getFilterWoTypeId(), workPmiCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", compNo,lang);
    	
    	query.getSysCdQuery("x.pmsched_status", workPmiCommonDTO.getPmschedStatus(), workPmiCommonDTO.getPmschedStatusDesc(), "PMSCHED_STATUS", compNo,lang);
    	//작업분류
        query.getSysCdQuery("y.work_kind", workPmiCommonDTO.getWorkKind(),workPmiCommonDTO.getWorkKindDesc(), "WORK_KIND", compNo,lang);
        // 주기
        query.getAndQuery("y.cycle", workPmiCommonDTO.getFilterCycle());
        // 주기타입
        query.getAndQuery("y.period_type", workPmiCommonDTO.getFilterPeriodType());
        
        //예방작업번호
    	if(!"".equals(workPmiCommonDTO.getFilterPmNo())){
    		query.append("AND EXISTS (SELECT 1  			");
        	query.append("				FROM TAPMLST a		");
        	query.append("			   WHERE 1=1			");
        	query.append("			   	 AND a.comp_no = x.comp_no ");
        	query.append("               AND a.pm_id=x.pm_id       ");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getAndQuery("a.pm_no", workPmiCommonDTO.getFilterPmNo());
        	query.append("			 )						");
    	}
        //부서
        query.getDeptLevelQuery("x.dept_id", workPmiCommonDTO.getFilterDeptId(), workPmiCommonDTO.getFilterDeptDesc(), compNo);
        //설비
        if(!"".equals(workPmiCommonDTO.getFilterEquipId())||!"".equals(workPmiCommonDTO.getFilterEquipDesc())){
        	query.append("AND EXISTS (SELECT 1  						            ");
        	query.append("					  FROM TAEQUIPMENT b					");
        	query.append("					 WHERE 1=1								");
        	query.getStringEqualQuery("b.comp_no", compNo);
        	query.append("                     AND b.equip_id = x.equip_id          ");
        	query.getCodeLikeQuery("b.equip_id", "b.description", workPmiCommonDTO.getFilterEquipId(), workPmiCommonDTO.getFilterEquipDesc());
            query.append("					)										");
        }
        //관리자(정)
        if(!"".equals(workPmiCommonDTO.getFilterMainMngId())||!"".equals(workPmiCommonDTO.getFilterMainMngName())){
        	query.append("AND EXISTS (SELECT 1  					                ");
        	query.append("				FROM TAEQUIPMENT	b				        ");
        	query.append("			   WHERE 1=1							        ");
        	query.getStringEqualQuery("b.comp_no", compNo);
        	query.append("                AND b.equip_id = x.equip_id               ");
        	query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
            		workPmiCommonDTO.getFilterMainMngId(), workPmiCommonDTO.getFilterMainMngName());
            query.append("					)										");
        }
        //관리자(부)
        if(!"".equals(workPmiCommonDTO.getFilterSubMngId())||!"".equals(workPmiCommonDTO.getFilterSubMngName())){
        	query.append("AND EXISTS (SELECT 1  					                ");
        	query.append("					   FROM TAEQUIPMENT	b					");
        	query.append("					  WHERE 1=1								");
        	query.getStringEqualQuery("b.comp_no", compNo);
            query.append("                AND b.equip_id = x.equip_id               ");
        	query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
            		workPmiCommonDTO.getFilterSubMngId(), workPmiCommonDTO.getFilterSubMngName());
            query.append("					)										");
        }
        
        //설비유형
        if(!"".equals(workPmiCommonDTO.getFilterEqCtgTypeId())||!"".equals(workPmiCommonDTO.getFilterEqCtgTypeDesc())){
            query.append("AND EXISTS (SELECT 1  					                ");
        	query.append("					   FROM TAEQUIPMENT	b					");
        	query.append("					  WHERE 1=1								");
        	query.getStringEqualQuery("b.comp_no", compNo);
            query.append("                AND b.equip_id = x.equip_id               ");
        	query.getSysCdQuery("b.eqctg_type", workPmiCommonDTO.getFilterEqCtgTypeId(), workPmiCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", compNo,lang);
            query.append("					)										");
        }
        //위치
        if(!"".equals(workPmiCommonDTO.getFilterEqLocId())||!"".equals(workPmiCommonDTO.getFilterEqLocDesc())){
            query.append("AND EXISTS (SELECT 1  					                ");
        	query.append("					   FROM TAEQUIPMENT	b					");
        	query.append("					  WHERE 1=1								");
        	query.getStringEqualQuery("b.comp_no", compNo);
        	query.append("                AND b.equip_id = x.equip_id               ");
        	query.getEqLocLevelQuery("b.eqloc_id", workPmiCommonDTO.getFilterEqLocId(), workPmiCommonDTO.getFilterEqLocDesc(), compNo);
            query.append("					)										");
        }
        //종류
        if(!"".equals(workPmiCommonDTO.getFilterEqCtgId())||!"".equals(workPmiCommonDTO.getFilterEqCtgDesc())){
            query.append("AND EXISTS (SELECT 1                                      ");
        	query.append("					   FROM TAEQUIPMENT	b					");
        	query.append("					  WHERE 1=1								");
        	query.getStringEqualQuery("b.comp_no", compNo);
            query.append("                AND b.equip_id = x.equip_id               ");
        	query.getEqCtgLevelQuery("b.eqctg_id", workPmiCommonDTO.getFilterEqCtgId(), workPmiCommonDTO.getFilterEqCtgDesc(), compNo);
            query.append("					)										");
        }
        //관리검사
    	if("Y".equals(workPmiCommonDTO.getFilterMngIns())){
    		query.append("AND x.pminssched_id IN (SELECT a.pminssched_id		");
        	query.append("					 		FROM TAMNGINSEQUIP a        ");
        	query.append("					 	   WHERE 1=1                    ");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
            query.append("						 )								");
        }
    	// 점검분류별 검색
    	if("RINS".equals(workPmiCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND NVL(y.work_kind,'N') = 'N'												");
        }
        else if(!"".equals(workPmiCommonDTO.getWorkKindGrp()))
        {
        	query.append("AND EXISTS (SELECT 1 											                ");
        	query.append("						FROM TACDSYSD a											");
        	query.append("					   WHERE a.list_type = 'WORK_KIND'							");
        	query.append("                       AND a.cdsysd_no = y.work_kind                          ");
        	query.append("						 AND a.param1 = '"+workPmiCommonDTO.getWorkKindGrp()+"'	");
        	query.append("					 )															");
        }
    	
    	//점검결과상태
        if("GD".equals(workPmiCommonDTO.getFilterRsltStatusId()))
        {
        	query.append("  AND x.pmsched_status = 'C'									");
        	query.append("  AND 0 = (SELECT count(1)                                    ");
        	query.append("           FROM   TAPMINSPOINT A                             	");
        	query.append("           WHERE  A.pminslist_id = x.pminslist_id           	");
        	query.append("           AND    NVL(pm_point_rslt_status, 'BD') <> 'GD')   	");
        }
        else if("BD".equals(workPmiCommonDTO.getFilterRsltStatusId()))
        {
        	query.append("  AND x.pmsched_status = 'C'									");
        	query.append("  AND 0 <> (SELECT count(1)                                   ");
        	query.append("            FROM   TAPMINSPOINT A                            	");
        	query.append("            WHERE  A.pminslist_id = x.pminslist_id          	");
        	query.append("            AND    NVL(pm_point_rslt_status, 'BD') <> 'GD')	");
        }
        
        //점검기한 초과예정
        if("EXCSCHED".equals(workPmiCommonDTO.getFilterExcSchedId()))
        {
        	query.append("AND NVL(x.pmsched_status,'N') <> 'C' 								");
            query.append("AND x.wkor_date = TO_CHAR(SYSDATE-NVL(y.period_date, 0)+1, 'YYYYMMDD')	");
        } else if("EXCEED".equals(workPmiCommonDTO.getFilterExcSchedId()))
        {
        	query.append("AND NVL(x.pmsched_status,'N') <> 'C' 								");
        	query.append("AND x.wkor_date < TO_CHAR(SYSDATE-NVL(y.period_date, 0)+1, 'YYYYMMDD')	");
        }
    	
        query.getWkCtrLevelQuery("x.wkctr_id", workPmiCommonDTO.getFilterWkCtrId(), workPmiCommonDTO.getFilterWkCtrDesc(), compNo);
        
        query.getAndQuery("NVL(y.is_stopeq, 'N')", workPmiCommonDTO.getFilterIsStopEq());
        
        query.getAndQuery("NVL(x.is_datachanged, 'N')", workPmiCommonDTO.getFilterIsDataChanged());

        //작업형태
        query.getSysCdQuery("x.pm_type", workPmiCommonDTO.getFilterPmTypeId(), workPmiCommonDTO.getFilterPmTypeDesc(), "PMI_TYPE", compNo,user.getLangId());
        
        query.getAndQuery("y.is_active", "Y");
        
        return query.toString();
    }

    public String findTotalCount(WorkPmiCommonDTO workPmiCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workPmiCommonDTO.getCompNo();
        
        query.append("SELECT                                                                        ");
        query.append("      COUNT(1)                                                                ");
        query.append("FROM  TAPMINSLIST x INNER JOIN TAPMLST y										");
        query.append("		ON x.comp_no = y.comp_no												");
        query.append("  	AND x.pm_id = y.pm_id													");
        query.append("   LEFT OUTER JOIN TAPMFINSLIST z                                             ");
        query.append("      ON x.comp_no = z.comp_no                                                ");
        query.append("      AND x.pminslist_id = z.pminslist_id                                     ");
        query.append("WHERE 1=1                                                                     ");
        query.append("  AND  x.comp_no = '"+compNo+"'                                               ");
        query.append(this.getWhere(workPmiCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

	public List pmCklistExcelExport(String selectId, String compNo)
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("	SELECT	x.pminslist_id													pminslistId	");
		query.append("			,(SELECT description														");
		query.append("				FROM TAEQUIPMENT														");
		query.append("			   WHERE comp_no = x.comp_no												");
		query.append("				 AND equip_id = x.equip_id) 								equipDesc	");
		query.append("			,x.description													pmDesc		");
		query.append("			,TO_CHAR(TO_DATE(x.start_date,'yyyymmdd'),'YYYY-MM-DD')			startDate	");
		query.append("			,x.start_time													pmiFromTime	");
		query.append("			,TO_CHAR(TO_DATE(x.end_date,'yyyymmdd'),'YYYY-MM-DD')			endDate		");
		query.append("			,x.end_time														pmiToTime	");
		query.append("			,x.work_time													workTime	");
		query.append("			,(SELECT aa.emp_no FROM TAEMP aa WHERE aa.comp_no = x.comp_no AND aa.emp_id = x.emp_id) empNo	");
		query.append("			,y.pminspoint_id												pmInsPointId ");
		query.append("			,(SELECT check_point FROM TAPMPOINT WHERE pm_point_id =y.pm_point_id)	pmPointDesc	");
		query.append("			,SFACODE_TO_DESC(z.check_type,'CHECK_TYPE','SYS','','ko') 	checkTypeDesc	");
		//query.append("			,SFACODE_TO_DESC(y.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','ko') rsltStatusDesc	");
		query.append("			,y.pm_point_rslt_status										rsltStatusDesc	");
		query.append("			,y.result_value													resultVal	");
		query.append("			,z.check_min													checkMin	");
		query.append("			,z.check_basis_val											checkBasisVal	");
		query.append("			,z.check_max													checkMax	");
		query.append("			,z.uom															uom			");
		query.append("	FROM	TAPMINSLIST x																");
		query.append("	JOIN	TAPMINSPOINT y																");
		query.append("	ON		x.pm_id = y.pm_id															");
		query.append("	AND		x.pminssched_id = y.pminssched_id											");
		query.append("	INNER JOIN TAPMPOINT z																");
		query.append("	ON		y.pm_point_id = z.pm_point_id												");
		query.append("	WHERE	1=1																			");
		query.append("	AND		x.comp_no = '"+compNo+"'													");
		query.append("	AND		x.pminslist_id in ('"+selectId+"')											");
		query.append("	ORDER BY x.pminslist_id, x.start_date, y.pm_point_id								");

		List resultList=  getJdbcTemplate().queryForList(query.toString());
		return resultList;
	}
	
	
	@Override
	public List getPmCklistHeader(String[] id, int[] width, String[] value)
	{
        QueryBuffer query = new QueryBuffer();
        
        for (int i = 0; i < id.length; i++) {
        	if (i != 0) {
                query.append("UNION ALL                           		");
			}
		
	        query.append("SELECT                                    	");
	        query.append("         '"+id[i]+"'			AS ID           ");
	        query.append("        ,'"+width[i]+"'		AS WIDTH        ");
	        query.append("        ,'center'				AS ALIGN        ");
	        query.append("        ,'str'				AS SORT         ");
	        query.append("        ,'ro'					AS TYPE         ");
	        query.append("        ,'false'				AS HIDDEN       ");
	        query.append("        ,'"+value[i]+"'		AS VALUE        ");
	        query.append("        ,'10'        			AS HEIGHT       ");
	        query.append("FROM dual										");
        }
        
        return getJdbcTemplate().queryForList(query.toString());
    }

	@Override
	public List pmCkresultExcelExport(WorkPmiCommonDTO workPmiCommonDTO, User user) {
		QueryBuffer query = new QueryBuffer();
        String compNo = workPmiCommonDTO.getCompNo();
		
		query.append("	SELECT	x.pminslist_id													pminslistId	");
		query.append("			,(SELECT description														");
		query.append("				FROM TAEQUIPMENT														");
		query.append("			   WHERE comp_no = x.comp_no												");
		query.append("				 AND equip_id = x.equip_id) 								equipDesc	");
		query.append("			,x.description													pmDesc		");
		query.append("			,TO_CHAR(TO_DATE(x.start_date,'yyyymmdd'),'YYYY-MM-DD')			startDate	");
		query.append("			,x.start_time													pmiFromTime	");
		query.append("			,TO_CHAR(TO_DATE(x.end_date,'yyyymmdd'),'YYYY-MM-DD')			endDate		");
		query.append("			,x.end_time														pmiToTime	");
		query.append("			,x.work_time													workTime	");
		query.append("			,(SELECT aa.emp_no FROM TAEMP aa WHERE aa.comp_no = x.comp_no AND aa.emp_id = x.emp_id) empNo	");
		query.append("			,p.pminspoint_id												pmInsPointId ");
		query.append("			,(SELECT check_point FROM TAPMPOINT WHERE pm_point_id =p.pm_point_id)	pmPointDesc	");
		query.append("			,SFACODE_TO_DESC(z.check_type,'CHECK_TYPE','SYS','','ko') 	checkTypeDesc	");
		query.append("			,SFACODE_TO_DESC(p.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','ko') rsltStatusDesc	");
		query.append("			,p.result_value													resultVal	");
		query.append("			,z.check_min													checkMin	");
		query.append("			,z.check_basis_val											checkBasisVal	");
		query.append("			,z.check_max													checkMax	");
		query.append("			,z.uom															uom			");
		query.append("	FROM	TAPMINSLIST x																");
		query.append("	INNER JOIN TAPMLST y																");
		query.append("	ON		x.comp_no = y.comp_no														");
		query.append("	AND		x.pm_id = y.pm_id															");
		query.append("	JOIN 	TAPMINSPOINT p																");
		query.append("	ON		x.comp_no = p.comp_no														");
		query.append("	AND		x.pminslist_id = p.pminslist_id												");
		query.append("	INNER JOIN TAPMPOINT z																");
		query.append("	ON		p.pm_point_id = z.pm_point_id												");
		query.append("	WHERE	1=1																			");
		query.append("	AND		x.comp_no = '"+compNo+"'													");
		query.append("	AND		x.pmsched_status = 'C'														");
        query.append(	this.getWhere(workPmiCommonDTO,user));
		query.append("	ORDER BY x.pminslist_id, x.start_date, p.pm_point_id								");

		List resultList=  getJdbcTemplate().queryForList(query.toString());
		return resultList;
	}
}