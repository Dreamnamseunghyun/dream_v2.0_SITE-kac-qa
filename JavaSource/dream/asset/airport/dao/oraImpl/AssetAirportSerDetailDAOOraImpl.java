package dream.asset.airport.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.airport.dao.AssetAirportSerDetailDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerDetailDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;

/**
 * 항공정보통신시설 상세 dao
 * @author  kim21017
 * @version $Id: AssetAirportSerDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="assetAirportSerDetailDAOTarget"
 * @spring.txbn id="assetAirportSerDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AssetAirportSerDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements AssetAirportSerDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportSerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportServiceId
     * @param compNo
     * @return
     */
    public AssetAirportSerDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSerListDTO assetAirportSerListDTO,User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("SELECT                                                   ");
    	query.append("      comp_no                     compNo                 ");
    	query.append("      ,airportservice_id          airportServiceId       ");
    	query.append("      ,x.airport_code             plant                  ");
    	query.append("      ,SFACODE_TO_DESC(x.airport_code,'AIRPORT_CODE','SYS','','"+user.getLangId()+"') description ");
    	query.append("      ,service_design             serviceDesign          ");
    	query.append("      ,call_sign                  callSign               ");
    	query.append("      ,frequence                  frequence              ");
    	query.append("      ,oper_hours                 operHours              ");
    	query.append("      ,REMARK                     REMARK                 ");
    	query.append("FROM TAAIRPORTSERVICE x                                  ");
        query.append("WHERE 1=1                                                ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.airportservice_id", assetAirportSerListDTO.getAirportServiceId());
        query.getAndQuery("x.airport_code", assetAirportCommonDTO.getAirportCode());
        
        AssetAirportSerDetailDTO assetAirportSerDetailDTO = 
        		(AssetAirportSerDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new AssetAirportSerDetailDTO()));
        
        return assetAirportSerDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportSerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(AssetAirportSerDetailDTO assetAirportSerDetailDTO,AssetAirportCommonDTO assetAirportCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE  TAAIRPORTSERVICE SET          ");
    	query.append("      service_design     =   ?        ");
    	query.append("     ,call_sign          =   ?        ");
    	query.append("     ,frequence          =   ?        ");
    	query.append("     ,oper_hours         =   ?        ");
    	query.append("     ,remark             =   ?        ");
    	query.append("WHERE 1=1                             ");
    	query.append("AND comp_no              =   ?        ");
    	query.append("AND airportservice_id    =   ?        ");


    	Object[] objects = new Object[] {
    	       assetAirportSerDetailDTO.getServiceDesign()
    	       ,assetAirportSerDetailDTO.getCallSign()
    	       ,assetAirportSerDetailDTO.getFrequence()
    	       ,assetAirportSerDetailDTO.getOperHours()
    	       ,assetAirportSerDetailDTO.getRemark()
    	       ,assetAirportCommonDTO.getCompNo()
    	       ,assetAirportSerDetailDTO.getAirportServiceId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportSerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(AssetAirportSerDetailDTO assetAirportSerDetailDTO,AssetAirportCommonDTO assetAirportCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("INSERT  INTO TAAIRPORTSERVICE(       ");
    	query.append("         comp_no             ");
    	query.append("         ,airportservice_id  ");
    	query.append("         ,service_design     ");
        query.append("         ,call_sign          ");
        query.append("         ,frequence          ");
        query.append("         ,oper_hours         ");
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
    	query.append(")                            ");

    	
    	Object[] objects = new Object[] {
    	      assetAirportCommonDTO.getCompNo()
    	      ,assetAirportSerDetailDTO.getAirportServiceId()
    	      ,assetAirportSerDetailDTO.getServiceDesign()
    	      ,assetAirportSerDetailDTO.getCallSign()
    	      ,assetAirportSerDetailDTO.getFrequence()
    	      ,assetAirportSerDetailDTO.getOperHours()
    	      ,assetAirportSerDetailDTO.getRemark()
    	      ,assetAirportCommonDTO.getAirportCode()
        };
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}