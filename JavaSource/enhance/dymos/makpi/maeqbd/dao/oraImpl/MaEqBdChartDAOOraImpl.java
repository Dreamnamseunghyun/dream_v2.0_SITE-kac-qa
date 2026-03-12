package enhance.dymos.makpi.maeqbd.dao.oraImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.dymos.makpi.maeqbd.dao.MaEqBdChartDAO;
import enhance.dymos.makpi.maeqbd.dto.MaEqBdChartDTO;

/**
 * 설비별 BD 현황 지표 DAO
 * @author  kim21017
 * @version $Id: MaEqBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maEqBdChartDAOTarget"
 * @spring.txbn id="maEqBdChartDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqBdChartDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqBdChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqBdChartDTO
     * @return List
     */
    public List findList(MaEqBdChartDTO maEqBdChartDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                     ");
        query.append("        '' seqNo,                                                          ");
        query.append("        z.item_no equipNo,                                                 ");
        query.append("        z.description equipDesc,                                           ");
        query.append("        NVL(SUM(DECODE(b.lndn_work_time,'','',1)),'0') lndnCount,          ");
        query.append("        NVL(SUM(b.lndn_work_time),'0') lndnWorkTime,                       ");
        query.append("        COUNT(1) workCount,                                                ");
        query.append("        SUM(x.work_time) workTime,                                         ");
        query.append("        (SELECT full_desc                                                  ");
        query.append("           FROM TAEQLOC                                                    ");
        query.append("          WHERE eqloc_id = z.eqloc_id)                eqLocDesc,           ");
        query.append("        (SELECT full_desc                                                  ");
        query.append("           FROM TAEQCTG                                                    ");
        query.append("          WHERE eqctg_id = z.eqctg_id)                eqCtgDesc            ");
        query.append("FROM TAWORKORDER x, TAWOEQUIP y, TAEQUIPMENT z, TAWOFAIL b                 ");
        query.append("WHERE x.wkor_id = y.wkor_id                                                ");
        query.append("    AND x.comp_no = y.comp_no                                              ");
        query.append("    AND y.equip_id = z.equip_id                                            ");
        query.append("    AND y.comp_no = z.comp_no                                              ");
        query.append("    AND x.comp_no = b.comp_no                                              ");
        query.append("    AND x.wkor_id = b.wkor_id                                              ");
        query.append("    AND x.wo_type = 'BM' --고장                                                                                                          ");
        query.append("    AND x.wo_status = 'C'  --완료                                                                                                     ");
        query.append(this.getWhere(maEqBdChartDTO));
        query.append("    GROUP BY z.item_no, z.description, z.eqloc_id, z.eqctg_id              ");

        
        /*query.append("SELECT x.comp_no compNo,					");
        query.append("		x.yyyymm yyyymm,					");
        query.append("		x.plant plant,						");
        query.append("		x.eqloc_id eqlocId,					");
        query.append("		(SELECT description					");
        query.append("		  FROM TAEQLOC						");
        query.append("		WHERE eqloc_id = x.eqloc_id			");
        query.append("		AND comp_no = x.comp_no) eqLocDesc,	");
        query.append("		x.ma_worktime workHour,				");
        query.append("		x.ma_repairfreq bdFreqTotal,		");
        query.append("		x.ma_stopfreq bdFreqStop,			");
        query.append("		x.ma_repairtime bdTimeTotal,		");
        query.append("		x.mtbf mtbf,						");
        query.append("		x.mttr mttr,						");
        query.append("		x.mtba mtba							");
        query.append("FROM TAKPIMLOCDN x						");
        query.append("WHERE 1=1									");
        query.append(this.getWhere(maEqBdChartDTO));
        query.append("ORDER bY x.eqloc_id						");*/
        
        return getJdbcTemplate().queryForList(query.toString());
    }
   
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaEqBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqBdChartDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaEqBdChartDTO maEqBdChartDTO)
    {        
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", maEqBdChartDTO.getCompNo());
        query.getAndDateQuery("x.wkor_date", maEqBdChartDTO.getFilterStartDate(), maEqBdChartDTO.getFilterEndDate());
        // 공장 
         if(!"".equals(maEqBdChartDTO.getFilterPlantId())||!"".equals(maEqBdChartDTO.getFilterPlantDesc())){
             
             query.append("AND z.eqloc_id IN (SELECT eqloc_id       ");
             query.append("                   FROM   TAEQLOC        ");
             query.append("                   WHERE  1=1            ");
             query.getAndQuery("comp_no", maEqBdChartDTO.getCompNo());
             query.getPlantCdQuery("plant", maEqBdChartDTO.getFilterPlantId(), maEqBdChartDTO.getFilterPlantDesc(), maEqBdChartDTO.getCompNo());
             query.append("                   )                     ");
         
         }
         //위치
         if(!"".equals(maEqBdChartDTO.getFilterEqLocId())||!"".equals(maEqBdChartDTO.getFilterEqLocDesc())){

             query.getEqLocLevelQuery("z.eqloc_id", maEqBdChartDTO.getFilterEqLocId(), maEqBdChartDTO.getFilterEqLocDesc(), maEqBdChartDTO.getCompNo());

         }
         //종류
         if(!"".equals(maEqBdChartDTO.getFilterEqCtgId())||!"".equals(maEqBdChartDTO.getFilterEqCtgDesc())){

             query.getEqCtgLevelQuery("z.eqctg_id", maEqBdChartDTO.getFilterEqCtgId(), maEqBdChartDTO.getFilterEqCtgDesc(), maEqBdChartDTO.getCompNo());

         }
         
         return query.toString();
    }
}