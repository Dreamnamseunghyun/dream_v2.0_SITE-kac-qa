package dream.asset.airport.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.airport.dao.AssetAirportSafetyDetailDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyDetailDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;

/**
 * 항공안전무선시설 상세 dao
 * @author  kim21017
 * @version $Id: AssetAirportSafetyDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetAirportSafetyDetailDAOTarget"
 * @spring.txbn id="assetAirportSafetyDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetAirportSafetyDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetAirportSafetyDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportSafetyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportLandingId
     * @param compNo
     * @return
     */
    public AssetAirportSafetyDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSafetyListDTO assetAirportSafetyListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("SELECT                                                   ");
    	query.append("      comp_no                     compNo                 ");
    	query.append("      ,airportlanding_id          airportLandingId       ");
    	query.append("      ,x.airport_code             plant                  ");
    	query.append("      ,SFACODE_TO_DESC(x.airport_code,'AIRPORT_CODE','SYS','','"+user.getLangId()+"') description ");
    	query.append("      ,x.identification           identification         ");
    	query.append("      ,x.frequence                frequence              ");
    	query.append("      ,x.oper_hours               operHours              ");
    	query.append("      ,x.position                 position               ");
    	query.append("      ,x.elevation                elevation              ");
    	query.append("      ,REMARK                     REMARK                 ");
    	query.append("      ,type_aid                   typeAid                ");
    	query.append("FROM TAAIRPORTLANDING x                                  ");
        query.append("WHERE 1=1                                                ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.airportlanding_id", assetAirportSafetyListDTO.getAirportLandingId());
        query.getAndQuery("x.airport_code", assetAirportCommonDTO.getAirportCode());
        
        AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO = 
        		(AssetAirportSafetyDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new AssetAirportSafetyDetailDTO()));
        
        return assetAirportSafetyDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportSafetyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSafetyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO,AssetAirportCommonDTO assetAirportCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE  TAAIRPORTLANDING SET          ");
    	query.append("      identification     =   ?        ");
    	query.append("     ,frequence          =   ?        ");
    	query.append("     ,oper_hours         =   ?        ");
    	query.append("     ,position           =   ?        ");
    	query.append("     ,elevation          =   ?        ");
    	query.append("     ,remark             =   ?        ");
    	query.append("WHERE 1=1                             ");
    	query.append("AND comp_no              =   ?        ");
    	query.append("AND airportlanding_id    =   ?        ");


    	Object[] objects = new Object[] {
    	       assetAirportSafetyDetailDTO.getIdentification()
    	       ,assetAirportSafetyDetailDTO.getFrequence()
    	       ,assetAirportSafetyDetailDTO.getOperHours()
    	       ,assetAirportSafetyDetailDTO.getPosition()
    	       ,assetAirportSafetyDetailDTO.getElevation()
    	       ,assetAirportSafetyDetailDTO.getRemark()
    	       ,assetAirportCommonDTO.getCompNo()
    	       ,assetAirportSafetyDetailDTO.getAirportLandingId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportSafetyDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSafetyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO,AssetAirportCommonDTO assetAirportCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("INSERT  INTO TAAIRPORTLANDING(       ");
    	query.append("         comp_no             ");
    	query.append("         ,airportlanding_id  ");
    	query.append("         ,identification     ");
        query.append("         ,frequence          ");
        query.append("         ,oper_hours         ");
        query.append("         ,position           ");
        query.append("         ,elevation          ");
        query.append("         ,remark             ");
        query.append("         ,airport_code       ");
    	query.append(")VALUES(                     ");
    	query.append("         ?                   ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append(")                            ");

    	
    	Object[] objects = new Object[] {
    	      assetAirportCommonDTO.getCompNo()
    	      ,assetAirportSafetyDetailDTO.getAirportLandingId()
    	      ,assetAirportSafetyDetailDTO.getIdentification()
    	      ,assetAirportSafetyDetailDTO.getFrequence()
    	      ,assetAirportSafetyDetailDTO.getOperHours()
    	      ,assetAirportSafetyDetailDTO.getPosition()
    	      ,assetAirportSafetyDetailDTO.getElevation()
    	      ,assetAirportSafetyDetailDTO.getRemark()
    	      ,assetAirportCommonDTO.getAirportCode()
        };
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}