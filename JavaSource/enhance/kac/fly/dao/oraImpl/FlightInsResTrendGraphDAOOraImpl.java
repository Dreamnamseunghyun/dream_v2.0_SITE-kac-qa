package enhance.kac.fly.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.CommonUtil;
import common.util.QueryBuffer;
import enhance.kac.fly.dao.FlightInsResTrendGraphDAO;
import enhance.kac.fly.dto.FlightInsResTrendGraphDTO;

/**
 * @spring.bean id="flightInsResTrendGraphDAOTarget"
 * @spring.txbn id="flightInsResTrendGraphDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */


public class FlightInsResTrendGraphDAOOraImpl extends BaseJdbcDaoSupportOra implements FlightInsResTrendGraphDAO
{

    @Override
    public List findGraph(FlightInsResTrendGraphDTO flightInsResTrendGraphDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                        ");
        query.append("    a.comp_no                                         compNo                  ");
        query.append("    ,a.FLYINSHDR_ID                                    flyinshdrId            ");
        query.append("    ,b.TX1                                             TX1                    ");
        query.append("    ,b.TX2                                             TX2                    ");       
        query.append("FROM TZFLYINSHDR a INNER JOIN TZFLYINSDTL b                                   ");
        query.append("ON a.comp_no=b.comp_no                                                        ");
        query.append("AND a.FLYINSHDR_ID=b.FLYINSHDR_ID                                             ");
        query.append(this.getWhere(flightInsResTrendGraphDTO, user)                                  );
        query.append("GROUP BY a.comp_no, a.FLYINSHDR_ID, b.TX1, b.TX2                              ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    
    public String getWhere(FlightInsResTrendGraphDTO flightInsResTrendGraphDTO,User user)
    {
        String compNo = flightInsResTrendGraphDTO.getCompNo();
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("a.comp_no", user.getCompNo());
        query.getAndDateQuery("a.ins_date", flightInsResTrendGraphDTO.getFilterInsFromDate(), flightInsResTrendGraphDTO.getFilterInsToDate());
        query.getUsrCdQuery("a.FLYINS_TYPE", flightInsResTrendGraphDTO.getFilterFlyinsTypeId(), flightInsResTrendGraphDTO.getFilterFlyinsTypeDesc(), "FLYINS_TYPE", compNo,user.getLangId());
        query.getLikeQuery("a.equip_id", flightInsResTrendGraphDTO.getFilterEquipId());
        query.getUsrCdQuery("b.FLYINS_POINT", flightInsResTrendGraphDTO.getFilterFlyinsPointId(), flightInsResTrendGraphDTO.getFilterFlyinsPointDesc(), "a.FLYINS_TYPE", compNo,user.getLangId());
        
        return query.toString();
    }


    @Override
    public List findAxis(FlightInsResTrendGraphDTO flightInsResTrendGraphDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                        ");
        query.append("       TO_CHAR(TO_DATE(a.ins_date,'yyyymmdd'),'yyyy.mm.dd')   AS insDate      ");
        query.append("FROM TZFLYINSHDR a INNER JOIN TZFLYINSDTL b                                   ");
        query.append("ON a.comp_no=b.comp_no                                                        ");
        query.append("AND a.FLYINSHDR_ID=b.FLYINSHDR_ID                                             ");
        query.append(this.getWhere(flightInsResTrendGraphDTO, user)                                  );
        query.append("GROUP BY a.ins_date                                                           ");
        query.append("ORDER BY a.ins_date                                                           ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
}
