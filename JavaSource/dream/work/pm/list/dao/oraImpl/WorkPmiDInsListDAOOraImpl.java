package dream.work.pm.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.WorkPmiDInsListDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;

/**
 * WorkPmiDIns Page - List DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmiDInsListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiDInsListDAOTarget"
 * @spring.txbn id="workPmiDInsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiDInsListDAOOraImpl  extends BaseJdbcDaoSupportOra implements WorkPmiDInsListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: workPmiDInsListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return List
     */
    public List findList(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();

        query.append("SELECT                                                                                ");
        query.append("        ''                                                            seqNo           ");
        query.append("      , ''                                                            isDelCheck      ");
        query.append("      , x.pmInsDlist_id                                               pmInsDListId    ");
        query.append("      , x.description                                                 description     ");
        query.append("      , x.wkor_date                                                   wkorDate        ");
        query.append("      , x.equip_id                                                    equipId         ");
        query.append("      ,(SELECT a.item_no                                                              ");
        query.append("        FROM TAEQUIPMENT a                                                            ");
        query.append("        WHERE a.equip_id = x.equip_id)                                equipNo         ");
        query.append(" 		,(SELECT cc.description                                                         ");
        query.append("        FROM 	 TACDSYSD cc                                                            ");
        query.append("        WHERE  cc.list_type = 'AIRPORT_CODE'                                          ");
        query.append("        AND 	 cc.cdsysd_no = (SELECT bb.airport_code                                 ");
        query.append("                          	 FROM TAEQUIPMENT aa, TAEQLOC bb                        ");
        query.append("                          	 WHERE aa.comp_no = bb.comp_no                          ");
        query.append("                            	 AND aa.eqloc_id = bb.eqloc_id                          ");
        query.append("                            	 AND aa.equip_id = x.equip_id))          AS airportDesc ");
        query.append("       ,(SELECT bb.full_desc                                                          ");
        query.append("            FROM TAEQUIPMENT aa, TAEQLOC bb                                           ");
        query.append("          WHERE aa.comp_no = bb.comp_no                                               ");
        query.append("            AND aa.eqloc_id = bb.eqloc_id                                             ");
        query.append("            AND aa.equip_id = x.equip_id)                             AS eqlocDesc	");
        query.append("      , x.measure_time                                                measureTime     ");
        query.append("      , x.eqruntime                                                   operatingTime   ");
        query.append("      , (SELECT a.description                                                         ");
        query.append("         FROM TAEQUIPMENT a                                                           ");
        query.append("         WHERE a.comp_no = x.comp_no and a.equip_id = x.equip_id)     equipDesc       ");
        query.append("      , x.dept_id                                                     deptId          ");
        query.append("      , (SELECT a.description                                                         ");
        query.append("           FROM TADEPT a                                                              ");
        query.append("          WHERE a.comp_no = x.comp_no                                                 ");
        query.append("            AND a.dept_id = x.dept_id)                                deptDesc        ");
        query.append("       ,  x.wkctr_id                                                  wkctrId         ");
        query.append("       , (SELECT a.description                                                        ");
        query.append("          FROM TAWKCTR a                                                              ");
        query.append("          WHERE a.comp_no = x.comp_no                                                 ");
        query.append("            AND a.wkctr_id = x.wkctr_id)                              wkCtrDesc       ");
        query.append("       , x.shift_type                                                 shiftType       ");
        query.append("       , (SELECT SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"') FROM DUAL)    	shiftTypeDesc       ");
        query.append("       , x.wo_type                                                     					woType         		");
        query.append("       , (SELECT SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"') FROM DUAL)         	    woTypeDesc      	");
        query.append("       , x.pm_type                                                    				 	pmTypeId       		");
        query.append("       , (SELECT SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"') FROM DUAL)     pmTypeDesc      	");
        query.append("		 , (SELECT SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"') FROM DUAL)   		workKind			");
        query.append("       , x.work_time                                                   workTime       ");
        query.append("       , TO_CHAR(TO_DATE(x.start_time,'hh24mi'),'hh24:mi')             startTime      ");
        query.append("       , TO_CHAR(TO_DATE(x.end_time,'hh24mi'),'hh24:mi')               endTime        ");
        query.append("       , (SELECT a.emp_name                                                           ");
        query.append("          FROM TAEMP a                                                                ");
        query.append("          WHERE a.comp_no = x.comp_no                                                 ");
        query.append("             AND a.emp_id = x.emp_id)                                    empDesc      ");
        query.append("       , (SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param ");
        query.append("       , (SELECT a.eqctg_type                                                         ");
        query.append("          FROM TAEQUIPMENT a                                                          ");
        query.append("          WHERE a.equip_id = x.equip_id)                                 eqctgTypeId  ");
        query.append("       , (SELECT SFACODE_TO_DESC(a.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  ");
        query.append("          FROM TAEQUIPMENT a                                                          ");
        query.append("          WHERE a.comp_no = x.comp_no AND a.equip_id = x.equip_id)       eqctgType    ");
        query.append("       , y.description                                                   pmDesc       ");
        query.append("       , y.pm_no                      		                           pmNo         ");
        query.append("       , x.pmsched_status                                                schedStatusId");
        query.append("       , (SELECT SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"') FROM DUAL)    pmschedStatus     ");
        query.append("       , x.pm_id                                                         pmId         ");
        query.append("       , (SELECT SFACODE_TO_DESC(x.work_number, 'WORKNUM_LIST','SYS','','"+user.getLangId()+"') FROM DUAL) workNumberDesc 		");
        query.append("       , x.work_number                 										  workNumberId   ");
        query.append("       , x.remark                                                        						remark		   ");
		query.append("       , (SELECT SFACODE_TO_DESC(x.pm_point_rslt_status, 'PM_POINT_RSLT_STATUS','SYS','','"+user.getLangId()+"') FROM DUAL)		AS rsltStatus		 			 ");
        query.append("       , NVL(x.is_datachanged, 'N')		                            AS isDataChanged                 ");
        query.append("       , x.appr_date                                                     apprDate                      ");
        query.append("       , x.appr_by                                                       apprBy                        ");
        query.append("       , x.review_date                                                   reviewDate                    ");
        query.append("       , x.review_by                                                     reviewBy                      ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.appr_by) apprByName   ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.review_by) reviewByName    ");
        query.append("FROM TAPMINSDLIST x INNER JOIN TAPMLST y                                                               ");
        query.append("		ON  x.comp_no = y.comp_no														                 ");
        query.append("  	AND x.pm_id = y.pm_id															                 ");
        query.append("WHERE  1=1                                                                                             ");
        query.append(this.getWhere(workPmiDInsCommonDTO, user));
        query.getOrderByQuery("x.wkor_date", workPmiDInsCommonDTO.getOrderBy(), workPmiDInsCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmiDInsCommonDTO.getIsLoadMaxCount(), workPmiDInsCommonDTO.getFirstRow()));
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String lang = user.getLangId();
        
        String startDate = workPmiDInsCommonDTO.getFilterStartDate();
        String endDate = workPmiDInsCommonDTO.getFilterEndDate();
        String compNo  = user.getCompNo();
        
        if(!"".equals(workPmiDInsCommonDTO.getPmInsDListId())){
            query.getAndQuery("x.pminsdlist_id", workPmiDInsCommonDTO.getPmInsDListId());
            return query.toString();
        }

        //결과#  
        query.getAndQuery("y.pm_no", workPmiDInsCommonDTO.getPmInsDListNo());
        
        //작업명
        query.getLikeQuery("x.description", workPmiDInsCommonDTO.getFilterWkOrDesc());
        
        //작업일자
        query.getAndDateQuery("x.wkor_date", startDate, endDate);
        
        // 설비 (ID/DESC)
        if(!"".equals(workPmiDInsCommonDTO.getFilterEquipDesc()) && !"".equals(workPmiDInsCommonDTO.getFilterEquipId()))
        {
            query.getAndQuery("x.equip_id", workPmiDInsCommonDTO.getFilterEquipId());
        }
        else if(!"".equals(workPmiDInsCommonDTO.getFilterEquipDesc()))
        {
            query.append("AND EXISTS (SELECT 1                          ");
            query.append("              FROM TAEQUIPMENT a              ");
            query.append("             WHERE 1=1                        ");
            query.append("               AND a.comp_no = x.comp_no      ");
            query.append("               AND a.equip_id = x.equip_id    ");
            query.getLikeQuery("a.description", workPmiDInsCommonDTO.getFilterEquipDesc());
            query.append("                   )                          ");
        }
        
        //부서
        query.getDeptLevelQuery("x.dept_id", workPmiDInsCommonDTO.getFilterDeptId(), workPmiDInsCommonDTO.getFilterDeptDesc(), compNo);
        
        //담당자
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.emp_id AND a.comp_no='"+compNo+"')", 
                workPmiDInsCommonDTO.getFilterEmpId(), workPmiDInsCommonDTO.getFilterEmpDesc());
        
        //법정설비
        if(!"".equals(workPmiDInsCommonDTO.getFilterIsLawEq())){
            query.getLikeQuery("(SELECT b.is_law_eq FROM TAEQUIPMENT b WHERE b.comp_no = x.comp_no AND b.equip_id = x.equip_id)", workPmiDInsCommonDTO.getFilterIsLawEq());
        }
        
        //관리자(정)
        if(!"".equals(workPmiDInsCommonDTO.getFilterMainMngId())||!"".equals(workPmiDInsCommonDTO.getFilterMainMngName())){
            query.append("AND EXISTS IN (SELECT 1                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.append("                  AND x.pm_id = a.pm_id             ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmiDInsCommonDTO.getFilterMainMngId(), workPmiDInsCommonDTO.getFilterMainMngName());
            query.append("                  )                                 ");
        }
        //관리자(부)
        if(!"".equals(workPmiDInsCommonDTO.getFilterSubMngId())||!"".equals(workPmiDInsCommonDTO.getFilterSubMngName())){
            query.append("AND EXISTS IN (SELECT pm_id                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.append("                  AND x.pm_id = a.pm_id             ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmiDInsCommonDTO.getFilterSubMngId(), workPmiDInsCommonDTO.getFilterSubMngName());
            query.append("                  )                                       ");
        }
        
        //작업분류
        query.getSysCdQuery("y.work_kind", workPmiDInsCommonDTO.getWorkKind(),workPmiDInsCommonDTO.getWorkKindDesc(), "WORK_KIND", compNo,lang);
        //작업종류
        query.getSysCdQuery("x.wo_type", workPmiDInsCommonDTO.getFilterWoTypeId(),workPmiDInsCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        //작업상태
        query.getSysCdQuery("x.pmsched_status", workPmiDInsCommonDTO.getFilterSchedStatusId(), workPmiDInsCommonDTO.getFilterSchedStatusDesc(), "PMSCHED_STATUS", compNo,lang);
        
        
        //예방작업번호
        query.getAndQuery("y.pm_no", workPmiDInsCommonDTO.getFilterPmNo());

        //작업그룹
        if(!"".equals(workPmiDInsCommonDTO.getFilterWkCtrDesc()) && !"".equals(workPmiDInsCommonDTO.getFilterWkCtrId()))
        {
            query.getAndQuery("x.wkctr_id", workPmiDInsCommonDTO.getFilterWkCtrId());
        }
        else if(!"".equals(workPmiDInsCommonDTO.getFilterWkCtrDesc()))
        {
            query.append("AND x.wkctr_id IN (SELECT a.wkctr_id              ");
            query.append("                      FROM TAWKCTR a              ");
            query.append("                      WHERE a.comp_no = x.comp_no ");
            query.getLikeQuery("a.description", workPmiDInsCommonDTO.getFilterWkCtrDesc());
            query.append("                   )                              ");
        }

        //shift
        query.getSysCdQuery("x.shift_type", workPmiDInsCommonDTO.getFilterShiftId(), workPmiDInsCommonDTO.getFilterShiftDesc(), "SHIFT_TYPE", compNo,user.getLangId());
        //제외하고....
        if(!"".equals(workPmiDInsCommonDTO.getNotPmTypeId())){
            query.append("AND x.pm_type  NOT IN ('"+workPmiDInsCommonDTO.getNotPmTypeId()+"') ");
        }
        
        //위치
        if(!"".equals(workPmiDInsCommonDTO.getFilterEqLocId()) && workPmiDInsCommonDTO.getFilterEqLocId() != null)
        {
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH eqloc_id = '" + workPmiDInsCommonDTO.getFilterEqLocId() + "'  ");
            query.append("            CONNECT BY PRIOR eqloc_id = p_eqloc_id   ");
            query.append("           )                                         ");
        }
        if(("".equals(workPmiDInsCommonDTO.getFilterEqLocId()) || workPmiDInsCommonDTO.getFilterEqLocId() == null ) && !"".equals(workPmiDInsCommonDTO.getFilterEqLocDesc()) && workPmiDInsCommonDTO.getFilterEqLocDesc() != null)
        {
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(full_desc) LIKE UPPER('%' || '" + workPmiDInsCommonDTO.getFilterEqLocDesc() + "' || '%')  ");
            query.append("            CONNECT BY PRIOR eqloc_id = p_eqloc_id   ");
            query.append("           )                                         ");
        }
        
        //설비종류
        if(!"".equals(workPmiDInsCommonDTO.getFilterEqCtgId())||!"".equals(workPmiDInsCommonDTO.getFilterEqCtgDesc()))
        {
            if(!"".equals(workPmiDInsCommonDTO.getFilterEqCtgId()))
            {
                query.append(" AND EXISTS (SELECT 1                             ");
                query.append("                    FROM TAEQUIPMENT a            ");
                query.append("                     WHERE a.comp_no=x.comp_no    ");
                query.append("                      AND a.equip_id = x.equip_id ");
                query.append("                     AND a.eqctg_id="+workPmiDInsCommonDTO.getFilterEqCtgId()+")  ");
            }
            else if(!"".equals(workPmiDInsCommonDTO.getFilterEqCtgDesc()))
            {
                query.append(" AND EXISTS (SELECT 1                                                     ");
                query.append("                    FROM TAEQUIPMENT a                                    ");
                query.append("                     WHERE a.comp_no=x.comp_no                            ");
                query.append("                      AND a.equip_id = x.equip_id                         ");
                query.append("                     AND a.eqloc_id=(SELECT b.eqctg_id FROM TAEQCTG b     ");
                query.append("                                   WHERE b.comp_no =x.comp_no             ");
                query.getLikeQuery("b.description", workPmiDInsCommonDTO.getFilterEqCtgDesc());
                query.append("                                    )                                     ");
                query.append("            )                                                             ");
            }
        }
        
        //설비유형
        if(!"".equals(workPmiDInsCommonDTO.getFilterEqCtgTypeId())||!"".equals(workPmiDInsCommonDTO.getFilterEqCtgTypeDesc())){
            query.append(" AND EXISTS IN (SELECT 1                          ");
            query.append("                    FROM TAEQUIPMENT a            ");
            query.append("                    WHERE 1=1                     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.append("                      AND a.equip_id = x.equip_id ");
            query.getSysCdQuery("a.eqctg_type", workPmiDInsCommonDTO.getFilterEqCtgTypeId(), workPmiDInsCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", compNo,user.getLangId());
            query.append("                  )                               ");
        }
        
        //점검결과상태
        if(!"".equals(workPmiDInsCommonDTO.getFilterRsltStatusId()))
        {
        	if("GD".equals(workPmiDInsCommonDTO.getFilterRsltStatusId()))
            {
        		query.append("  AND x.pmsched_status = 'C'									");
            	query.append("  AND 0 = (SELECT count(1)                                    ");
            	query.append("           FROM   TAPMINSDPOINT A                             ");
            	query.append("           WHERE  A.pminsdlist_id = x.pminsdlist_id           ");
            	query.append("           AND    NVL(pm_point_rslt_status, 'BD') <> 'GD')   	");
            }
            else if("BD".equals(workPmiDInsCommonDTO.getFilterRsltStatusId()))
            {
            	query.append("  AND x.pmsched_status = 'C'									");
            	query.append("  AND 0 <> (SELECT count(1)                                   ");
            	query.append("            FROM   TAPMINSDPOINT A                            ");
            	query.append("            WHERE  A.pminsdlist_id = x.pminsdlist_id          ");
            	query.append("            AND    NVL(pm_point_rslt_status, 'BD') <> 'GD')   ");
            }
        }
        
        //작업형태
        query.getSysCdQuery("x.pm_type", workPmiDInsCommonDTO.getFilterPmTypeId(), workPmiDInsCommonDTO.getFilterPmTypeDesc(), "PMI_TYPE", compNo,user.getLangId());
        //회차
        query.getSysCdQuery("x.work_number", workPmiDInsCommonDTO.getFilterWorkNumberId(), workPmiDInsCommonDTO.getFilterWorkNumberDesc(), "WORKNUM_LIST", compNo,user.getLangId());
        //데이터수정여부
        query.getAndQuery("NVL(x.is_datachanged, 'N')", workPmiDInsCommonDTO.getFilterIsDataChanged());
        
        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: workPmiDInsListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAPMINSDLIST   ");
        query.append("WHERE pmInsDlist_id = ?    ");
        query.append("  AND comp_no = ?         ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String findTotalCount(
            WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM TAPMINSDLIST x INNER JOIN TAPMLST y                  ");
        query.append("      ON  x.comp_no = y.comp_no                           ");
        query.append("      AND x.pm_id = y.pm_id                               ");
        query.append("WHERE  1=1                                                ");
        
        query.append(this.getWhere(workPmiDInsCommonDTO, user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    public List pmCklistExcelExport(String selectId, String compNo)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("	SELECT	x.pmInsDlist_id													pmInsDListId	");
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
        query.append("			,y.pmInsDpoint_id												pmInsDPointId ");
        query.append("			,(SELECT check_point FROM TAPMPOINT WHERE pm_point_id = y.pm_point_id)	pmPointDesc	");
        query.append("			,SFACODE_TO_DESC(z.check_type,'CHECK_TYPE','SYS','','ko') 	checkTypeDesc	");
        query.append("			,y.pm_point_rslt_status										rsltStatusDesc	");
        query.append("			,y.result_value													resultVal	");
        query.append("			,z.check_min													checkMin	");
        query.append("			,z.check_basis_val											checkBasisVal	");
        query.append("			,z.check_max													checkMax	");
        query.append("			,z.uom															uom			");
        query.append("	FROM	TAPMINSDLIST x																");
        query.append("	JOIN	TAPMINSDPOINT y																");
        query.append("	ON		x.pm_id = y.pm_id															");
        query.append("	AND		x.pmInsDlist_id = y.pmInsDlist_id											");
        query.append("	INNER JOIN TAPMPOINT z																");
        query.append("	ON		y.pm_point_id = z.pm_point_id												");
        query.append("	WHERE	1=1																			");
        query.append("	AND		x.comp_no = '"+compNo+"'													");
        query.append("	AND		x.pmInsDlist_id in ('"+selectId+"')											");
        query.append("	ORDER BY x.pmInsDlist_id, x.wkor_date, y.pm_point_id								");

        List resultList = getJdbcTemplate().queryForList(query.toString());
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
    public List pmCkresultExcelExport(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) {
        QueryBuffer query = new QueryBuffer();
        String compNo = workPmiDInsCommonDTO.getCompNo();

        query.append("	SELECT	x.pminsdlist_id													pminsDlistId	");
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
        query.append("			,p.pminsdpoint_id												pmInsDPointId ");
        query.append("			,(SELECT check_point FROM TAPMPOINT WHERE pm_point_id =p.pm_point_id)	pmPointDesc	");
        query.append("			,SFACODE_TO_DESC(z.check_type,'CHECK_TYPE','SYS','','ko') 	checkTypeDesc	");
        query.append("			,SFACODE_TO_DESC(p.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','ko') rsltStatusDesc	");
        query.append("			,p.result_value													resultVal	");
        query.append("			,z.check_min													checkMin	");
        query.append("			,z.check_basis_val											checkBasisVal	");
        query.append("			,z.check_max													checkMax	");
        query.append("			,z.uom															uom			");
        query.append("	FROM	TAPMINSDLIST x																");
        query.append("	INNER JOIN TAPMLST y																");
        query.append("	ON		x.comp_no = y.comp_no														");
        query.append("	AND		x.pm_id = y.pm_id															");
        query.append("	JOIN 	TAPMINSDPOINT p																");
        query.append("	ON		x.comp_no = p.comp_no														");
        query.append("	AND		x.pminsdlist_id = p.pminsdlist_id												");
        query.append("	INNER JOIN TAPMPOINT z																");
        query.append("	ON		p.pm_point_id = z.pm_point_id												");
        query.append("	WHERE	1=1																			");
        query.append("	AND		x.comp_no = '"+compNo+"'													");
        query.append("	AND		x.pmsched_status = 'C'														");
        query.append(	this.getWhere(workPmiDInsCommonDTO,user));
        query.append("	ORDER BY x.pminsdlist_id, x.start_date, p.pm_point_id								");

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return resultList;
    }
}
