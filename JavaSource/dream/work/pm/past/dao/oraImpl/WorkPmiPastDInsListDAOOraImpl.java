package dream.work.pm.past.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.past.dao.WorkPmiPastDInsListDAO;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;

/**
 * WorkPmiPastDIns Page - List DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiPastDInsListDAOTarget"
 * @spring.txbn id="workPmiPastDInsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiPastDInsListDAOOraImpl  extends BaseJdbcDaoSupportOra implements WorkPmiPastDInsListDAO
{
    public List findList(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception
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
        query.append(" ,(SELECT cc.description                                                            		");
        query.append("            FROM TACDSYSD cc                                                                 		");
        query.append("          WHERE cc.list_type = 'AIRPORT_CODE'                                             		");
        query.append("               AND cc.cdsysd_no = (SELECT bb.airport_code                                    		");
        query.append("                                    FROM TAEQUIPMENT aa, TAEQLOC bb                         		");
        query.append("                                 WHERE aa.comp_no = bb.comp_no                            		");
        query.append("                                     AND aa.eqloc_id = bb.eqloc_id                            		");
        query.append("                                     AND aa.equip_id = x.equip_id))          AS airportDesc    		");
        query.append("       ,(SELECT bb.full_desc                                                               		");
        query.append("            FROM TAEQUIPMENT aa, TAEQLOC bb                                                  		");
        query.append("          WHERE aa.comp_no = bb.comp_no                                                   		");
        query.append("            AND aa.eqloc_id = bb.eqloc_id                                                    		");
        query.append("            AND aa.equip_id = x.equip_id)                                AS eqlocDesc		");
        query.append("      , x.measure_time                                                measureTime     ");
        query.append("      , x.eqruntime                                                   operatingTime   ");
        query.append("      , (SELECT description                                                           ");
        query.append("         FROM TAEQUIPMENT                                                             ");
        query.append("         WHERE equip_id = x.equip_id)                                 equipDesc       ");
        query.append("      , x.dept_id                                                     deptId          ");
        query.append("      , (SELECT description                                                           ");
        query.append("           FROM TADEPT                                                                ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("            AND dept_id = x.dept_id)                                  deptDesc        ");
        query.append("       ,  x.wkctr_id                                                  wkctrId         ");
        query.append("       , (SELECT description                                                          ");
        query.append("          FROM TAWKCTR                                                                ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("          AND wkctr_id = x.wkctr_id)                                  wkCtrDesc       ");
        query.append("       , x.shift_type                                                 shiftType       ");
        query.append("       , SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"')    shiftTypeDesc       ");
        query.append("       , x.wo_type                                                     woType         ");
        query.append("       , SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"')          woTypeDesc      ");
        query.append("       , x.pm_type                                                     pmTypeId       ");
        query.append("       , SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"')          pmTypeDesc      ");
        query.append("		 , SFACODE_TO_DESC(y.work_kind,'WORK_KIND','SYS','','"+user.getLangId()+"') 		workKind			");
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
        query.append("          WHERE a.equip_id = x.equip_id)                                 eqctgType    ");
        query.append("       , y.description                                                   pmDesc       ");
        query.append("       , y.pm_no                      		                           pmNo         ");
        query.append("       , x.pmsched_status                                                schedStatusId");
        query.append("       , SFACODE_TO_DESC(x.pmsched_status,'PMINSDLIST_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    pmschedStatus     ");
        query.append("       , x.pm_id                                                         pmId         ");
        query.append("       , x.work_number                                                   workNumber   ");
        query.append("       , x.remark                                                        remark     	");
        query.append("FROM VWPMINSDLIST x INNER JOIN TAPMLST y                                              ");
        query.append("		ON  x.comp_no = y.comp_no														");
        query.append("  	AND x.pm_id = y.pm_id															");
        query.append("WHERE  1=1                                                                            ");
        
        query.append(this.getWhere(workPmiPastDInsCommonDTO, user));
        query.getOrderByQuery("x.pmInsDlist_id", workPmiPastDInsCommonDTO.getOrderBy(), workPmiPastDInsCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmiPastDInsCommonDTO.getIsLoadMaxCount(), workPmiPastDInsCommonDTO.getFirstRow()));
    }

    private String getWhere(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String lang = user.getLangId();
        
        String startDate = workPmiPastDInsCommonDTO.getFilterStartDate();
        String endDate = workPmiPastDInsCommonDTO.getFilterEndDate();
        String compNo  = user.getCompNo();
        
        if(!"".equals(workPmiPastDInsCommonDTO.getPmInsDListId())){
            query.getAndQuery("x.pminsdlist_id", workPmiPastDInsCommonDTO.getPmInsDListId());
            return query.toString();
        }

        //결과#  
        query.getAndQuery("(SELECT a.pm_no FROM TAPMLST a where a.pm_id = x.pm_id)", workPmiPastDInsCommonDTO.getPmInsDListNo());
        
        //작업명
        query.getLikeQuery("x.description", workPmiPastDInsCommonDTO.getFilterWkOrDesc());
        
        //작업일자
        query.getAndDateQuery("x.wkor_date", startDate, endDate);
        
        // 설비 (ID/DESC)
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterEquipDesc()) && !"".equals(workPmiPastDInsCommonDTO.getFilterEquipId()))
        {
            query.getAndQuery("x.equip_id", workPmiPastDInsCommonDTO.getFilterEquipId());
        }
        else if(!"".equals(workPmiPastDInsCommonDTO.getFilterEquipDesc()))
        {
            query.append("AND x.equip_id IN (SELECT a.equip_id       ");
            query.append("                      FROM TAEQUIPMENT a   ");
            query.append("                      WHERE 1=1            ");
            query.getLikeQuery("a.description", workPmiPastDInsCommonDTO.getFilterEquipDesc());
            query.append("                   )                       ");
        }
        
        //부서
        query.getDeptLevelQuery("x.dept_id", workPmiPastDInsCommonDTO.getFilterDeptId(), workPmiPastDInsCommonDTO.getFilterDeptDesc(), compNo);
        
        //담당자
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.emp_id AND a.comp_no='"+compNo+"')", 
                workPmiPastDInsCommonDTO.getFilterEmpId(), workPmiPastDInsCommonDTO.getFilterEmpDesc());
        
        //법정설비
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterIsLawEq())){
            query.getLikeQuery("(SELECT is_law_eq FROM TAEQUIPMENT b WHERE  b.equip_id = x.equip_id)", workPmiPastDInsCommonDTO.getFilterIsLawEq());
        }
        
        //관리자(정)
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterMainMngId())||!"".equals(workPmiPastDInsCommonDTO.getFilterMainMngName())){
            query.append("AND x.pm_id IN (SELECT pm_id                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmiPastDInsCommonDTO.getFilterMainMngId(), workPmiPastDInsCommonDTO.getFilterMainMngName());
            query.append("                  )                                 ");
        }
        //관리자(부)
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterSubMngId())||!"".equals(workPmiPastDInsCommonDTO.getFilterSubMngName())){
            query.append("AND x.pm_id IN (SELECT pm_id                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmiPastDInsCommonDTO.getFilterSubMngId(), workPmiPastDInsCommonDTO.getFilterSubMngName());
            query.append("                  )                                       ");
        }
        
        //작업형태
        query.getSysCdQuery("x.pm_type", workPmiPastDInsCommonDTO.getFilterPmTypeId(), workPmiPastDInsCommonDTO.getFilterPmTypeDesc(), "x.wo_type||'_TYPE'", compNo,user.getLangId());
        
        //작업분류
        query.getSysCdQuery("(SELECT a.work_kind FROM TAPMLST a WHERE x.pm_id=a.pm_id and x.comp_no=a.comp_no)", workPmiPastDInsCommonDTO.getWorkKind(),workPmiPastDInsCommonDTO.getWorkKindDesc(), "WORK_KIND", compNo,lang);
        //작업종류
        query.getSysCdQuery("x.wo_type", workPmiPastDInsCommonDTO.getFilterWoTypeId(),workPmiPastDInsCommonDTO.getFilterWoTypeDesc(), "WO_TYPE", user.getCompNo(), user.getLangId());
        
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterSchedStatusId())||!"".equals(workPmiPastDInsCommonDTO.getFilterSchedStatusDesc())){
            query.getAndQuery("x.pmsched_status", workPmiPastDInsCommonDTO.getFilterSchedStatusId());
        }
        
        //예방작업번호
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterPmNo())){
            query.append("AND x.pm_id IN (SELECT pm_id                      ");
            query.append("                  FROM TAPMLST a                  ");
            query.append("                  WHERE 1=1                       ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getAndQuery("a.pm_no", workPmiPastDInsCommonDTO.getFilterPmNo());
            query.append("                  )                               ");
        }

        //작업그룹
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterWkCtrDesc()) && !"".equals(workPmiPastDInsCommonDTO.getFilterWkCtrId()))
        {
            query.getAndQuery("x.wkctr_id", workPmiPastDInsCommonDTO.getFilterWkCtrId());
        }
        else if(!"".equals(workPmiPastDInsCommonDTO.getFilterWkCtrDesc()))
        {
            query.append("AND x.wkctr_id IN (SELECT a.wkctr_id              ");
            query.append("                      FROM TAWKCTR a              ");
            query.append("                      WHERE comp_no = x.comp_no   ");
            query.getLikeQuery("a.description", workPmiPastDInsCommonDTO.getFilterWkCtrDesc());
            query.append("                   )                              ");
        }

        //shift
        query.getSysCdQuery("x.shift_type", workPmiPastDInsCommonDTO.getFilterShiftId(), workPmiPastDInsCommonDTO.getFilterShiftDesc(), "SHIFT_TYPE", compNo,user.getLangId());
        //제외하고....
        if(!"".equals(workPmiPastDInsCommonDTO.getNotPmTypeId())){
            query.append("AND x.pm_type  NOT IN ('"+workPmiPastDInsCommonDTO.getNotPmTypeId()+"') ");
        }
        
        //위치
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterEqLocId()) && workPmiPastDInsCommonDTO.getFilterEqLocId() != null)
        {
//          query.append("AND EXISTS (SELECT 1                          ");
//          query.append("              FROM TAEQUIPMENT a              ");
//          query.append("             WHERE a.equip_id=x.equip_id      ");
//          query.getStringEqualQuery("a.comp_no", user.getCompNo());
//          query.getEqLocLevelQuery("a.eqloc_id", workPmiPastDInsCommonDTO.getFilterEqLocId(), workPmiPastDInsCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//          query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH eqloc_id = '" + workPmiPastDInsCommonDTO.getFilterEqLocId() + "'  ");
            query.append("            CONNECT BY PRIOR eqloc_id = p_eqloc_id   ");
            query.append("           )                                         ");
            
//          query.getEqLocLevelQuery("b.eqloc_id", workPmiPastDInsCommonDTO.getFilterEqLocId(), eqLocDesc, compNo);
//            query.append("                                    )                   ");
        }
        if(("".equals(workPmiPastDInsCommonDTO.getFilterEqLocId()) || workPmiPastDInsCommonDTO.getFilterEqLocId() == null ) && !"".equals(workPmiPastDInsCommonDTO.getFilterEqLocDesc()) && workPmiPastDInsCommonDTO.getFilterEqLocDesc() != null)
        {
//            query.append("AND EXISTS (SELECT 1                          ");
//            query.append("              FROM TAEQUIPMENT a              ");
//            query.append("             WHERE a.equip_id=x.equip_id      ");
//            query.getStringEqualQuery("a.comp_no", user.getCompNo());
//            query.getEqLocLevelQuery("a.eqloc_id", workPmiPastDInsCommonDTO.getFilterEqLocId(), workPmiPastDInsCommonDTO.getFilterEqLocDesc(), user.getCompNo());
//            query.append("                                  )                   ");
            
            query.append("AND y.eqloc_id IN (SELECT                                   ");
            query.append("                  aa.eqloc_id                                  ");
            query.append("            FROM   TAEQLOC aa                        ");
            query.append("            WHERE 1=1                                ");
            query.getAndQuery("aa.comp_no", user.getCompNo());
            query.append("            START WITH UPPER(full_desc) LIKE UPPER('%' || '" + workPmiPastDInsCommonDTO.getFilterEqLocDesc() + "' || '%')  ");
            query.append("            CONNECT BY PRIOR eqloc_id = p_eqloc_id   ");
            query.append("           )                                         ");
        }
        
        //설비위치
        /*
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterEqLocId())||!"".equals(workPmiPastDInsCommonDTO.getFilterEqLocDesc()))
        {
            if(!"".equals(workPmiPastDInsCommonDTO.getFilterEqLocId()))
            {
                query.append(" AND x.equip_id IN (SELECT equip_id           ");
                query.append("                    FROM TAEQUIPMENT         ");
                query.append("                     WHERE comp_no=x.comp_no     ");
                query.append("                     AND eqloc_id="+workPmiPastDInsCommonDTO.getFilterEqLocId()+")  ");
}
            else if(!"".equals(workPmiPastDInsCommonDTO.getFilterEqLocDesc()))
            {
                query.append(" AND x.equip_id IN (SELECT equip_id           ");
                query.append("                    FROM TAEQUIPMENT         ");
                query.append("                     WHERE comp_no=x.comp_no     ");
                query.append("                     AND eqloc_id=(SELECT eqloc_id FROM TAEQLOC      ");
                query.append("                                   WHERE comp_no =x.comp_no     ");
                query.append("                                   AND description LIKE '%"+workPmiPastDInsCommonDTO.getFilterEqLocDesc()+"%'))      ");
            }
        }
        */
        
        //설비종류
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterEqCtgId())||!"".equals(workPmiPastDInsCommonDTO.getFilterEqCtgDesc()))
        {
            if(!"".equals(workPmiPastDInsCommonDTO.getFilterEqCtgId()))
            {
                query.append(" AND x.equip_id IN (SELECT equip_id           ");
                query.append("                    FROM TAEQUIPMENT         ");
                query.append("                     WHERE comp_no=x.comp_no     ");
                query.append("                     AND eqctg_id="+workPmiPastDInsCommonDTO.getFilterEqCtgId()+")  ");
}
            else if(!"".equals(workPmiPastDInsCommonDTO.getFilterEqCtgDesc()))
            {
                query.append(" AND x.equip_id IN (SELECT equip_id           ");
                query.append("                    FROM TAEQUIPMENT         ");
                query.append("                     WHERE comp_no=x.comp_no     ");
                query.append("                     AND eqloc_id=(SELECT eqctg_id FROM TAEQCTG      ");
                query.append("                                   WHERE comp_no =x.comp_no     ");
                query.append("                                   AND description LIKE '%"+workPmiPastDInsCommonDTO.getFilterEqCtgDesc()+"%'))      ");
            }
        }
        
        
        
        //설비유형
        if(!"".equals(workPmiPastDInsCommonDTO.getFilterEqCtgTypeId())||!"".equals(workPmiPastDInsCommonDTO.getFilterEqCtgTypeDesc())){
            query.append(" AND x.equip_id IN (SELECT equip_id               ");
            query.append("                    FROM TAEQUIPMENT a            ");
            query.append("                    WHERE 1=1                     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            
            query.getSysCdQuery("a.eqctg_type", workPmiPastDInsCommonDTO.getFilterEqCtgTypeId(), workPmiPastDInsCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", compNo,user.getLangId());
            query.append("                  )                               ");
        }
        
        
        return query.toString();
    }

    public String findTotalCount(
            WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM VWPMINSDLIST x INNER JOIN TAPMLST y                                              ");
        query.append("      ON  x.comp_no = y.comp_no                                                       ");
        query.append("      AND x.pm_id = y.pm_id                                                           ");
        query.append("WHERE  1=1                                                                            ");
        
        query.append(this.getWhere(workPmiPastDInsCommonDTO, user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }    
}
