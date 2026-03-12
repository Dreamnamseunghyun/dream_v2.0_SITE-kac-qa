package dream.asset.airport.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.airport.dao.AssetAirportSerListDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;

/**
 * 항공정보통신시설 목록 dao
 * @author  kim21017
 * @version $Id: AssetAirportSerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetAirportSerListDAOTarget"
 * @spring.txbn id="assetAirportSerListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetAirportSerListDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetAirportSerListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetAirportSerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetAirportSerListDTO
     * @param loginUser
     * @return List
     */
    public List findList(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSerListDTO assetAirportSerListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("SELECT                                                        ");
        query.append("       ''                             isDelCheck              ");
        query.append("       ,''                            seqNo                   ");
        query.append("       ,x.comp_no                     compNo                  ");
        query.append("       ,x.airportservice_id           airportServiceId        ");
        query.append("       ,x.airport_id                  airportId               ");
        query.append("       ,x.service_design              serviceDesign           ");
        query.append("       ,x.call_sign                   callSign                ");
        query.append("       ,x.frequence                   frequence               ");
        query.append("       ,x.oper_hours                  operHours               ");
        query.append("       ,x.REMARK                      REMARK                  ");
        query.append("       ,x.airport_code                 plant                  ");
    	query.append("       ,SFACODE_TO_DESC(x.airport_code,'AIRPORT_CODE','SYS','','"+loginUser.getLangId()+"') description ");
//        query.append("      ,x.plant                        plant                   ");
//        query.append("      ,(SELECT a.description                                  ");
//        query.append("      FROM TAPLANT a                                          ");
//        query.append("      WHERE a.comp_no=x.comp_no                               ");
//        query.append("      AND a.plant=x.plant)            description             ");
        query.append("FROM TAAIRPORTSERVICE x                                       ");
        query.append("WHERE 1=1                                                     ");
        query.getAndQuery("x.airport_code", assetAirportCommonDTO.getAirportCode());
        query.append(this.getWhere(assetAirportCommonDTO,assetAirportSerListDTO,loginUser));
        query.getOrderByQuery("x.airportservice_id DESC", assetAirportCommonDTO.getOrderBy(), assetAirportCommonDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: AssetAirportSerListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("DELETE TAAIRPORTSERVICE          ");
    	query.append("WHERE 1=1                    ");
    	query.getAndQuery("comp_no", compNo);
    	query.getAndQuery("airportservice_id", id);

    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSerListDTO assetAirportSerListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	if(!"".equals(assetAirportSerListDTO.getAirportServiceId())&&assetAirportSerListDTO.getAirportServiceId()!=null){
    	query.getAndQuery("x.airportservice_id", assetAirportSerListDTO.getAirportServiceId());
    	}
    	
    	return query.toString();
    }
}