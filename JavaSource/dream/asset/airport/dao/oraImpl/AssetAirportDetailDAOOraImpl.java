package dream.asset.airport.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.airport.dao.AssetAirportDetailDAO;
import dream.asset.airport.dto.AssetAirportDetailDTO;

/**
 * 공항현황 - 상세
 * 
 * @author kim21017
 * @version $Id: AssetAirportDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="assetAirportDetailDAOTarget"
 * @spring.txbn id="assetAirportDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetAirportDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetAirportDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param user
     * @return
     */
    public AssetAirportDetailDTO findDetail(String airportId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT													");
        query.append("		 x.airport_id					AS airportId		");
        query.append("       ,x.airport_loc					AS airportLoc		");
        query.append("       ,x.icao											");
        query.append("       ,x.arp_lati			   		AS arpLati   		");
        query.append("       ,x.arp_long					AS arpLong			");
        query.append("       ,x.arp_dist					AS arpDist			");
        query.append("       ,x.elevation										");
        query.append("       ,x.magvar											");
        query.append("       ,x.annual_change				AS annualChange		");
        query.append("       ,x.runway_no					AS runwayNo			");
        query.append("       ,x.runway_tb					AS runwayTb			");
        query.append("       ,x.th_elev						AS thElev			");
        query.append("       ,x.tch												");
        query.append("       ,x.runway_len					AS runwayLen		");
        query.append("       ,x.thr_rwy_thr					AS thrRwyThr		");
        query.append("       ,x.thr_elevation				AS thrElevation		");
        query.append("       ,x.tdz_elevation				AS tdzElevation		");
        query.append("       ,x.usage											");
        query.append("       ,x.category										");
        query.append("       ,x.landing_facility			AS landingFacility	");
        query.append("       ,x.frequence										");
        query.append("       ,x.channel											");
        query.append("       ,x.identity										");
        query.append("       ,x.run_date					AS runDate			");
        query.append("       ,x.low_land_ft					AS lowLandFt		");
        query.append("       ,x.low_land_m					AS lowLandM			");
        query.append("       ,x.low_takeoff_ft				AS lowTakeoffFt		");
        query.append("       ,x.low_takeoff_m				AS lowTakeoffM		");
        query.append("       ,x.landed_aircraft_gd			AS landedAircraftGd	");
        query.append("       ,x.coincidence										");
        query.append("       ,x.restricted										");
        query.append("       ,x.remark											");
        query.append("       ,x.airport_code airportCode                        ");
        query.append("       ,SFACODE_TO_DESC(x.airport_code,'AIRPORT_CODE','SYS','','"+user.getLangId()+"') airportCodeDesc ");
        query.append("FROM   TAAIRPORT x										");
        query.append("WHERE  1=1												");
        query.append("  AND  x.airport_id 	= ?									");
        query.append("  AND  x.comp_no  	= ?									");

        Object[] objects = new Object[] {
        		airportId,
        		user.getCompNo()
    	};
        
        AssetAirportDetailDTO assetAirportDetailDTO = 
        		(AssetAirportDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new AssetAirportDetailDTO()));
        
        return assetAirportDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportDetailDTO
     * @return
     */
    public int insertDetail(AssetAirportDetailDTO assetAirportDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAAIRPORT													");
    	query.append("	(comp_no,		airport_id,		description,	airport_loc,		");
    	query.append("	 icao,			arp_lati,		arp_long,		arp_dist,			");
    	query.append("	 elevation,		magvar,			annual_change,	runway_no,			");
    	query.append("	 runway_tb,		th_elev,        tch,			runway_len,			");
    	query.append("	 thr_rwy_thr,	thr_elevation,  tdz_elevation,  usage,				");
    	query.append("	 category,		frequence,		channel,		landing_facility,	");
    	query.append("	 identity,		run_date,       low_land_ft,	low_takeoff_ft,		");
    	query.append("	 low_takeoff_m, coincidence,	low_land_m,		landed_aircraft_gd,	");
    	query.append("	 restricted,    remark,         airport_code       					");
    	query.append("	)	VALUES															");
    	query.append("	(?,				?,				?,				?,					");
    	query.append("	 ?,				?,				?,				?,					");
    	query.append("	 ?,				?,				?,				?,					");
    	query.append("	 ?,				?,              ?,				?,					");
    	query.append("	 ?,				?,				?,				?,					");
    	query.append("	 ?,				?,				?,				?,					");
    	query.append("	 ?,				?,				?,				?,					");
    	query.append("	 ?,				?,              ?,				?,					");
    	query.append("	 ?,             ?,		        ?     								");
    	query.append("	)																	");
    	
    	Object[] objects = new Object[] {
    			assetAirportDetailDTO.getCompNo()
    			,assetAirportDetailDTO.getAirportId()
    			,assetAirportDetailDTO.getDescription()
    			,assetAirportDetailDTO.getAirportLoc()
    			,assetAirportDetailDTO.getIcao()
    			,assetAirportDetailDTO.getArpLati()
    			,assetAirportDetailDTO.getArpLong()
    			,assetAirportDetailDTO.getArpDist()
    			,assetAirportDetailDTO.getElevation()
    			,assetAirportDetailDTO.getMagvar()
    			,assetAirportDetailDTO.getAnnualChange()
    			,assetAirportDetailDTO.getRunwayNo()
    			,assetAirportDetailDTO.getRunwayTb()
    			,assetAirportDetailDTO.getThElev()
    			,assetAirportDetailDTO.getTch()
    			,assetAirportDetailDTO.getRunwayLen()
    			,assetAirportDetailDTO.getThrRwyThr()
    			,assetAirportDetailDTO.getThrElevation()
    			,assetAirportDetailDTO.getTdzElevation()
    			,assetAirportDetailDTO.getUsage()
    			,assetAirportDetailDTO.getCategory()
    			,assetAirportDetailDTO.getFrequence()
    			,assetAirportDetailDTO.getChannel()
    			,assetAirportDetailDTO.getLandingFacility()
    			,assetAirportDetailDTO.getIdentity()
    			,assetAirportDetailDTO.getRunDate()
    			,assetAirportDetailDTO.getLowLandFt()
    			,assetAirportDetailDTO.getLowTakeoffFt()
    			,assetAirportDetailDTO.getLowTakeoffM()
    			,assetAirportDetailDTO.getCoincidence()
    			,assetAirportDetailDTO.getLowLandM()
    			,assetAirportDetailDTO.getLandedAircraftGd()
    			,assetAirportDetailDTO.getRestricted()
    			,assetAirportDetailDTO.getRemark()
    			,assetAirportDetailDTO.getAirportCode()
    	};
    	rtnValue = this.getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportDetailDTO
     * @return
     */
    public int updateDetail(AssetAirportDetailDTO assetAirportDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("UPDATE TAAIRPORT SET			");
    	query.append("	 description		= ?		");
    	query.append("	,airport_loc		= ?		");
    	query.append("	,icao				= ?		");
    	query.append("	,arp_lati			= ?		");
    	query.append("	,arp_long			= ?		");
    	query.append("	,arp_dist			= ?		");
    	query.append("	,elevation			= ?		");
    	query.append("	,magvar				= ?		");
    	query.append("	,annual_change		= ?		");
    	query.append("	,runway_no			= ?   	");
    	query.append("	,runway_tb			= ?   	");
    	query.append("	,th_elev			= ?	  	");
    	query.append("	,tch				= ?	  	");
    	query.append("	,runway_len			= ?   	");
    	query.append("	,thr_rwy_thr		= ?		");
    	query.append("	,thr_elevation		= ?		");
    	query.append("	,tdz_elevation		= ?		");
    	query.append("	,usage				= ?		");
    	query.append("	,category			= ?		");
    	query.append("	,landing_facility	= ?		");
    	query.append("	,frequence			= ?		");
    	query.append("	,channel			= ?		");
    	query.append("	,identity			= ?		");
    	query.append("	,run_date			= ?		");
    	query.append("	,low_land_ft		= ?	   	");
    	query.append("	,low_land_m			= ?   	");
    	query.append("	,low_takeoff_ft		= ?   	");
    	query.append("	,low_takeoff_m		= ?   	");
    	query.append("	,landed_aircraft_gd	= ?   	");
    	query.append("	,coincidence		= ?		");
    	query.append("	,restricted			= ?		");
    	query.append("	,remark				= ?		");
    	query.append("  ,airport_code       = ?     ");
    	query.append("WHERE comp_no  		= ?		");
    	query.append("AND airport_id		= ?		");
    	
    	Object[] objects = new Object[] {
    			assetAirportDetailDTO.getDescription()
    			,assetAirportDetailDTO.getAirportLoc()
    			,assetAirportDetailDTO.getIcao()
    			,assetAirportDetailDTO.getArpLati()
    			,assetAirportDetailDTO.getArpLong()
    			,assetAirportDetailDTO.getArpDist()
    			,assetAirportDetailDTO.getElevation()
    			,assetAirportDetailDTO.getMagvar()
    			,assetAirportDetailDTO.getAnnualChange()
    			,assetAirportDetailDTO.getRunwayNo()
    			,assetAirportDetailDTO.getRunwayTb()
    			,assetAirportDetailDTO.getThElev()
    			,assetAirportDetailDTO.getTch()
    			,assetAirportDetailDTO.getRunwayLen()
    			,assetAirportDetailDTO.getThrRwyThr()
    			,assetAirportDetailDTO.getThrElevation()
    			,assetAirportDetailDTO.getTdzElevation()
    			,assetAirportDetailDTO.getUsage()
    			,assetAirportDetailDTO.getCategory()
    			,assetAirportDetailDTO.getLandingFacility()
    			,assetAirportDetailDTO.getFrequence()
    			,assetAirportDetailDTO.getChannel()
    			,assetAirportDetailDTO.getIdentity()
    			,assetAirportDetailDTO.getRunDate()
    			,assetAirportDetailDTO.getLowLandFt()
    			,assetAirportDetailDTO.getLowLandM()
    			,assetAirportDetailDTO.getLowTakeoffFt()
    			,assetAirportDetailDTO.getLowTakeoffM()
    			,assetAirportDetailDTO.getLandedAircraftGd()
    			,assetAirportDetailDTO.getCoincidence()
    			,assetAirportDetailDTO.getRestricted()
    			,assetAirportDetailDTO.getRemark()
    			,assetAirportDetailDTO.getAirportCode()
    			,assetAirportDetailDTO.getCompNo()
    			,assetAirportDetailDTO.getAirportId()
    	};
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
}