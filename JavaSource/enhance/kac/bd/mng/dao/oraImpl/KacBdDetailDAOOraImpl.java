package enhance.kac.bd.mng.dao.oraImpl;


import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.bd.mng.dao.KacBdDetailDAO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;

/**
 * 장애보고 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: KacBdDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 * @spring.bean id="kacBdDetailDAOTarget"
 * @spring.txbn id="kacBdDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class KacBdDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements KacBdDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     *  
     * @param kacBdCommonDTO
     * @return
     */
    public KacBdDetailDTO findDetail(KacBdCommonDTO kacBdCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        query.append("SELECT                                                                        ");
        query.append("       x.bdlst_id                             bdlstId                         ");
        query.append("       ,x.bdlst_no                            bdlstNo                         ");
        query.append("       ,x.bdlst_status                        bdlstStatus                     ");
        query.append("       ,SFACODE_TO_DESC(x.bdlst_status,'BD_STATUS','SYS','"+compNo+"','"+user.getLangId()+"') bdStatusDesc        ");
        query.append("       ,x.bdlst_type                          bdlstType                       ");
        query.append("       ,SFACODE_TO_DESC(x.bdlst_type,'BDLST_TYPE','SYS','"+compNo+"','"+user.getLangId()+"') bdlstTypeDesc        ");
//        query.append("       ,x.equip_id                            equipId                         ");
//        query.append("       ,(SELECT a.description                                                 ");
//        query.append("        FROM TAEQUIPMENT a                                                    ");
//        query.append("        WHERE a.comp_no=x.comp_no                                             ");
//        query.append("          AND a.equip_id=x.equip_id )       equipDesc                       	");
//        query.append("       ,(SELECT a.model_no                                                    ");
//        query.append("        FROM TAEQUIPMENT a                                                    ");
//        query.append("        WHERE a.comp_no=x.comp_no                                             ");
//        query.append("          AND a.equip_id=x.equip_id )       model                           	");
//        query.append("      ,(SELECT a.full_desc                                                    ");
//        query.append("       FROM TAEQLOC a                                                         ");
//        query.append("       WHERE a.comp_no=x.comp_no                                              ");
//        query.append("           AND a.eqloc_id=x.eqloc_id)         eqLocDesc                       ");
//        query.append("      ,(SELECT a.setup_date                                                   ");
//        query.append("        FROM TAEQUIPMENT a                                                    ");
//        query.append("        WHERE a.comp_no=x.comp_no                                             ");
//        query.append("          AND a.equip_id=x.equip_id )       setupDate                       	");
//        query.append("      ,(SELECT a.run_date                                                     ");
//        query.append("        FROM TAEQNAVIGATION a                                                 ");
//        query.append("        WHERE a.comp_no=x.comp_no                                             ");
//        query.append("          AND a.equip_id=x.equip_id )       runDate                         	");
        query.append("       ,x.bd_start_date                       bdStartDate                     ");
        query.append("       ,x.bd_start_time                       bdStartTime                     ");
        query.append("       ,x.bd_end_date                         bdEndDate                       ");
        query.append("       ,x.bd_end_time                         bdEndTime                       ");
        query.append("       ,x.situation                           situation                       ");
        query.append("       ,x.cause                               bdCause                         ");
        query.append("       ,x.eqstop_sdate                        eqStopSDate                     ");
        query.append("       ,x.eqstop_stime                        eqStopSTime                     ");
        query.append("       ,x.eqstop_edate                        eqStopEDate                     ");
        query.append("       ,x.eqstop_etime                        eqStopETime                     ");
        query.append("       ,(SELECT a.emp_Id                                                      ");
        query.append("          FROM  TAEMP a                                                       ");
        query.append("          WHERE a.emp_id=x.notam_by)          notamId                         ");
        query.append("       ,(SELECT a.emp_name                                                    ");
        query.append("          FROM  TAEMP a                                                       ");
        query.append("          WHERE a.emp_id=x.notam_by)          notamBy                         ");
        query.append("       ,x.notam_no                            notamNo                         ");
        query.append("       ,x.notam_req_date                      notamReqDate                    ");
        query.append("       ,x.notam_req_time                      notamReqTime                    ");
        query.append("       ,x.notam_stop_date                     notamStopDate                   ");
        query.append("       ,x.notam_stop_time                     notamStopTime                   ");
        query.append("       ,x.notam_run_date                      notamRunDate                    ");
        query.append("       ,x.notam_run_time                      notamRunTime                    ");
        query.append("       ,(SELECT a.emp_id                                                      ");
        query.append("       FROM  TAEMP a                                                          ");
        query.append("        WHERE a.emp_id=x.cre_by)              creId                           ");
        query.append("       ,(SELECT a.emp_name                                                    ");
        query.append("       FROM  TAEMP a                                                          ");
        query.append("        WHERE a.emp_id=x.cre_by)              creBy                           ");
        query.append("       ,(SELECT a.emp_id                                                      ");
        query.append("       FROM  TAEMP a                                                          ");
        query.append("        WHERE a.emp_id=x.confirm_by)          confirmId                       ");
        query.append("       ,(SELECT a.emp_name                                                    ");
        query.append("       FROM  TAEMP a                                                          ");
        query.append("        WHERE a.emp_id=x.confirm_by)          confirmBy                       ");
        query.append("       ,x.dept_id                             deptId                          ");
        query.append("       ,(SELECT a.description                                                 ");
        query.append("        FROM TADEPT a                                                         ");
        query.append("        WHERE a.comp_no=x.comp_no                                             ");
        query.append("        AND a.dept_id=x.dept_id)              deptName                        ");
//        query.append("       ,x.eqloc_id                            eqLocId                         ");
        query.append("       ,x.ref_id                              refId                           ");
        query.append("       ,x.ref_type                            refType                         ");
        query.append("       ,x.obstacles_desc                      obstaclesDesc                   ");
        query.append("FROM TABDLST x                                                                ");
        query.append("WHERE 1=1                                                                     ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.bdlst_id", kacBdCommonDTO.getBdlstId());


        KacBdDetailDTO kacBdDetailDTO = 
        		(KacBdDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new KacBdDetailDTO()));
        
        return kacBdDetailDTO;
    }
    
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdDetailDTO
     * @return
     */
    public int insertDetail(KacBdDetailDTO kacBdDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
        Object[] objects = null;
        query.append(" INSERT INTO TABDLST(              ");
        query.append("         comp_no               ,bdlst_id              ,bdlst_no                         ");
        query.append("        ,bdlst_status          ,equip_id              ,bd_start_date                    ");
        query.append("        ,bd_start_time         ,bd_end_date           ,bd_end_time                      ");
        query.append("        ,situation             ,cause                 ,eqstop_sdate                     ");
        query.append("        ,eqstop_stime          ,eqstop_edate          ,eqstop_etime                     ");
        query.append("        ,notam_by              ,notam_no              ,notam_req_date                   ");
        query.append("        ,notam_req_time        ,notam_stop_date       ,notam_stop_time                  ");
        query.append("        ,notam_run_date        ,notam_run_time        ,cre_by                           ");
        query.append("        ,confirm_by            ,dept_id               ,eqloc_id                         ");
        query.append("        ,bdlst_type            ,ref_id                ,ref_type                         ");
        query.append("        ,obstacles_desc                                                                 ");
        query.append("    )VALUES(                                                                            ");
        query.append("         ?                     ,?                     ,?                                ");
        query.append("        ,?                     ,?                     ,?                                ");
        query.append("        ,?                     ,?                     ,?                                ");
        query.append("        ,?                     ,?                     ,?                                ");
        query.append("        ,?                     ,?                     ,?                                ");
        query.append("        ,?                     ,?                     ,?                                ");
        query.append("        ,?                     ,?                     ,?                                ");
        query.append("        ,?                     ,?                     ,?                                ");
        query.append("        ,?                     ,?                     ,?                                ");
        query.append("        ,?                     ,?                     ,?                                ");
        query.append("        ,?                                                                              ");
        query.append("    )                                                                                   ");

        objects = new Object[] {
                loginUser.getCompNo()
               ,kacBdDetailDTO.getBdlstId()
               ,kacBdDetailDTO.getBdlstNo()
               ,"W"
               ,kacBdDetailDTO.getEquipId()
               ,kacBdDetailDTO.getBdStartDate()
               ,kacBdDetailDTO.getBdStartTime()
               ,kacBdDetailDTO.getBdEndDate()
               ,kacBdDetailDTO.getBdEndTime()
               ,kacBdDetailDTO.getSituation()
               ,kacBdDetailDTO.getBdCause()
               ,kacBdDetailDTO.getEqStopSDate()
               ,kacBdDetailDTO.getEqStopSTime()
               ,kacBdDetailDTO.getEqStopEDate()
               ,kacBdDetailDTO.getEqStopETime()
               ,kacBdDetailDTO.getNotamId()
               ,kacBdDetailDTO.getNotamNo()
               ,kacBdDetailDTO.getNotamReqDate()
               ,kacBdDetailDTO.getNotamReqTime()
               ,kacBdDetailDTO.getNotamStopDate()
               ,kacBdDetailDTO.getNotamStopTime()
               ,kacBdDetailDTO.getNotamRunDate()
               ,kacBdDetailDTO.getNotamRunTime()
               ,kacBdDetailDTO.getCreId()
               ,kacBdDetailDTO.getConfirmId()
               ,kacBdDetailDTO.getDeptId()
               ,kacBdDetailDTO.getEqLocId()
               ,kacBdDetailDTO.getBdlstType()
               ,kacBdDetailDTO.getRefId()
               ,kacBdDetailDTO.getRefType()
               ,kacBdDetailDTO.getObstaclesDesc()
        };
            
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    

    

    public int updateDetail(KacBdDetailDTO kacBdDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("UPDATE TABDLST SET                                             ");
        query.append("      bdlst_status                      =           ?          ");
        query.append("      ,equip_id                         =           ?          ");
        query.append("      ,bd_start_date                    =           ?          ");
        query.append("      ,bd_start_time                    =           ?          ");
        query.append("      ,bd_end_date                      =           ?          ");
        query.append("      ,bd_end_time                      =           ?          ");
        query.append("      ,situation                        =           ?          ");
        query.append("      ,cause                            =           ?          ");
        query.append("      ,eqstop_sdate                     =           ?          ");
        query.append("      ,eqstop_stime                     =           ?          ");
        query.append("      ,eqstop_edate                     =           ?          ");
        query.append("      ,eqstop_etime                     =           ?          ");
        query.append("      ,notam_by                         =           ?          ");
        query.append("      ,notam_no                         =           ?          ");
        query.append("      ,notam_req_date                   =           ?          ");
        query.append("      ,notam_req_time                   =           ?          ");
        query.append("      ,notam_stop_date                  =           ?          ");
        query.append("      ,notam_stop_time                  =           ?          ");
        query.append("      ,notam_run_date                   =           ?          ");
        query.append("      ,notam_run_time                   =           ?          ");
        query.append("      ,cre_by                           =           ?          ");
        query.append("      ,confirm_by                       =           ?          ");
        query.append("      ,dept_id                          =           ?          ");
        query.append("      ,eqloc_id                         =           ?          ");
        query.append("      ,bdlst_type                       =           ?          ");
        query.append("      ,obstacles_desc                   =           ?          ");
        query.append("WHERE 1=1                                                      ");
        query.append("    AND  comp_no                        =           ?          ");
        query.append("    AND  bdlst_id                       =           ?          ");

       
        
        Object[] objects = new Object[] {
                   kacBdDetailDTO.getBdlstStatus()
                   ,kacBdDetailDTO.getEquipId()
                   ,kacBdDetailDTO.getBdStartDate()
                   ,kacBdDetailDTO.getBdStartTime()
                   ,kacBdDetailDTO.getBdEndDate()
                   ,kacBdDetailDTO.getBdEndTime()
                   ,kacBdDetailDTO.getSituation()
                   ,kacBdDetailDTO.getBdCause()
                   ,kacBdDetailDTO.getEqStopSDate()
                   ,kacBdDetailDTO.getEqStopSTime()
                   ,kacBdDetailDTO.getEqStopEDate()
                   ,kacBdDetailDTO.getEqStopETime()
                   ,kacBdDetailDTO.getNotamId()
                   ,kacBdDetailDTO.getNotamNo()
                   ,kacBdDetailDTO.getNotamReqDate()
                   ,kacBdDetailDTO.getNotamReqTime()
                   ,kacBdDetailDTO.getNotamStopDate()
                   ,kacBdDetailDTO.getNotamStopTime()
                   ,kacBdDetailDTO.getNotamRunDate()
                   ,kacBdDetailDTO.getNotamRunTime()
                   ,kacBdDetailDTO.getCreId()
                   ,kacBdDetailDTO.getConfirmId()
                   ,kacBdDetailDTO.getDeptId()
                   ,kacBdDetailDTO.getEqLocId()
                   ,kacBdDetailDTO.getBdlstType()
                   ,kacBdDetailDTO.getObstaclesDesc()
                   ,kacBdDetailDTO.getCompNo()
                   ,kacBdDetailDTO.getBdlstId()
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
        
    }

    //완료
    public int bdStatusUpdate(KacBdDetailDTO kacBdDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("UPDATE TABDLST SET                                    ");
        query.append("       bdlst_status       =  'C'                      ");
        query.append("       ,confirm_by        =   ?                       ");
        query.append("WHERE 1=1                                             ");
        query.getAndQuery("comp_no", kacBdDetailDTO.getCompNo());
        query.getAndQuery("bdlst_id", kacBdDetailDTO.getBdlstId());

         Object[] objects = new Object[] {
                kacBdDetailDTO.getConfirmId()
        };
    
        return getJdbcTemplate().update(query.toString(), objects);
    }
    
    //취소
    public int bdStatusCancel(KacBdDetailDTO kacBdDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("UPDATE TABDLST SET                                     ");
        query.append("       bdlst_status       =   'W'                      ");
        query.append("       ,confirm_by        =    ''                      ");
        query.append("WHERE 1=1                                              ");
        query.getAndQuery("comp_no", kacBdDetailDTO.getCompNo());
        query.getAndQuery("bdlst_id", kacBdDetailDTO.getBdlstId());

         Object[] objects = new Object[] {
                
        };
    
        return getJdbcTemplate().update(query.toString(), objects);
    }
   
    
}