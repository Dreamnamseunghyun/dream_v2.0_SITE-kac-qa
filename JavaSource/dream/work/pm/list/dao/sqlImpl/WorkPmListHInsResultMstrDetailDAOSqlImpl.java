package dream.work.pm.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.WorkPmListHInsResultMstrDetailDAO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrDetailDTO;

/**
 * 작업결과 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: WorkPmListHInsResultMstrDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmListHInsResultMstrDetailDAOTarget"
 * @spring.txbn id="workPmListHInsResultMstrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmListHInsResultMstrDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmListHInsResultMstrDetailDAO
{

    public WorkPmListHInsResultMstrDetailDTO findDetail(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                                                                ");
        query.append("        ''                                                            seqNo           ");
        query.append("      , ''                                                            isDelCheck      ");
        query.append("      , x.pmInsHlist_id                                               pmInsHListId    ");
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
        query.append("       , x.wo_type                                                     woType         ");
        query.append("       , SFACODE_TO_DESC(x.wo_type,'WO_TYPE','SYS','','"+user.getLangId()+"')          woTypeDesc      ");
        query.append("       , x.pm_type                                                     pmTypeId       ");
        query.append("       , SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','"+user.getLangId()+"')          pmTypeDesc      ");
        query.append("       , x.work_time                                                   workTime       ");
        query.append("       , TO_CHAR(TO_DATE(x.start_time,'hh24mi'),'hh24:mi')             startTime      ");
        query.append("       , TO_CHAR(TO_DATE(x.end_time,'hh24mi'),'hh24:mi')               endTime        ");
        query.append("       , emp_id                                                        empId          ");
        query.append("       , (SELECT emp_name                                                             ");
        query.append("          FROM TAEMP                                                                  ");
        query.append("          WHERE comp_no = x.comp_no                                                   ");
        query.append("             AND emp_id = x.emp_id)                                    empDesc        ");
        query.append("       , (SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type) param ");
        query.append("       , USAGE                                                         usage    "); // 이거 이렇게 써도 되나 (사용량 = 측정값?)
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


        query.append("FROM TAPMINSHLIST x                                                                      ");
        query.append("WHERE  1=1                                                                            ");

        query.append("AND    x.comp_no    = ?                                                               ");
        query.append("AND    x.pmInsHlist_id    = ?                                                            ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
              , workPmListHInsResultMstrCommonDTO.getPmInsHListId()
        };
        
        WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO = 
                (WorkPmListHInsResultMstrDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmListHInsResultMstrDetailDTO()));
        
        return workPmListHInsResultMstrDetailDTO;
    }
   
    public int insertDetail(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAPMINSHLIST                  ");
        query.append("    (                                     ");
        query.append("        comp_no       , pminshlist_id     ");
        query.append("      , pm_id         , equip_id          ");
        query.append("      , wo_type       , description       ");
        query.append("      , pm_type       , wkor_date         "); // 작업종류
        query.append("      , shift_type                        "); // 작업 교대조
        query.append("      , eqruntime     , start_date        "); // 운전시간
        query.append("      , start_time    , end_date          ");
        query.append("      , end_time      , work_time         "); // 작업시간(분)
        query.append("      , dept_id       , wkctr_id          ");
        query.append("      , emp_id        , close_id          ");
        query.append("      , close_date    , usage             ");
        query.append("      , remark        , measure_time      ");
        query.append("    ) VALUES (                            ");
        query.append("          ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("        , ?           , ?                 ");
        query.append("    )                                     ");

        Object[] objects = new Object[] {
                user.getCompNo()
              , workPmListHInsResultMstrDetailDTO.getPmInsHListId()
              , workPmListHInsResultMstrDetailDTO.getPmId()
              , workPmListHInsResultMstrDetailDTO.getEquipId()
              , "PMI"  // workPmListHInsResultMstrDetailDTO.getWoTypeId()   
              , workPmListHInsResultMstrDetailDTO.getDescription()
              , "HINS"  // workPmListHInsResultMstrDetailDTO.getPmTypeId()
              , workPmListHInsResultMstrCommonDTO.getPopupWorkDate().replaceAll("-", "")
              , workPmListHInsResultMstrDetailDTO.getShiftTypeId()
              , workPmListHInsResultMstrDetailDTO.getOperatingTime() // 운전시간
              , workPmListHInsResultMstrDetailDTO.getStartDate().replaceAll("-", "")
              , workPmListHInsResultMstrDetailDTO.getStartTime().replace(":", "")
              , workPmListHInsResultMstrDetailDTO.getEndDate().replaceAll("-", "")
              , workPmListHInsResultMstrDetailDTO.getEndTime().replace(":", "")
              , workPmListHInsResultMstrDetailDTO.getWorkTime() // 작업시간(분)
              , workPmListHInsResultMstrDetailDTO.getDeptId()
              , workPmListHInsResultMstrDetailDTO.getWkCtrId()
              , workPmListHInsResultMstrDetailDTO.getEmpId()
              , workPmListHInsResultMstrDetailDTO.getCloseById()
              , workPmListHInsResultMstrDetailDTO.getCloseDate()
              , workPmListHInsResultMstrDetailDTO.getUsage()
              , workPmListHInsResultMstrDetailDTO.getRemark()
              , workPmListHInsResultMstrDetailDTO.getMeasureTime()  // 작업측정시간
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
    	return rtnValue;
    }
   
    public int updateDetail(WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO, User user)
    {   
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAPMINSHLIST SET                        ");
        query.append("        comp_no    =?    , pminshlist_id  =?   ");
        query.append("      , pm_id      =?    , equip_id       =?   ");
        query.append("      , wo_type    =?    , description    =?   ");
        query.append("      , pm_type    =?    , wkor_date      =?   ");
        query.append("      , shift_type =?                          "); 
        query.append("      , eqruntime  =?    , start_date     =?   ");
        query.append("      , start_time =?    , end_date       =?   ");
        query.append("      , end_time   =?    , work_time      =?   "); // 작업시간
        query.append("      , dept_id    =?    , wkctr_id       =?   ");
        query.append("      , emp_id     =?    , close_id       =?   ");
        query.append("      , close_date =?    , usage          =?   ");
        query.append("      , remark     =?    , measure_time   =?   ");
        query.append("WHERE  comp_no             = ?                 ");
        query.append("  AND  pminshlist_id       = ?                 ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                , workPmListHInsResultMstrDetailDTO.getPmInsHListId()
                , workPmListHInsResultMstrDetailDTO.getPmId()
                , workPmListHInsResultMstrDetailDTO.getEquipId()
                , "PMI"  // workPmListHInsResultMstrDetailDTO.getWoTypeId()   
                , workPmListHInsResultMstrDetailDTO.getDescription()
                , "HINS"  // workPmListHInsResultMstrDetailDTO.getPmTypeId()
                , workPmListHInsResultMstrDetailDTO.getWkorDate().replaceAll("-", "")
                , workPmListHInsResultMstrDetailDTO.getShiftTypeId()
                , workPmListHInsResultMstrDetailDTO.getOperatingTime() // 운전시간
                , workPmListHInsResultMstrDetailDTO.getStartDate().replaceAll("-", "")
                , workPmListHInsResultMstrDetailDTO.getStartTime().replace(":", "")
                , workPmListHInsResultMstrDetailDTO.getEndDate().replaceAll("-", "")
                , workPmListHInsResultMstrDetailDTO.getEndTime().replace(":", "")
                , workPmListHInsResultMstrDetailDTO.getWorkTime() // 작업시간(분)
                , workPmListHInsResultMstrDetailDTO.getDeptId()
                , workPmListHInsResultMstrDetailDTO.getWkCtrId()
                , workPmListHInsResultMstrDetailDTO.getEmpId()
                , workPmListHInsResultMstrDetailDTO.getCloseById()
                , workPmListHInsResultMstrDetailDTO.getCloseDate()
                , workPmListHInsResultMstrDetailDTO.getUsage()
                , workPmListHInsResultMstrDetailDTO.getRemark()
                , workPmListHInsResultMstrDetailDTO.getMeasureTime()  // 작업측정시간
                
                , user.getCompNo()
                , workPmListHInsResultMstrDetailDTO.getPmInsHListId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
    	return rtnValue;
    }

    @Override
    public String checkList(
            WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                        ");
        query.append("       pminshlist_id          ");
        query.append("FROM   TAPMINSHLIST a         ");
        query.append("WHERE  1 = 1                  ");
        query.getAndQuery("a.pm_id", workPmListHInsResultMstrCommonDTO.getPmInsHListId()); // 점검기준ID
        query.getAndQuery("a.wkor_date", workPmListHInsResultMstrCommonDTO.getPopupWorkDate()); // 작업일자
        query.getAndQuery("a.measure_time", workPmListHInsResultMstrCommonDTO.getPopupMeasureTime()); // 측정시간

        List resultList = getJdbcTemplate().queryForList(query.toString());
        
        return QueryBuffer.listToString(resultList);
    }
}