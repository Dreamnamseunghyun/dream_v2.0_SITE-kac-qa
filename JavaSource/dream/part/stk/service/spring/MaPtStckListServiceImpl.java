package dream.part.stk.service.spring;

import java.util.List;

import com.sap.conn.jco.JCoException;

import common.bean.User;
import common.util.CommonUtil;
import dream.part.stk.dao.MaPtStckDetailDAO;
import dream.part.stk.dao.MaPtStckListDAO;
import dream.part.stk.dto.MaPtStckCommonDTO;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.form.MaPtStckListForm;
import dream.part.stk.service.MaPtStckListService;
import intf.kac.sap.service.KacSapIntfService;

/**
 * 자재재고 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maPtStckListServiceTarget"
 * @spring.txbn id="maPtStckListService"
 * @spring.property name="maPtStckListDAO" ref="maPtStckListDAO"
 * @spring.property name="maPtStckDetailDAO" ref="maPtStckDetailDAO"
 * @spring.property name="kacSapIntfService" ref="kacSapIntfService"
 */
public class MaPtStckListServiceImpl implements MaPtStckListService
{
    private MaPtStckListDAO maPtStckListDAO = null;
    private MaPtStckDetailDAO maPtStckDetailDAO = null;
    private KacSapIntfService kacSapIntfService = null;
    
    
    public KacSapIntfService getKacSapIntfService() {
		return kacSapIntfService;
	}

	public void setKacSapIntfService(KacSapIntfService kacSapIntfService) {
		this.kacSapIntfService = kacSapIntfService;
	}

	public MaPtStckListDAO getMaPtStckListDAO() 
    {
		return maPtStckListDAO;
	}

	public void setMaPtStckListDAO(MaPtStckListDAO maPtStckListDAO) 
	{
		this.maPtStckListDAO = maPtStckListDAO;
	}
	
	public MaPtStckDetailDAO getMaPtStckDetailDAO()
    {
        return maPtStckDetailDAO;
    }

    public void setMaPtStckDetailDAO(MaPtStckDetailDAO maPtStckDetailDAO)
    {
        this.maPtStckDetailDAO = maPtStckDetailDAO;
    }

    public List findPtStckList(MaPtStckCommonDTO maPtStckCommonDTO, User user)
    {      
        return maPtStckListDAO.findPtStckList(maPtStckCommonDTO,user);
    }
	
	public int deletePtStck(String compNo, String[] deleteRows, String[] deleteRowsExt, User loginUser) throws Exception
	{
        int result = 0;

        MaPtStckDetailDTO maPtStckDetailDTO = null;
        int stockQty = 0;
        for(int i = 0; deleteRows.length > i ; i++)
        {
            // 삭제전 재고수량을 0으로 맞추기 위해, 현재 재고수량을 조회한다. 
            maPtStckDetailDTO = new MaPtStckDetailDTO();
            maPtStckDetailDTO.setCompNo(compNo);
            maPtStckDetailDTO.setWcodeId(deleteRows[i]);
            maPtStckDetailDTO.setPartId(deleteRowsExt[i]);
            
            stockQty= CommonUtil.parseInt(maPtStckDetailDAO.getAllStockQty(maPtStckDetailDTO));
            //등굽 종류 구해오기
            String[] gradeArr = maPtStckDetailDAO.getStockGrade(maPtStckDetailDTO);
            // 재고수량이 존재하면 출고 처리 
            if(stockQty > 0)
            {
            	for (int j = 0; j < gradeArr.length; j++) {
	                String ptIssHistId = maPtStckDetailDAO.getNextSequence("SQAPTISSHIST_ID");
	                maPtStckDetailDAO.insertPtIssHistory(ptIssHistId, stockQty+"",gradeArr[j], maPtStckDetailDTO, loginUser);
	                maPtStckDetailDAO.executeSpPtOutStock(compNo, ptIssHistId);
            	}
            }
            // 재고수량이 (-) 이면, 재고수량을 차이만큼 입고시킨다. 즉, 재고수량이 0이되도록 입고시키는것.  
            else if(stockQty < 0)
            {
            	for (int j = 0; j < gradeArr.length; j++) {
            		String ptRecHistId = maPtStckDetailDAO.getNextSequence("SQAPTRECHIST_ID");
                    maPtStckDetailDAO.insertPtRecHistory(ptRecHistId, (stockQty*-1)+"",gradeArr[j], maPtStckDetailDTO, loginUser);
                    maPtStckDetailDAO.executeSpPtInStock(compNo, ptRecHistId);
            	}
            }
            
            // 삭제처리한다. 
            result = result + maPtStckListDAO.deletePtStck(compNo, deleteRows[i], deleteRowsExt[i]);
        }
        
        return result;
    }
	public int reqPtStck(MaPtStckListForm maPtStckListForm, User loginUser) throws Exception
	{
		String[] selectRows = maPtStckListForm.getSelectRows();
		selectRows = CommonUtil.makeRepRemoval(selectRows);
        int result = 0;
        result = result + maPtStckListDAO.reqHdrPtStck(maPtStckListForm,selectRows[0],loginUser);
        for(int i = 0; selectRows.length > i ; i++)
        {
//            // 구매신청
            result = result + maPtStckListDAO.reqDtlPtStck(maPtStckListForm,selectRows[i],loginUser);
        }
        
        return result;
    }
	
	public int insertQrCode(String[] selectRows,String[] wcodeId, String compNo, User loginUser) throws Exception{
		
		//일단 지운뒤에 insert하여 이전의  출력 데이터를 삭제한다.
		maPtStckListDAO.deleteQrCode(loginUser);
	    
        int result = 0;
        if(!selectRows.equals(null))       
        for(int i=0; i<selectRows.length;i++)
        {
        	result = result + maPtStckListDAO.insertQrCode(selectRows[i],wcodeId[i],compNo,loginUser);
        }
        return result;
    }
	public int insertListQrCode(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser) throws Exception{
		
		//일단 지운뒤에 insert하여 이전의  출력 데이터를 삭제한다.
		maPtStckListDAO.deleteQrCode(loginUser);
		return maPtStckListDAO.insertListQrCode(maPtStckCommonDTO,loginUser);
	}
	
	 public String findTotalCount(MaPtStckCommonDTO maPtStckCommonDTO, User loginUser)
	    {
	        return maPtStckListDAO.findTotalCount(maPtStckCommonDTO, loginUser);
	    }

	@Override
	public void interfaceStock(String compNo, String[] wcodeIdArr, String[] partNoArr, User user) throws JCoException {
		// TODO Auto-generated method stub
		
		for(int i = 0; wcodeIdArr.length > i ; i++)
        {
			//0:plant, 1:wcode
			String[] plantWcode = kacSapIntfService.getWcode(wcodeIdArr[i]);
			
			kacSapIntfService.partSotckIntf(partNoArr[i], plantWcode[0], plantWcode[1], compNo);
			
        }

	}



}

