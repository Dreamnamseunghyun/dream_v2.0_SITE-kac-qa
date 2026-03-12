package dream.asset.airport.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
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
public class AssetAirportListDAOSqlImpl extends BaseJdbcDaoSupportSql implements AssetAirportListDAO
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
        query.append("        ,x.description		airportDesc         ");
        query.append("        ,x.airport_loc    	airportLoc          ");
        query.append("        ,x.icao                                   ");
        query.append("        ,x.arp_lati 			arpLati             ");
        query.append("        ,x.arp_long 			arpLong             ");
        query.append("        ,x.runway_no  		runwayNo            ");
        query.append("        ,x.category                               ");
        query.append("        ,x.landing_facility 	landingFacility		");
        query.append("        ,x.remark                                 ");
        query.append("        ,x.airport_id       	airportId           ");
        query.append("FROM  TAAIRPORT x                                 ");
        query.append("WHERE 1=1                                         ");
        query.append(this.getWhere(assetAirportCommonDTO,user));

        query.getOrderByQuery("x.airport_id DESC", assetAirportCommonDTO.getOrderBy(), assetAirportCommonDTO.getDirection());
        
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
        
        query.getLikeQuery("x.description", assetAirportCommonDTO.getFilterAirportDesc());
        query.getLikeQuery("x.airport_loc", assetAirportCommonDTO.getFilterAirportLoc());
        
        if ("".equals(assetAirportCommonDTO.getAirportId()))
        {
            query.getAndQuery("x.airport_id", assetAirportCommonDTO.getAirportId());
        }
        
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