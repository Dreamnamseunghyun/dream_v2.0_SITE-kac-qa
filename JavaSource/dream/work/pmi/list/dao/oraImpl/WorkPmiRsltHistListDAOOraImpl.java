package dream.work.pmi.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pmi.list.dao.WorkPmiRsltHistListDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiRsltHistListDTO;

/**
 * 점검결과이력 목록 Dao
 * @author  kim21017
 * @version $Id: WorkPmiRsltHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmiRsltHistListDAOTarget"
 * @spring.txbn id="workPmiRsltHistListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiRsltHistListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiRsltHistListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkPmiRsltHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @param workPmiRsltHistListDTO
     * @param loginUser
     * @return List
     */
    public List findPointList(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiRsltHistListDTO workPmiRsltHistListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                        ");
        query.append("       ''                                 isDelCheck                          ");
        query.append("      ,''                                 seqNo                               ");
        query.append("      ,x.pminspoint_id                    pmInsPointId                        ");
        query.append("      ,y.check_point                      CHECKPOINT                          ");
        query.append("      ,y.fit_basis                        fitBasis                            ");
        query.append("      ,SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"')                        checkTypeDesc   ");
        query.append("      ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+loginUser.getLangId()+"')    rsltStatusDesc  ");
        query.append("      ,x.result_value                     resultValue                         ");
        query.append("      ,y.check_min                        checkMin                            ");
        query.append("      ,y.check_basis_val                  checkBasisVal                       ");
        query.append("      ,y.check_max                        checkMax                            ");
        query.append("      ,y.uom                              uom                                 ");
        query.append("      ,z.appr_date                        apprCompDate       					");
        query.append("      ,(select aa.emp_name from taemp aa where aa.comp_no = z.comp_no and aa.emp_id = z.appr_by) apprCompBy   ");
        query.append("      ,z.wkor_date                        wkorDate                            ");
        query.append(" FROM TAPMINSPOINT x, TAPMPOINT y, TAPMINSLIST z, TAPMLST w                   ");
        query.append("  WHERE x.comp_no = y.comp_no                                                 ");
        query.append("    AND y.comp_no = z.comp_no                                                 ");
        query.append("    AND x.pminslist_id = z.pminslist_id                                       ");
        query.append("    AND x.pm_point_id = y.pm_point_id                                         ");
        query.append("    AND z.pmsched_status ='C'                                                 ");
        query.append("    AND y.pm_id = w.pm_id                                                     ");
        query.append(this.getWhere(workPmiCommonDTO,workPmiRsltHistListDTO,loginUser));
        query.append("UNION ALL                                                                     ");
        query.append("SELECT                                                                        ");
        query.append("      ''                                  isDelCheck                          ");
        query.append("      ,''                                 seqNo                               ");
        query.append("      ,x.pminsdpoint_id                   pmInsPointId                        ");
        query.append("      ,y.check_point                      CHECKPOINT                          ");
        query.append("      ,y.fit_basis                        fitBasis                            ");
        query.append("      ,SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"')                        checkTypeDesc   ");
        query.append("      ,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+loginUser.getLangId()+"')    rsltStatusDesc  ");
        query.append("      ,x.result_value                     resultValue                         ");
        query.append("      ,y.check_min                        checkMin                            ");
        query.append("      ,y.check_basis_val                  checkBasisVal                       ");
        query.append("      ,y.check_max                        checkMax                            ");
        query.append("      ,y.uom                              uom                                 ");
        query.append("      ,z.appr_date                        apprCompDate       					");
        query.append("      ,(select aa.emp_name from taemp aa where aa.comp_no = z.comp_no and aa.emp_id = z.appr_by) apprCompBy   ");
        query.append("      ,z.wkor_date                        wkorDate                            ");
        query.append(" FROM TAPMINSDPOINT x, TAPMPOINT y, TAPMINSDLIST z, TAPMLST w                 ");
        query.append("  WHERE x.comp_no = y.comp_no                                                 ");
        query.append("    AND y.comp_no = z.comp_no                                                 ");
        query.append("    AND x.pminsdlist_id = z.pminsdlist_id                                     ");
        query.append("    AND x.pm_point_id = y.pm_point_id                                         ");
        query.append("    AND z.pmsched_status ='C'                                                 ");
        query.append("    AND y.pm_id = w.pm_id                                                     ");
        query.append(this.getWhere(workPmiCommonDTO,workPmiRsltHistListDTO,loginUser));

        query.getOrderByQuery("wkorDate, pminspointid", workPmiRsltHistListDTO.getOrderBy(), workPmiRsltHistListDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString(workPmiRsltHistListDTO.getIsLoadMaxCount(), workPmiRsltHistListDTO.getFirstRow()));
    }
    
    public String findTotalCount(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiRsltHistListDTO workPmiRsltHistListDTO, User loginUser)
    {

        QueryBuffer query = new QueryBuffer();
        query.append(" SELECT                                        ");
        query.append("        COUNT(1)                               ");
        query.append("   FROM  TAPMINSDPOINT x                       ");
        query.append("  INNER JOIN TAPMPOINT y                       ");
        query.append("          ON x.comp_no = y.comp_no             ");
        query.append("         AND x.pm_point_no = y.pm_point_no     ");
        query.append("  INNER JOIN TAPMINSDLIST z                    ");
        query.append("          ON x.comp_no = z.comp_no             ");
        query.append("         AND x.pminsdlist_id = z.pminsdlist_id ");
        query.append("  INNER JOIN TAPMLST w                         ");
        query.append("          ON y.pm_id = w.pm_id                 ");
        query.append("  WHERE 1=1                                    ");
        query.append(this.getWhere(workPmiCommonDTO,workPmiRsltHistListDTO,loginUser));        
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        
        return QueryBuffer.listToString(resultList);
    }
    
    private String getWhere(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiRsltHistListDTO workPmiRsltHistListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getAndNumKeyQuery("z.equip_id", workPmiRsltHistListDTO.getEquipId());
        query.getAndQuery("y.pm_point_no", workPmiRsltHistListDTO.getPmPointNo());
        query.getAndQuery("w.pm_no", workPmiRsltHistListDTO.getPmNo());
        query.getAndDateQuery("z.end_date", workPmiRsltHistListDTO.getFilterStartDate(), workPmiRsltHistListDTO.getFilterEndDate());
        query.getAndQuery("x.comp_no", workPmiRsltHistListDTO.getCompNo());
        
    	return query.toString();
    }
}