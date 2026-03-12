package dream.work.pm.list.dao.oraImpl;

import java.util.List;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import dream.work.pm.list.dao.WorkPmiDInsDetailDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsDetailDTO;

/**
 * WorkPmiDIns Page - Detail DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmiDInsDetailDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiDInsDetailDAOTarget"
 * @spring.txbn id="workPmiDInsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiDInsDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiDInsDetailDAO
{

    public WorkPmiDInsDetailDTO findDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) 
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
        query.append("      , (SELECT a.description                                                         ");
        query.append("         FROM TAEQUIPMENT a                                                           ");
        query.append("         WHERE a.comp_no = x.comp_no AND a.equip_id = x.equip_id)     equipDesc       ");
        query.append("      , x.dept_id                                                     deptId          ");
        query.append("      , (SELECT a.description                                                         ");
        query.append("           FROM TADEPT a                                                              ");
        query.append("          WHERE a.comp_no = x.comp_no                                                 ");
        query.append("            AND a.dept_id = x.dept_id)                                deptDesc        ");
        query.append("       ,  x.wkctr_id                                                  wkctrId         ");
        query.append("       , (SELECT a.description                                                        ");
        query.append("          FROM TAWKCTR a                                                              ");
        query.append("          WHERE a.comp_no = x.comp_no                                                 ");
        query.append("          AND a.wkctr_id = x.wkctr_id)                                wkCtrDesc       ");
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
        query.append("       , (SELECT a.emp_name                                                           ");
        query.append("          FROM TAEMP a                                                                ");
        query.append("          WHERE a.comp_no = x.comp_no                                                 ");
        query.append("             AND a.emp_id = x.emp_id)                                  empDesc        ");
        query.append("       , (SELECT a.param1 FROM TACDSYSD a WHERE a.list_Type= x.wo_type||'_TYPE' AND a.cdsysd_no=x.pm_type) param ");
        query.append("       , (SELECT a.eqctg_type                                                         ");
        query.append("          FROM TAEQUIPMENT a                                                          ");
        query.append("          WHERE a.comp_no = x.comp_no AND a.equip_id = x.equip_id)     eqctgTypeId    ");
        query.append("       , (SELECT SFACODE_TO_DESC(a.eqctg_type,'EQCTG_TYPE','SYS','','"+user.getLangId()+"')  eqctgTypeDesc  ");
        query.append("          FROM TAEQUIPMENT a                                                          ");
        query.append("          WHERE a.comp_no = x.comp_no AND a.equip_id = x.equip_id)     eqctgType      ");
        query.append("       , (SELECT a.description                                                        ");
        query.append("          FROM TAPMLST a                                                              ");
        query.append("          WHERE a.comp_no = x.comp_no AND a.pm_id = x.pm_id)           pmDesc         ");
        query.append("       , start_date                                                    startDate      ");
        query.append("       , end_date                                                      endDate        ");
        query.append("       , measure_time                                                  measureTime    ");
        query.append("       , close_id                                                      closeById      ");
        query.append("       , (SELECT a.emp_name                                                           ");
        query.append("          FROM TAEMP a                                                                ");
        query.append("          WHERE a.comp_no = x.comp_no                                                 ");
        query.append("             AND a.emp_id = x.close_id)                                closeBy        ");
        query.append("       , remark                                                        remark         ");
        query.append("       , x.pmsched_status                                              schedStatusId  ");
        query.append("       , SFACODE_TO_DESC(x.pmsched_status,'PMINSDLIST_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    schedStatusDesc     ");
        query.append("       , pm_id                                                         pmId           ");
        query.append("       , (SELECT a.pm_no                                                              ");
        query.append("          FROM TAPMLST a                                                              ");
        query.append("          WHERE a.comp_no = x.comp_no AND a.pm_id = x.pm_id)           pmInsDListNo   ");
        query.append("       , work_number													 workNumberId   ");
        query.append("       , SFACODE_TO_DESC(work_number, 'WORKNUM_LIST','SYS','','"+user.getLangId()+"')   workNumberDesc  ");
        query.append("       ,(SELECT a.work_kind                                                           ");    
        query.append("         FROM TAPMLST a                                                               ");
        query.append("         WHERE a.comp_no=x.comp_no AND a.pm_id=x.pm_id)                workKind       ");
        query.append("       , SFACODE_TO_DESC((SELECT a.work_kind FROM TAPMLST a WHERE a.comp_no=x.comp_no AND a.pm_id= x.pm_id),'WORK_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    workKindDesc     ");
        query.append("       , x.change_reason                                               changeReason	");
        query.append("       , x.appr_date                                                   apprDate       ");
        query.append("       , x.appr_by                                                     apprBy         ");
        query.append("       , x.review_date                                                 reviewDate     ");
        query.append("       , x.review_by                                                   reviewBy       ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.appr_by) apprByName   ");
        query.append("       , (select aa.emp_name from taemp aa where aa.comp_no = x.comp_no and aa.emp_id = x.review_by) reviewByName    ");
        query.append("FROM TAPMINSDLIST x                                                                   ");
        query.append("WHERE  1=1                                                                            ");
        query.append("AND    x.comp_no    = ?                                                               ");
        query.append("AND    x.pmInsDlist_id    = ?                                                         ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
              , workPmiDInsCommonDTO.getPmInsDListId()
        };
    
        WorkPmiDInsDetailDTO workPmiDInsDetailDTO = 
                (WorkPmiDInsDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiDInsDetailDTO()));
        
        return workPmiDInsDetailDTO;
        
    }
    

    public int insertDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("INSERT INTO TAPMINSDLIST                  ");
        query.append("    (                                     ");
        query.append("        comp_no       , pminsdlist_id     ");
        query.append("      , pm_id         , equip_id          ");
        query.append("      , wo_type       , description       ");
        query.append("      , pm_type       , wkor_date         "); // 작업종류
        query.append("      , shift_type    , pmsched_status    "); // 작업 교대조
        query.append("      , eqruntime     , start_date        "); // 운전시간
        query.append("      , start_time    , end_date          ");
        query.append("      , end_time      , work_time         "); // 작업시간(분)
        query.append("      , dept_id       , wkctr_id          ");
        query.append("      , emp_id        , close_id          ");
        query.append("      , close_date    , work_number       ");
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
              , workPmiDInsDetailDTO.getPmInsDListId()
              , workPmiDInsCommonDTO.getPopupPmId()
              , workPmiDInsDetailDTO.getEquipId()
              , "PMI"  
              , workPmiDInsDetailDTO.getDescription()
              , "DINS"  
              , workPmiDInsCommonDTO.getPopupWorkDate().replaceAll("-", "")
              , workPmiDInsDetailDTO.getShiftTypeId()
              , "P"
              , workPmiDInsDetailDTO.getOperatingTime()
              , workPmiDInsDetailDTO.getStartDate().replaceAll("-", "")
              , workPmiDInsDetailDTO.getStartTime().replace(":", "")
              , workPmiDInsDetailDTO.getEndDate().replaceAll("-", "")
              , workPmiDInsDetailDTO.getEndTime().replace(":", "")
              , workPmiDInsDetailDTO.getWorkTime() 
              , workPmiDInsDetailDTO.getDeptId()
              , workPmiDInsDetailDTO.getWkCtrId()
              , workPmiDInsDetailDTO.getEmpId()
              , workPmiDInsDetailDTO.getCloseById()
              , workPmiDInsDetailDTO.getCloseDate()
              , workPmiDInsDetailDTO.getWorkNumberId()
              , workPmiDInsDetailDTO.getRemark()
              , workPmiDInsDetailDTO.getMeasureTime() 
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }

    public int updateDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {   
        QueryBuffer query = new QueryBuffer();
        
        int rtnValue  = 0;
        
        query.append("UPDATE TAPMINSDLIST SET                        ");
        query.append("        comp_no    =?    , pminsdlist_id  =?   ");
        query.append("      , equip_id   =?                          ");
        query.append("      , wo_type    =?    , description    =?   ");
        query.append("      , pm_type    =?    , wkor_date      =?   ");
        query.append("      , shift_type =?                          "); 
        query.append("      , eqruntime  =?    , start_date     =?   ");
        query.append("      , start_time =?    , end_date       =?   ");
        query.append("      , end_time   =?    , work_time      =?   "); // 작업시간
        query.append("      , dept_id    =?    , wkctr_id       =?   ");
        query.append("      , emp_id     =?    , close_id       =?   ");
        query.append("      , close_date =?    , work_number    =?   ");
        query.append("      , remark     =?    , measure_time   =?   ");
        query.append("      , change_reason =? 						 ");
        query.append("      , appr_date  =?    , appr_by        =?   ");
        query.append("      , review_date=?    , review_by      =?   ");
        query.append("WHERE  comp_no             = ?                 ");
        query.append("  AND  pminsdlist_id       = ?                 ");
        
        Object[] objects = new Object[] {
                user.getCompNo()
                , workPmiDInsDetailDTO.getPmInsDListId()
                , workPmiDInsDetailDTO.getEquipId()
                , "PMI"  
                , workPmiDInsDetailDTO.getDescription()
                , "DINS"
                , workPmiDInsDetailDTO.getWkorDate().replaceAll("-", "")
                , workPmiDInsDetailDTO.getShiftTypeId()
                , workPmiDInsDetailDTO.getOperatingTime() 
                , workPmiDInsDetailDTO.getStartDate().replaceAll("-", "")
                , workPmiDInsDetailDTO.getStartTime().replace(":", "")
                , workPmiDInsDetailDTO.getEndDate().replaceAll("-", "")
                , workPmiDInsDetailDTO.getEndTime().replace(":", "")
                , CommonUtil.getRowMoneyToNum(workPmiDInsDetailDTO.getWorkTime())
                , workPmiDInsDetailDTO.getDeptId()
                , workPmiDInsDetailDTO.getWkCtrId()
                , workPmiDInsDetailDTO.getEmpId()
                , workPmiDInsDetailDTO.getCloseById()
                , workPmiDInsDetailDTO.getCloseDate()
                , workPmiDInsDetailDTO.getWorkNumberId()
                , workPmiDInsDetailDTO.getRemark()
                , workPmiDInsDetailDTO.getMeasureTime() 
                , workPmiDInsDetailDTO.getChangeReason()
                , workPmiDInsDetailDTO.getApprDate()
                , workPmiDInsDetailDTO.getApprBy()
                , workPmiDInsDetailDTO.getReviewDate()
                , workPmiDInsDetailDTO.getReviewBy()
                , user.getCompNo()
                , workPmiDInsDetailDTO.getPmInsDListId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }

    @Override
    public String checkList(
            WorkPmiDInsCommonDTO workPmiDInsCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                        ");
        query.append("       pminsdlist_id          ");
        query.append("FROM   TAPMINSDLIST a         ");
        query.append("WHERE  1 = 1                  ");
        query.getAndQuery("a.pminsdlist_id", workPmiDInsCommonDTO.getPmInsDListId()); // 점검기준ID
        query.getAndQuery("a.wkor_date", workPmiDInsCommonDTO.getPopupWorkDate()); // 작업일자

        List resultList = getJdbcTemplate().queryForList(query.toString());
        
        return QueryBuffer.listToString(resultList);
    }
    
    
    public String checkPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO,User user) {

        QueryBuffer query = new QueryBuffer();
        query.append("SELECT NVL(val,0)                                             ");
        query.append("  FROM (SELECT TO_CHAR(SUM(DECODE(DECODE(y.check_type,'SEN',x.pm_point_rslt_status,'VAL',x.result_value),null,1,0))) val  ");
        query.append("          FROM TAPMINSDPOINT x RIGHT OUTER JOIN TAPMPOINT y   ");
        query.append("            ON x.comp_no = y.comp_no                          ");
        query.append("           AND x.pm_point_id = y.pm_point_id                  ");
        query.append("         WHERE 1=1                                            "); 
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        query.getStringEqualQuery("x. pminsdlist_id", workPmiDInsDetailDTO.getPmInsDListId()); //시행여부 추가되어야 할 것 같은데
        query.getAndQuery("y.is_active", "Y");
        query.append("AND x.pm_point_rslt_status IN ('GD','BD')"); // 정상, 이상 결과값인 경우만 체크
        query.append("        )                                                     ");
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    /**
     * detail update
     * @author youngjoo38
     * @version $Id: workPmiDInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @return
     */
    public int completeDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAPMINSDLIST SET       ");
        query.append("  pmsched_status      = 'C',  ");
        query.append("  close_id            = ?,    ");
        query.append("  close_date          = to_char(sysdate,'yyyymmdd')   ");
        query.append(" , pm_point_rslt_status = ?   ");
        query.append("WHERE pminsdlist_id    = ?    ");
        query.append("  AND comp_no         = ?     ");
        
        Object[] objects = new Object[] {
                workPmiDInsDetailDTO.getCloseById(),
                workPmiDInsDetailDTO.getListPmPointRsltStatus(),
                workPmiDInsDetailDTO.getPmInsDListId(),
                workPmiDInsDetailDTO.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    public int completeDetailPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAPMINSDPOINT SET        ");
        query.append("  pmsched_status      = 'C',  ");
        query.append("  actual_date         = to_char(sysdate,'yyyymmdd')   ");
        query.append("WHERE pminsdlist_id   = ?     ");
        query.append("  AND comp_no         = ?     ");
        
        Object[] objects = new Object[] {
                workPmiDInsDetailDTO.getPmInsDListId(),
                workPmiDInsDetailDTO.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    
    /**
     * detail update
     * @author youngjoo38
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int completeSched(WorkPmiDInsDetailDTO workPmiDInsDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAPMINSDSCHED SET       ");
        query.append("  pmsched_status      = 'C',  ");
        query.append("  actual_date         = ?,    ");
        query.append("  actual_time         = ?,    ");
        query.append("  check_by            = ?     ");
        query.append("WHERE pminsdlist_id    = ?     ");
        query.append("  AND comp_no         = ?     ");
        
        Object[] objects = new Object[] {
                workPmiDInsDetailDTO.getStartDate()
                ,workPmiDInsDetailDTO.getStartTime()
                ,workPmiDInsDetailDTO.getEmpId()
                ,workPmiDInsDetailDTO.getPmInsDListId()
                ,workPmiDInsDetailDTO.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    /**
     *  SP_PT_INSTOCK 프로시져 호출 
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param ptRecHistId
     * @return
     * @throws Exception
     */
    public int executePmUpdate(WorkPmiDInsDetailDTO workPmiDInsDetailDTO) throws Exception
    {
        QueryBuffer query = new QueryBuffer();

        query.append("begin                                                     ");
        query.append("SP_PM_UPDATE_LASTCPLT_DATE('"+workPmiDInsDetailDTO.getCompNo()+"', '"+workPmiDInsDetailDTO.getPmId()+"','"+workPmiDInsDetailDTO.getPmInsDSchedId()+"' );          ");
        query.append("end;                                                      ");
      
        this.getJdbcTemplate().execute(query.toString());
        
        return 0;
    }


    @Override
    public int cancelCompleteSched(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAPMINSDSCHED SET   ");
        query.append("       pmsched_status = ?  ");
        query.append("     , actual_date    = '' ");
        query.append("     , actual_time    = '' ");
        query.append("     , check_by       = '' ");
        query.append("WHERE pminsdlist_id   = ?  ");
        query.append("  AND comp_no         = ?  ");
        
        Object[] objects = new Object[] {
                 workPmiDInsDetailDTO.getSchedStatusId()
               , workPmiDInsDetailDTO.getPmInsDListId()
               , user.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }


    @Override
    public int cancelCompleteDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append(" UPDATE TAPMINSDLIST SET     ");
        query.append("        pmsched_status  = ?  ");
        query.append("      , close_id        = '' ");
        query.append("      , close_date      = '' ");
        query.append("      , is_datachanged  = 'Y' ");
        query.append("      , pm_point_rslt_status = ? ");
        query.append("  WHERE pminsdlist_id    = ?  ");
        query.append("    AND comp_no         = ?  ");
        
        Object[] objects = new Object[] {
                 workPmiDInsDetailDTO.getSchedStatusId()
               , workPmiDInsDetailDTO.getListPmPointRsltStatus()
               , workPmiDInsDetailDTO.getPmInsDListId()
               , user.getCompNo()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }


    @Override
    public int cancelCompleteDetailPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append(" UPDATE TAPMINSDPOINT SET    ");
        query.append("        pmsched_status  = ?  ");
        query.append("      , actual_date     = '' ");
        query.append("  WHERE comp_no         = ?  ");
        query.append("    AND pminsdlist_id   = ?  ");
        
        Object[] objects = new Object[] {
                 workPmiDInsDetailDTO.getSchedStatusId()
               , workPmiDInsDetailDTO.getCompNo()
               , workPmiDInsDetailDTO.getPmInsDListId()
        };
        
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }


    @Override
    public String checkEqLoc(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append(" SELECT CASE WHEN b.eqloc_id IN ( SELECT c.eqloc_id                       ");
        query.append("                                    FROM TAEQLOC c                        ");
        query.append("                                   WHERE c.comp_no = a.comp_no            ");
        query.append("                                   START WITH eqloc_id = ?                ");
        query.append("                                 CONNECT BY PRIOR eqloc_id = p_eqloc_id ) ");
        query.append("             THEN '1'                                                     ");
        query.append("             ELSE '0'                                                     ");
        query.append("              END               AS chkEqLocId                             ");
        query.append("   FROM TAPMINSDLIST a                                                    ");
        query.append("  INNER JOIN TAEQUIPMENT b                                                ");
        query.append("          ON a.comp_no  = b.comp_no                                       ");
        query.append("         AND a.equip_id = b.equip_id                                      ");
        query.append("  WHERE a.comp_no      = ?                                                ");
        query.append("    AND a.pminsdlist_id = ?                                               ");

        Object[] objects = new Object[] {
                 user.getEqLocId()
               , user.getCompNo()
               , workPmiDInsDetailDTO.getPmInsDListId()
        };
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(), objects));
    }
    
    /**
     * data Change Log
     * @author  hankyul
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 2018/10/04 19:50:00 hankyul Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public int insertDataChangeLog(String objectId, User user, String dataChangeLogId, String dataCudType, String procType, String procSubType, String changeReason)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("INSERT INTO TADATACHANGELOG    ");
        query.append("(															");
        query.append("	DATACHANGELOG_ID, 	UPDATE_TIME, 	USER_NO, 			");
        query.append("	EMP_NO, 			DEPT_NO, 		DATA_CUD_TYPE, 		");
        query.append("	PROC_TYPE, 			PROC_SUB_TYPE, 	COMP_NO,			");
        query.append("	OBJECT_ID,			CHANGE_REASON						");
        query.append(" )  														");
        query.append("VALUES (    												");
        query.append("     	?,		TO_CHAR(SYSDATE,'YYYYmmddHH24MISS'),		");
        query.append("     	(SELECT user_no FROM TAUSER 						");
        query.append("     	  WHERE comp_no = ? AND user_id = ?),				");
        query.append("     	(SELECT b.emp_no FROM TAUSER a 						");
        query.append("     		INNER JOIN TAEMP b ON a.emp_id = b.emp_id		");
        query.append("     	  WHERE a.comp_no = ? AND a.user_id = ?),			");
        query.append("     	(SELECT c.dept_no FROM TAUSER a  					");
        query.append("     		INNER JOIN TAEMP b ON a.emp_id = b.emp_id 		");
        query.append("     		INNER JOIN TADEPT c ON b.dept_id = c.dept_id 	");
        query.append("     	  WHERE a.comp_no = ? AND a.user_id = ?),			");
        query.append("     	?,		?,						?,					");
        query.append("     	?,		?,						?					");
        query.append(")							  								");
        
        Object[] objects = new Object[] {
        		dataChangeLogId
        		,user.getCompNo()
        		,user.getUserId()
        		,user.getCompNo()
        		,user.getUserId()
        		,user.getCompNo()
        		,user.getUserId()
        		,dataCudType
        		,procType
        		,procSubType
        		,user.getCompNo()
        		,objectId
        		,changeReason
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public List findDataMap(String objectKey, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 											");
        query.append(" 		*											");
        query.append("FROM 	TAPMINSDLIST								");
        query.append("WHERE comp_no 		= '"+user.getCompNo()+"'	");
        query.append("  AND pminsdlist_id 	= '"+objectKey+"'			");
     
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findDataDtlMap(String objectKey, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 											");
        query.append(" 		pminsdpoint_id as PMINSDPOINTID				");
        query.append(" 		,pm_point_id as PMPOINTID					");
        query.append("FROM 	TAPMINSDPOINT								");
        query.append("WHERE comp_no 		= '"+user.getCompNo()+"'	");
        query.append("  AND pminsdlist_id 	= '"+objectKey+"'			");
     
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public List findFieldLang(String fileName, User user)
    {
    	QueryBuffer query = new QueryBuffer();
        
    	query.append("SELECT 													");
    	query.append("		 d.page_id		AS PAGEID							");
    	query.append("		 ,d.field_id	AS FIELDID							");
    	query.append("		 ,d.key_type	AS KEYTYPE							");
    	query.append("		 ,d.key_no		AS KEYNO							");
    	query.append("		 ,d.file_name	AS FILENAME							");
    	query.append("	FROM TAPGPAGE A  										");
    	query.append("		INNER JOIN TAPAGE b ON A.page_id = b.page_id 		");
    	query.append("		INNER JOIN TAPGPAGE c ON A.c_page_id = c.page_id 	");
    	query.append("		INNER JOIN TAPGFIELD d ON c.c_page_id = d.page_id 	");
    	query.append(" WHERE 1=1 												");
    	query.append("   AND b.file_name = '"+fileName+"' 						");
    	query.append("   AND A.key_no NOT IN ('maDocLibList') 					");
     
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    public int insertDataChangeLogDtlHdr(String dataChangeLogId, String dataTitle, String fieldLocType, String fieldId, String fieldValue, String currantPage, String dtoName, String objectDtlId)
    {
        QueryBuffer query = new QueryBuffer();
        String dtoFieldId = "";
        
        if(fieldId == "startTime") dtoFieldId = dtoName + "." + "startDate";
        else if(fieldId == "endTime") dtoFieldId = dtoName + "." + "endDate";
        else dtoFieldId = dtoName + "." + fieldId;
        
        query.append(" INSERT INTO TADATACHANGELOGDTL( 										");
        query.append("            DATACHANGELOGDTL_ID, DATACHANGELOG_ID, DATA_TITLE,  		");
        query.append("            FIELD_LOC_TYPE,FIELD_ID, FIELD_VALUE, OBJECT_DTL_ID,		");
        query.append("            KEY_TYPE, KEY_NO 											");
        query.append(" ) VALUES ( 															");
        query.append("            SQADATACHANGELOGDTL_ID.NEXTVAL, 							");
        query.append("            ?,			?,			?, 								");
        query.append("            ?,			?, 			?,								");
        query.append("            (SELECT d.key_type 										");
        query.append("            	 FROM TAPAGE b  										");
        query.append("               	INNER JOIN TAPGFIELD d ON b.page_id = d.page_id 	");
        query.append("          	WHERE 1=1 												");
        query.append("          	AND b.file_name = ?					 					");
        query.append("          	AND d.field_id = ?) , 									");
        query.append("            (SELECT d.key_no	 										");
        query.append("            	 FROM TAPAGE b  										");
        query.append("               	INNER JOIN TAPGFIELD d ON b.page_id = d.page_id 	");
        query.append("          	WHERE 1=1 												");
        query.append("          	AND b.file_name = ?					 					");
        query.append("          	AND d.field_id = ?)  									");
        query.append(" ) 																	");

        
        Object[] objects = new Object[] {
        		dataChangeLogId
        		,dataTitle
        		,fieldLocType
        		,dtoName + "." + fieldId
        		,fieldValue
        		,objectDtlId
        		,currantPage
        		,dtoFieldId
        		,currantPage
        		,dtoFieldId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int insertDataChangeLogDtlPoint(String dataChangeLogId, String dataTitle, String fieldLocType, String fieldId, String fieldValue, String currantPage, String dtoName, String objectDtlId)
    {
        QueryBuffer query = new QueryBuffer();
        String dtoFieldId = "";
        
        if(fieldId == "startTime") dtoFieldId = dtoName + "." + "startDate";
        else if(fieldId == "endTime") dtoFieldId = dtoName + "." + "endDate";
        else dtoFieldId = dtoName + "." + fieldId;
        
        query.append(" INSERT INTO TADATACHANGELOGDTL( 										");
        query.append("            DATACHANGELOGDTL_ID, DATACHANGELOG_ID, DATA_TITLE,  		");
        query.append("            FIELD_LOC_TYPE,FIELD_ID, FIELD_VALUE, OBJECT_DTL_ID,		");
        query.append("            KEY_TYPE, KEY_NO 											");
        query.append(" ) VALUES ( 															");
        query.append("            SQADATACHANGELOGDTL_ID.NEXTVAL, 							");
        query.append("            ?,			?,			?, 								");
        query.append("            ?,			?, 			?,								");
        query.append("            (SELECT d.key_type 										");
        query.append("            	FROM TAPGPAGE A  										");
        query.append("                INNER JOIN TAPAGE b ON A.page_id = b.page_id 			");
        query.append("                INNER JOIN TAPGPAGE c ON A.c_page_id = c.page_id 		");
        query.append("                INNER JOIN TAPGFIELD d ON c.c_page_id = d.page_id 	");
        query.append("          	WHERE 1=1 												");
        query.append("          	AND A.key_no NOT IN ('maDocLibList') 					");
        query.append("          	AND b.file_name = ?					 					");
        query.append("          	AND d.field_id = ?) , 									");
        query.append("            (SELECT d.key_no	 										");
        query.append("            	FROM TAPGPAGE A  										");
        query.append("                INNER JOIN TAPAGE b ON A.page_id = b.page_id 			");
        query.append("                INNER JOIN TAPGPAGE c ON A.c_page_id = c.page_id 		");
        query.append("                INNER JOIN TAPGFIELD d ON c.c_page_id = d.page_id 	");
        query.append("          	WHERE 1=1 												");
        query.append("          	AND A.key_no NOT IN ('maDocLibList') 					");
        query.append("          	AND b.file_name = ?					 					");
        query.append("          	AND d.field_id = ?)									  	");
        query.append(" ) 																	");

        
        Object[] objects = new Object[] {
        		dataChangeLogId
        		,dataTitle
        		,fieldLocType
        		,dtoName + "." + fieldId
        		,fieldValue
        		,objectDtlId
        		,currantPage
        		,dtoFieldId
        		,currantPage
        		,dtoFieldId
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }


    @Override
    public List<ListOrderedMap> valWorkResultApprStatus(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT x.WRKDAYRPT_STATUS                                     ");
        query.append("FROM TAWRKDAYRPT x                                            ");
        query.append("INNER JOIN TAWRKDAYRPTPM y ON x.WRKDAYRPT_ID = y.WRKDAYRPT_ID ");
        query.append("INNER JOIN TAPMINSDLIST z ON y.PMINS_ID = z.PMINSDLIST_ID     ");       
        query.append("WHERE 1=1                                                     ");
        query.getAndQuery("x.comp_no", user.getCompNo()                          );
        query.getAndNumKeyQuery("z.PMINSDLIST_ID", workPmiDInsDetailDTO.getPmInsDListId());
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
}
