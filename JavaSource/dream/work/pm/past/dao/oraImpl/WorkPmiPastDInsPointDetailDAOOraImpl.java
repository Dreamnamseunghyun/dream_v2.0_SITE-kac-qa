package dream.work.pm.past.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.pm.past.dao.WorkPmiPastDInsPointDetailDAO;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;
import dream.work.pm.past.dto.WorkPmiPastDInsPointDetailDTO;

/**
 * WorkPmiPastDInsPoint Page - Detail DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsPointDetailDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiPastDInsPointDetailDAOTarget"
 * @spring.txbn id="workPmiPastDInsPointDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiPastDInsPointDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiPastDInsPointDetailDAO
{
    public WorkPmiPastDInsPointDetailDTO findDetail(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                            ");
        query.append("      ''                                              seqNo                       ");
        query.append("      , ''                                            isDelCheck                  ");
        query.append("      , y.step_num                                    stepNum                     ");
        query.append("      , CASE WHEN y.eqasmb_id IS NULL                                             ");
        query.append("           THEN y.eqasmb_desc                                                     ");
        query.append("           ELSE (SELECT description                                               ");
        query.append("                   FROM TAEQASMB                                                  ");
        query.append("                  WHERE comp_no = x.comp_no                                       ");
        query.append("                    AND eqasmb_id = y.eqasmb_id)                                  ");
        query.append("           END                                        eqAsmbDesc                  ");
        query.append("      , y.check_point                                 CHECKPOINT                  ");
        query.append("      , y.check_method                                checkMethod                 ");
        query.append("      , y.fit_basis                                   fitBasis                    ");
        query.append("      , SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','', ?)   checkTypeDesc          ");
        query.append("      , x.pm_point_rslt_status                                   pmPointRsltStatusId                    ");
        query.append("      , SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','', ?)   pmPointRsltStatus          ");
        query.append("      , y.check_min                                   checkMin                    ");
        query.append("      , y.check_basis_val                             checkBasisVal               ");
        query.append("      , y.check_max                                   checkMax                    ");
        query.append("      , y.uom                                         uom                         ");
        query.append("      , y.is_active                                   isActive                    ");
        query.append("      , x.pmequip_id                                  pmEquipId                   ");
        query.append("      , y.REMARK                                      REMARK                      ");
        query.append("      , x.REMARK                                      insDetail                   ");
        query.append("      , x.pm_point_id                                 pmPointId                   ");
        query.append("      , x.result_value                                resultValue                 ");
        query.append("      , x.result_value2                               resultValue2                ");
        query.append("      , x.result_value3                               resultValue3                ");
        query.append("      , x.pminsdpoint_id                              pmInsDPointId               ");
        query.append("      , x.pminsdlist_id                               pmInsDListId                ");
        query.append("      , y.check_min||' / '||y.check_basis_val||' / '||y.check_max||' . ('||y.uom||')' checkValUom ");
        
        query.append("  , y.stwrk_point_id          stwrkPointId    ");
        query.append("  , (SELECT a.check_point                     ");
        query.append("     FROM TASTDCHECKPOINT a                   ");
        query.append("     WHERE a.std_check_point_id = y.stwrk_point_id)        stwrkPointDesc          ");
        
        query.append("FROM VWPMINSDPOINT x  JOIN TAPMPOINT y                                            ");
        query.append("ON x.pm_point_id = y.pm_point_id                                                  ");
        query.append("WHERE 1=1                                                                         ");

        query.append("AND    x.comp_no    = ?                                                           ");
        query.append("AND    x.pminsdpoint_id    = ?                                                       ");
        
        Object[] objects = new Object[] {
                 user.getLangId()
               , user.getCompNo()
               , user.getCompNo()
               , workPmiPastDInsCommonDTO.getPmInsDPointId()
        };
    
        WorkPmiPastDInsPointDetailDTO workPmiPastDInsPointDetailDTO = 
                (WorkPmiPastDInsPointDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkPmiPastDInsPointDetailDTO()));
        
        return workPmiPastDInsPointDetailDTO;
    }
}
