package dream.asset.categ.list.service.spring;

import dream.asset.categ.list.dao.MaEqCtgPartDetailDAO;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgPartDetailDTO;
import dream.asset.categ.list.service.MaEqCtgPartDetailService;

/**
 * 설비종류별 부품
 * @author kim2107
 * @version $Id: MaEqCtgPartDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqCtgPartDetailServiceTarget"
 * @spring.txbn id="maEqCtgPartDetailService"
 * @spring.property name="maEqCtgPartDetailDAO" ref="maEqCtgPartDetailDAO"
 */
public class MaEqCtgPartDetailServiceImpl implements MaEqCtgPartDetailService
{
    private MaEqCtgPartDetailDAO maEqCtgPartDetailDAO = null;
    
    public MaEqCtgPartDetailDAO getMaEqCtgPartDetailDAO() {
		return maEqCtgPartDetailDAO;
	}

	public void setMaEqCtgPartDetailDAO(MaEqCtgPartDetailDAO maEqCtgPartDetailDAO) {
		this.maEqCtgPartDetailDAO = maEqCtgPartDetailDAO;
	}

	public MaEqCtgPartDetailDTO findDetail(String eqCtgId, String eqCtgPartId, String compNo)throws Exception
    {
        return maEqCtgPartDetailDAO.findDetail(eqCtgId, eqCtgPartId, compNo);
    }
    
	public int updateDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO) throws Exception
    {        
        
		int rtnValue = 0;
		//1. 설비종류별 부품 갱신 처리
		rtnValue =  maEqCtgPartDetailDAO.updateDetail(maEqCtgPartDetailDTO, maEqCatalogCommonDTO);
		//2. 동일한 설비종류에 설비부품  일괄 추가하기.
		rtnValue =  maEqCtgPartDetailDAO.updateEqAsmbDetail( maEqCtgPartDetailDTO, maEqCatalogCommonDTO);
		
		return rtnValue;
    }
	
	
	
	
	public int insertDetail(MaEqCtgPartDetailDTO maEqCtgPartDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO) throws Exception
    {        
		int rtnValue = 0;
		//1. 설비종류별 부품 갱신 처리
		rtnValue =  maEqCtgPartDetailDAO.insertDetail( maEqCtgPartDetailDTO, maEqCatalogCommonDTO);
		//2. 동일한 설비종류에 설비부품  일괄 추가하기.
		rtnValue =  maEqCtgPartDetailDAO.updateEqAsmbDetail( maEqCtgPartDetailDTO, maEqCatalogCommonDTO);
		
		return rtnValue;
		
    }
}
