package dream.asset.airport.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.airport.dao.AssetAirportListDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;

/**
 * 공항현황 - 목록 
 * @author  kim21017
 * @version $Id: AssetAirportListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetAirportListDAOTarget"
 * @spring.txbn id="assetAirportListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetAirportListDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetAirportListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetAirportListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportCommonDTO
     * @return List
     */
    public List findList(AssetAirportCommonDTO assetAirportCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                            ");
        query.append("        '' 					isDelCheck          ");
        query.append("        ,''                   seqNo               ");
        query.append("        ,x.airport_loc    	airportLoc          ");
        query.append("        ,x.icao                                   ");
        query.append("        ,x.arp_lati 			arpLati             ");
        query.append("        ,x.arp_long 			arpLong             ");
        query.append("        ,x.runway_no  		runwayNo            ");
        query.append("        ,x.usage		                            ");
        query.append("        ,x.category                               ");
        query.append("        ,x.landing_facility 	landingFacility		");
        query.append("        ,x.elevation 								");
        query.append("        ,x.magvar 								");
        query.append("        ,x.remark                                 ");
        query.append("        ,x.airport_id       	airportId           ");
        query.append("        ,x.arp_dist           AS arpDist          ");
        query.append("        ,x.annual_change      AS annualChange     ");
        query.append("        ,x.runway_tb          AS runwayTb         ");
        query.append("        ,x.th_elev            AS thElev           ");
        query.append("       ,x.tch                                     ");
        query.append("       ,x.runway_len          AS runwayLen        ");
        query.append("       ,x.thr_rwy_thr         AS thrRwyThr        ");
        query.append("       ,x.thr_elevation       AS thrElevation     ");
        query.append("       ,x.tdz_elevation       AS tdzElevation     ");
        query.append("        ,x.frequence                              ");
        query.append("       ,x.channel                                 ");
        query.append("       ,x.IDENTITY                                ");
        query.append("       ,x.run_date           AS runDate           ");
        query.append("       ,x.low_land_ft        AS lowLandFt         ");
        query.append("       ,x.low_land_m         AS lowLandM          ");
        query.append("       ,x.low_takeoff_ft     AS lowTakeoffFt      ");
        query.append("       ,x.low_takeoff_m      AS lowTakeoffM       ");
        query.append("       ,x.landed_aircraft_gd AS landedAircraftGd  ");
        query.append("       ,x.coincidence                             ");
        query.append("       ,x.RESTRICTED                              ");
        query.append("       ,x.airport_code plant                      ");
        query.append("       ,SFACODE_TO_DESC(x.airport_code,'AIRPORT_CODE','SYS','','"+user.getLangId()+"') airportDesc ");
        query.append("FROM  TAAIRPORT x                                 ");
        query.append("WHERE 1=1                                         ");
        query.append(this.getWhere(assetAirportCommonDTO,user));

        query.getOrderByQuery("x.frequence", assetAirportCommonDTO.getOrderBy(), assetAirportCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(assetAirportCommonDTO.getIsLoadMaxCount(), assetAirportCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(AssetAirportCommonDTO assetAirportCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = assetAirportCommonDTO.getCompNo();
    	
    	query.append("SELECT					");
    	query.append("		count(1)			");
    	query.append("FROM   TAAIRPORT x		");
    	query.append("WHERE  1 = 1              ");
    	query.append(this.getWhere(assetAirportCommonDTO, user));

    	List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: AssetAirportListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(AssetAirportCommonDTO assetAirportCommonDTO, User loginUser)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if (!"".equals(assetAirportCommonDTO.getAirportId()))
        {
        	query.getAndQuery("x.airport_id", assetAirportCommonDTO.getAirportId());
        	return query.toString();
        }

        query.getCodeLikeQuery("x.airport_code", "SFACODE_TO_DESC(x.airport_code,'AIRPORT_CODE','SYS','','"+loginUser.getLangId()+"')", assetAirportCommonDTO.getFilterPlant(), assetAirportCommonDTO.getFilterAirportDesc());
        
        query.getLikeQuery("x.airport_loc", assetAirportCommonDTO.getFilterAirportLoc());
        query.getLikeQuery("x.icao", assetAirportCommonDTO.getFilterIcao());
        
        
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: AssetAirportListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param assetAirportCommonDTO
     * @return
     */
    public int deleteList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE FROM TAAIRPORT				");
    	query.append("WHERE comp_no	 = '"+compNo+"'	");
    	query.append("  AND airport_id = '"+id+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
}