package dream.work.list.service.spring;

import common.bean.User;
import dream.work.list.dao.MaWoResultPartDetailDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultPartDetailDTO;
import dream.work.list.service.MaWoResultPartDetailService;

/**
 * 작업결과 투입자재
 * @author kim2107
 * @version $Id: MaWoResultPartDetailServiceImpl.java,v 1.0 2015/12/04 09:10:27 kim2107 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maWoResultPartDetailServiceTarget"
 * @spring.txbn id="maWoResultPartDetailService"
 * @spring.property name="maWoResultPartDetailDAO" ref="maWoResultPartDetailDAO"
 */
public class MaWoResultPartDetailServiceImpl implements MaWoResultPartDetailService
{
    private MaWoResultPartDetailDAO maWoResultPartDetailDAO = null;
    
    public MaWoResultPartDetailDAO getMaWoResultPartDetailDAO() {
		return maWoResultPartDetailDAO;
	}

	public void setMaWoResultPartDetailDAO(MaWoResultPartDetailDAO maWoResultPartDetailDAO) {
		this.maWoResultPartDetailDAO = maWoResultPartDetailDAO;
	}

	public MaWoResultPartDetailDTO findDetail(String wkOrId, String woPartId, User user)throws Exception
    {
        return maWoResultPartDetailDAO.findDetail(wkOrId, woPartId, user);
    }
    
	public int updateDetail(MaWoResultPartDetailDTO maWoResultPartDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) throws Exception
    {        
		
        return maWoResultPartDetailDAO.updateDetail(maWoResultPartDetailDTO, maWoResultMstrCommonDTO);
    }
	public int insertDetail(MaWoResultPartDetailDTO maWoResultPartDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) throws Exception
    {   		
		
		//Serial Parts 아니면 Serial 삭제 
		
        return maWoResultPartDetailDAO.insertDetail( maWoResultPartDetailDTO, maWoResultMstrCommonDTO);
    }
	public String getStockQty(String partId, String wcodeId, String partGrade, String charg,String isSerial, User loginUser)
	{
		String stockQty = "0";
		if("R".equals(partGrade))
		{
			stockQty = maWoResultPartDetailDAO.getRecStockQty(partId,wcodeId, charg , loginUser);
			
			if("Y".equals(isSerial))
			{
				String recStockQty = maWoResultPartDetailDAO.getStockQty(partId,wcodeId, charg , loginUser);
				
				stockQty = (Integer.parseInt(recStockQty)+ Integer.parseInt(stockQty))+"";
			}
		}
		else
		{
			stockQty = maWoResultPartDetailDAO.getStockQty(partId,wcodeId, charg , loginUser);
			
			if("Y".equals(isSerial))
			{
				String recStockQty = maWoResultPartDetailDAO.getRecStockQty(partId,wcodeId, charg , loginUser);

				stockQty = (Integer.parseInt(recStockQty)+ Integer.parseInt(stockQty))+"";
			}
		}
		
		return stockQty;
	}

	public String getStockQty(MaWoResultPartDetailDTO maWoResultPartDetailDTO, User loginUser) 
	{
		String partId = maWoResultPartDetailDTO.getPartId();
		String wcodeId = maWoResultPartDetailDTO.getWcodeId();
		String charg = maWoResultPartDetailDTO.getCharg();
		String partGrade = maWoResultPartDetailDTO.getPartGrade();
		String stockQty = "0";
		
		if("R".equals(partGrade))
		{
			stockQty = maWoResultPartDetailDAO.getRecStockQty(partId,wcodeId, charg , loginUser);
		}
		else
		{
			stockQty = maWoResultPartDetailDAO.getStockQty(partId,wcodeId, charg , loginUser);
		}
		
		return stockQty;
	}
}
