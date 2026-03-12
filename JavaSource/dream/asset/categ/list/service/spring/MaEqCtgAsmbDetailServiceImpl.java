package dream.asset.categ.list.service.spring;

import dream.asset.categ.list.dao.MaEqCtgAsmbDetailDAO;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgAsmbDetailDTO;
import dream.asset.categ.list.service.MaEqCtgAsmbDetailService;

/**
 * 설비종류별 작업부위
 * @author kim2107
 * @version $Id: MaEqCtgAsmbDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqCtgAsmbDetailServiceTarget"
 * @spring.txbn id="maEqCtgAsmbDetailService"
 * @spring.property name="maEqCtgAsmbDetailDAO" ref="maEqCtgAsmbDetailDAO"
 */
public class MaEqCtgAsmbDetailServiceImpl implements MaEqCtgAsmbDetailService
{
    private MaEqCtgAsmbDetailDAO maEqCtgAsmbDetailDAO = null;
    
    public MaEqCtgAsmbDetailDAO getMaEqCtgAsmbDetailDAO() {
		return maEqCtgAsmbDetailDAO;
	}

	public void setMaEqCtgAsmbDetailDAO(MaEqCtgAsmbDetailDAO maEqCtgAsmbDetailDAO) {
		this.maEqCtgAsmbDetailDAO = maEqCtgAsmbDetailDAO;
	}

	public MaEqCtgAsmbDetailDTO findDetail(String eqCtgId, String eqCtgAsmbId, String compNo)throws Exception
    {
        return maEqCtgAsmbDetailDAO.findDetail(eqCtgId, eqCtgAsmbId, compNo);
    }
    
	public int updateDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO) throws Exception
    {        
        int rtnValue = 0;
        
        //1. 설비종류별 부위 갱신 처리
		rtnValue =  maEqCtgAsmbDetailDAO.updateDetail(maEqCtgAsmbDetailDTO, maEqCatalogCommonDTO);
		//2. 동일한 설비종류에 설비부위 일괄 추가하기.
		rtnValue =  maEqCtgAsmbDetailDAO.updateEqAsmbDetail(maEqCtgAsmbDetailDTO, maEqCatalogCommonDTO);
		
		
		return rtnValue;
    }
	
	
	public int insertDetail(MaEqCtgAsmbDetailDTO maEqCtgAsmbDetailDTO, MaEqCatalogCommonDTO maEqCatalogCommonDTO) throws Exception
    {        
		
		int rtnValue = 0;
		//1. 설비종류별 부위 갱신 처리
		rtnValue =  maEqCtgAsmbDetailDAO.insertDetail( maEqCtgAsmbDetailDTO, maEqCatalogCommonDTO);
		//2. 동일한 설비종류에 설비부위 일괄 추가하기.
		rtnValue =  maEqCtgAsmbDetailDAO.updateEqAsmbDetail(maEqCtgAsmbDetailDTO, maEqCatalogCommonDTO);
		
		return rtnValue;
		
    }
}
