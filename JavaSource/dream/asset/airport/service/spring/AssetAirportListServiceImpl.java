package dream.asset.airport.service.spring;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.asset.airport.dao.AssetAirportListDAO;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.service.AssetAirportListService;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 공항현황 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: AssetAirportListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="assetAirportListServiceTarget"
 * @spring.txbn id="assetAirportListService"
 * @spring.property name="assetAirportListDAO" ref="assetAirportListDAO"
 */
public class AssetAirportListServiceImpl implements AssetAirportListService
{
    private AssetAirportListDAO assetAirportListDAO = null;

    public AssetAirportListDAO getAssetAirportListDAO() {
		return assetAirportListDAO;
	}

	public void setAssetAirportListDAO(AssetAirportListDAO assetAirportListDAO) {
		this.assetAirportListDAO = assetAirportListDAO;
	}

	public List findList(AssetAirportCommonDTO assetAirportCommonDTO, User user)
    {      
        return assetAirportListDAO.findList(assetAirportCommonDTO, user);
    }
	public String findTotalCount(AssetAirportCommonDTO assetAirportCommonDTO, User user)
	{
		return assetAirportListDAO.findTotalCount(assetAirportCommonDTO, user);
	}
	
	public List getSubList(String pCode, List resultList, String pCodeCol, String codeCol)
	{
	    List subList = new ArrayList();
	    List clonedList = new ArrayList();
	    Map rMap = null;
	    
	    clonedList.addAll(resultList);
	    
	    //Parent Equip Location Code 가 0인 Equipment를 찾아주세요.
        for(Object object : resultList)
        {
            rMap = (Map)object;
            if(String.valueOf(rMap.get(pCodeCol)).equals(pCode))
            {
                String eqLocId = String.valueOf(rMap.get(codeCol));
                clonedList.remove(rMap);
                List list = getSubList(eqLocId, clonedList, pCodeCol, codeCol);
                
                rMap.put("rows", list);
                subList.add(rMap);
            }
        }
        
        return subList;
	}
	
	public int deleteList(String[] deleteRows, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception{
        int result = 0;
        
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + assetAirportListDAO.deleteList(id,assetAirportCommonDTO.getCompNo());
            }
        return result;
    }
}

