package dream.work.pm.past.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.pm.past.dao.WorkPmiPastDInsDetailDAO;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsDetailDTO;

/**
 * WorkPmiPastDIns Page - Detail DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsDetailDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiPastDInsDetailDAOTarget"
 * @spring.txbn id="workPmiPastDInsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiPastDInsDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiPastDInsDetailDAO
{
    public WorkPmiPastDInsDetailDTO findDetail(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                ");
        query.append("        ''                                                            seqNo           ");
        query.append("      , ''                                                            isDelCheck      ");
        query.append("      , x.pmInsDlist_id                                               pmInsDListId    ");
        query.append("      , x.description                                                 description     ");
        query.append("      , x.wkor_date                                                   wkorDate        ");
        query.append("      , x.eqruntime                                                   operatingTime   ");
        query.append("      , x.equip_id                                                    equipId         ");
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
        query.append("       , x.shift_type                                                 shiftTypeId     ");
        query.append("       , SFACODE_TO_DESC(x.shift_type,'SHIFT_TYPE','SYS','','"+user.getLangId()+"')    shiftTypeDesc       ");
        query.append("       , x.wo_type                                                     woTypeId       ");
        query.append("       , SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"')          woTypeDesc      ");
        query.append("       , x.pm_type                                                     pmTypeId       ");
        query.append("       , SFACODE_TO_DESC(x.pm_type,'PMI_TYPE','SYS','','"+user.getLangId()+"')          pmTypeDesc      ");
        query.append("       , x.work_time                                                   workTime       ");
        query.append("       , TO_CHAR(TO_DATE(x.start_time,'hh24mi'),'hh24:mi')             startTime      ");
        query.append("       , TO_CHAR(TO_DATE(x.end_time,'hh24mi'),'hh24:mi')               endTime        ");
        query.append("       , emp_id                                                        empId          ");
        query.append("       , (SELECT emp_name                                                             ");
        query.append("          FROM TAEMP                                                                  ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("             AND emp_id = x.emp_id)                                    empDesc        ");
        query.append("       , (SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param ");
        query.append("       , (SELECT eqctg_type                                                           ");
        query.append("          FROM TAEQUIPMENT                                                            ");
        query.append("          WHERE equip_id = x.equip_id)                                 eqctgTypeId    ");
        query.append("       , (SELECT SFACODE_TO_DESC(eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqctgTypeDesc  ");
        query.append("          FROM TAEQUIPMENT                                                            ");
        query.append("          WHERE equip_id = x.equip_id)                                 eqctgType      ");
        query.append("       , (SELECT description                                                          ");
        query.append("          FROM TAPMLST                                                                ");
        query.append("          WHERE pm_id = x.pm_id)                                       pmDesc         ");
        query.append("       , start_date                                                    startDate      ");
        query.append("       , end_date                                                      endDate        ");
        query.append("       , measure_time                                                  measureTime    ");
        query.append("       , close_id                                                      closeById      ");
        query.append("       , (SELECT emp_name                                                             ");
        query.append("          FROM TAEMP                                                                  ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("             AND emp_id = x.close_id)                                  closeBy        ");
        query.append("       , remark                                                        remark         ");
        query.append("       , x.pmsched_status                                              schedStatusId  ");
        query.append("       , SFACODE_TO_DESC(x.pmsched_status,'PMINSDLIST_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    schedStatusDesc     ");
        query.append("       , pm_id                                                         pmId           ");
        query.append("       , (SELECT pm_no                                                                ");
        query.append("          FROM TAPMLST                                                                ");
        query.append("          WHERE pm_id = x.pm_id)                                       pmInsDListNo   ");
        query.append("       , x.work_number                                                   workNumber   ");
        query.append("       ,(SELECT a.work_kind                                                           ");    
        query.append("         FROM TAPMLST a                                                               ");
        query.append("         WHERE a.comp_no=x.comp_no AND a.pm_id=x.pm_id)                workKind       ");
        query.append("       , SFACODE_TO_DESC((SELECT a.work_kind FROM TAPMLST a WHERE a.comp_no=x.comp_no AND a.pm_id= x.pm_id),'WORK_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    workKindDesc     ");
        query.append("FROM VWPMINSDLIST x                                                                   ");
        query.append("WHERE  1=1                                                                            ");

        query.append("AND    x.comp_no    = ?                                                               ");
        query.append("AND    x.pmInsDlist_id    = ?                                                         ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
              , workPmiPastDInsCommonDTO.getPmInsDListId()
        };
    
        WorkPmiPastDInsDetailDTO workPmiPastDInsDetailDTO = 
                (WorkPmiPastDInsDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiPastDInsDetailDTO()));
        
        return workPmiPastDInsDetailDTO;
        
    }
}
