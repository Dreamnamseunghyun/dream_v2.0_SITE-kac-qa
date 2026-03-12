package dream.work.pm.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.WorkPmListHInsResultMstrListDAO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;

/**
 * WorkPmListHInsResultMstr Page - List DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmListHInsResultMstrListDAOTarget"
 * @spring.txbn id="workPmListHInsResultMstrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmListHInsResultMstrListDAOOraImpl  extends BaseJdbcDaoSupportOra implements WorkPmListHInsResultMstrListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: workPmListHInsResultMstrListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmListHInsResultMstrCommonDTO
     * @return List
     */
    public List findList(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();

        query.append("SELECT                                                                                ");
        query.append("        ''                                                            seqNo           ");
        query.append("      , ''                                                            isDelCheck      ");
        query.append("      , x.pmInsHlist_id                                               pmInsHListId    ");
        //query.append("      , x.pmInsHlist_no                                               pmInsHListNo    ");
        query.append("      , x.description                                                 description     ");
        query.append("      , x.wkor_date                                                   wkorDate        ");
        query.append("      , x.equip_id                                                    equipId         ");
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
        query.append("       , SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"')    shiftDesc       ");
        query.append("       , x.wo_type                                                     woType         ");
        query.append("       , SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"')          woTypeDesc      ");
        query.append("       , x.pm_type                                                     pmType         ");
        query.append("       , SFACODE_TO_DESC(x.pm_type,'PMI_TYPE','SYS','','"+user.getLangId()+"')          pmTypeDesc      ");
        query.append("       , x.work_time                                                   workTime       ");
        query.append("       , TO_CHAR(TO_DATE(x.start_time,'hh24mi'),'hh24:mi')             startTime      ");
        query.append("       , TO_CHAR(TO_DATE(x.end_time,'hh24mi'),'hh24:mi')               endTime        ");
        query.append("       , (SELECT emp_name                                                             ");
        query.append("          FROM TAEMP                                                                  ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("             AND emp_id = x.emp_id)                                    empDesc        ");
        query.append("       , (SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param ");
        query.append("       , USAGE                                                         usage    "); // 이거 이렇게 써도 되나 (사용량 = 측정값?)
        query.append("       , (SELECT eqctg_type                                                           ");
        query.append("          FROM TAEQUIPMENT                                                            ");
        query.append("          WHERE equip_id = x.equip_id)                                 eqctgTypeId    ");
        query.append("       , (SELECT SFACODE_TO_DESC(eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  ");
        query.append("          FROM TAEQUIPMENT                                                            ");
        query.append("          WHERE equip_id = x.equip_id)                                 eqctgType      ");
        query.append("       , (SELECT description                                                          ");
        query.append("          FROM TAPMLST                                                                ");
        query.append("          WHERE pm_id = x.pm_id)                                       pmDesc         ");
        query.append("       , (SELECT pm_no                                                                ");
        query.append("          FROM TAPMLST                                                                ");
        query.append("          WHERE pm_id = x.pm_id)                                       pmNo           ");
        query.append("       , pm_id                                                         pmId           ");

        query.append("FROM TAPMINSHLIST x                                                                      ");
        query.append("WHERE  1=1                                                                            ");
        
        query.append(this.getWhere(workPmListHInsResultMstrCommonDTO, user));
        query.getOrderByQuery("x.pmInsHlist_id", workPmListHInsResultMstrCommonDTO.getOrderBy(), workPmListHInsResultMstrCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmListHInsResultMstrCommonDTO.getIsLoadMaxCount(), workPmListHInsResultMstrCommonDTO.getFirstRow()));
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String lang = user.getLangId();
        
        String startDate = workPmListHInsResultMstrCommonDTO.getFilterStartDate();
        String endDate = workPmListHInsResultMstrCommonDTO.getFilterEndDate();
        String compNo  = user.getCompNo();
        
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getPmInsHListId())){
            query.getAndQuery("x.pminshlist_id", workPmListHInsResultMstrCommonDTO.getPmInsHListId());
            return query.toString();
        }
        
        //결과#   //보류. No 컬럼이 필요해보임.
        //query.getAndQuery("x.pmInsHlist_id", workPmListHInsResultMstrCommonDTO.getUgmListNo());
        
        //작업명
        query.getLikeQuery("(SELECT description FROM TAPMLST WHERE pm_id = x.pm_id)", workPmListHInsResultMstrCommonDTO.getFilterWkOrDesc());
        
        //작업일자
        query.getAndDateQuery("x.wkor_date", startDate, endDate);
        
        // 설비 (ID/DESC)
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterEquipDesc()) && !"".equals(workPmListHInsResultMstrCommonDTO.getFilterEquipId()))
        {
            query.getAndQuery("x.equip_id", workPmListHInsResultMstrCommonDTO.getFilterEquipId());
        }
        else if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterEquipDesc()))
        {
            query.append("AND x.equip_id IN (SELECT a.equip_id       ");
            query.append("                      FROM TAEQUIPMENT a   ");
            query.append("                      WHERE 1=1            ");
            query.getLikeQuery("a.description", workPmListHInsResultMstrCommonDTO.getFilterEquipDesc());
            query.append("                   )                       ");
        }
        
        //부서
        query.getDeptLevelQuery("x.dept_id", workPmListHInsResultMstrCommonDTO.getFilterDeptId(), workPmListHInsResultMstrCommonDTO.getFilterDeptDesc(), compNo);
        
        //담당자
        query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.emp_id AND a.comp_no='"+compNo+"')", 
                workPmListHInsResultMstrCommonDTO.getFilterEmpId(), workPmListHInsResultMstrCommonDTO.getFilterEmpDesc());
        
        //법정설비
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterIsLawEq())){
            //query.getAndQuery("(SELECT is_law_eq FROM TAEQUIPMENT b WHERE  b.equip_id = x.equip_id)", workPmListHInsResultMstrCommonDTO.getFilterIsLawEqId());
            query.getLikeQuery("(SELECT is_law_eq FROM TAEQUIPMENT b WHERE  b.equip_id = x.equip_id)", workPmListHInsResultMstrCommonDTO.getFilterIsLawEq());
        }
        
        //관리자(정)
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterMainMngId())||!"".equals(workPmListHInsResultMstrCommonDTO.getFilterMainMngName())){
            query.append("AND x.pm_id IN (SELECT pm_id                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.main_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.main_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmListHInsResultMstrCommonDTO.getFilterMainMngId(), workPmListHInsResultMstrCommonDTO.getFilterMainMngName());
            query.append("                  )                                 ");
        }
        //관리자(부)
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterSubMngId())||!"".equals(workPmListHInsResultMstrCommonDTO.getFilterSubMngName())){
            query.append("AND x.pm_id IN (SELECT pm_id                        ");
            query.append("                  FROM TAWOEQUIP a, TAEQUIPMENT b   ");
            query.append("                  WHERE a.comp_no = b.comp_no       ");
            query.append("                  AND   a.equip_id = b.equip_id     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getCodeLikeQuery("b.sub_mng_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = b.sub_mng_id AND a.comp_no='"+compNo+"')", 
                    workPmListHInsResultMstrCommonDTO.getFilterSubMngId(), workPmListHInsResultMstrCommonDTO.getFilterSubMngName());
            query.append("                  )                                       ");
        }
        
        //작업형태
        query.getSysCdQuery("x.pm_type", workPmListHInsResultMstrCommonDTO.getFilterPmTypeId(), workPmListHInsResultMstrCommonDTO.getFilterPmTypeDesc(), "x.wo_type||'_TYPE'", compNo,user.getLangId());
        
        //WO상태
        //query.getSysCdQuery("x.wo_status", workPmListHInsResultMstrCommonDTO.getFilterWoStatus(), workPmListHInsResultMstrCommonDTO.getFilterWoStatusDesc(), "WO_STATUS", compNo,user.getLangId());
        //상태
        //query.getSysCdQuery("x.wo_status", workPmListHInsResultMstrCommonDTO.getFilterWoStatus(), workPmListHInsResultMstrCommonDTO.getFilterWoStatusDesc(), "WO_STATUS", compNo,user.getLangId());
        
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterWoStatus())||!"".equals(workPmListHInsResultMstrCommonDTO.getFilterWoStatusDesc())){
            query.append("AND x.pm_id IN (SELECT pm_id                      ");
            query.append("                  FROM TAWORKORDER a              ");
            query.append("                  WHERE 1=1                       ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getAndQuery("a.wo_status", workPmListHInsResultMstrCommonDTO.getFilterWoStatus());
            query.append("                  )                               ");
        }
        
        //예방작업번호
        //query.getAndQuery("x.wo_no", workPmListHInsResultMstrCommonDTO.getFilterWoNo());
        
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterPmNo())){
            query.append("AND x.pm_id IN (SELECT pm_id                      ");
            query.append("                  FROM TAPMLST a                  ");
            query.append("                  WHERE 1=1                       ");
            query.getStringEqualQuery("a.comp_no", compNo);
            query.getAndQuery("a.pm_no", workPmListHInsResultMstrCommonDTO.getFilterPmNo());
            query.append("                  )                               ");
        }

        //작업그룹
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterWkCtrDesc()) && !"".equals(workPmListHInsResultMstrCommonDTO.getFilterWkCtrId()))
        {
            query.getAndQuery("x.wkctr_id", workPmListHInsResultMstrCommonDTO.getFilterWkCtrId());
        }
        else if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterWkCtrDesc()))
        {
            query.append("AND x.wkctr_id IN (SELECT a.wkctr_id              ");
            query.append("                      FROM TAWKCTR a              ");
            query.append("                      WHERE comp_no = x.comp_no   ");
            query.getLikeQuery("a.description", workPmListHInsResultMstrCommonDTO.getFilterWkCtrDesc());
            query.append("                   )                              ");
        }

        //shift
        query.getSysCdQuery("x.shift_type", workPmListHInsResultMstrCommonDTO.getFilterShiftId(), workPmListHInsResultMstrCommonDTO.getFilterShiftDesc(), "SHIFT_TYPE", compNo,user.getLangId());
        //제외하고....
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getNotPmTypeId())){
            query.append("AND x.pm_type  NOT IN ('"+workPmListHInsResultMstrCommonDTO.getNotPmTypeId()+"') ");
        }
        
        
        
        //설비유형
        if(!"".equals(workPmListHInsResultMstrCommonDTO.getFilterEqCtgTypeId())||!"".equals(workPmListHInsResultMstrCommonDTO.getFilterEqCtgTypeDesc())){
            query.append(" AND x.equip_id IN (SELECT equip_id               ");
            query.append("                    FROM TAEQUIPMENT a            ");
            query.append("                    WHERE 1=1                     ");
            query.getStringEqualQuery("a.comp_no", compNo);
            
            query.getSysCdQuery("a.eqctg_type", workPmListHInsResultMstrCommonDTO.getFilterEqCtgTypeId(), workPmListHInsResultMstrCommonDTO.getFilterEqCtgTypeDesc(), "EQCTG_TYPE", compNo,user.getLangId());
            query.append("                  )                               ");
        }
        
        
        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: workPmListHInsResultMstrListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("DELETE FROM TAPMINSHLIST   ");
        query.append("WHERE pmInsHlist_id = ?    ");
        query.append("  AND comp_no = ?         ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String findTotalCount(
            WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM   TAPMINSHLIST x                                        ");
        query.append("WHERE  1=1                                                ");
        query.append(this.getWhere(workPmListHInsResultMstrCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }    
}
