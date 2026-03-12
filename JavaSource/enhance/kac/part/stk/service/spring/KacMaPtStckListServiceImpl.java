package enhance.kac.part.stk.service.spring;

import java.util.List;

import com.sap.conn.jco.JCoException;

import common.bean.User;
import dream.part.stk.dto.MaPtStckCommonDTO;
import dream.part.stk.form.MaPtStckListForm;
import dream.part.stk.service.MaPtStckListService;
import dream.part.stk.service.spring.AbstractMaPtStckListService;

/**
 * 자재재고 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="kacmaPtStckListServiceTarget"
 * @spring.txbn id="kacmaPtStckListService"
 */
public class KacMaPtStckListServiceImpl extends AbstractMaPtStckListService
{
	/**
     * @spring.constructor-arg ref="maPtStckListService"
	 */
    public KacMaPtStckListServiceImpl(MaPtStckListService maPtStckListService) {
		super(maPtStckListService);
	}

	@Override
	public int deletePtStck(String compNo, String[] deleteRows, String[] deleteRowsExt, User loginUser)
			throws Exception {
		// TODO Auto-generated method stub
		return maPtStckListService.deletePtStck(compNo, deleteRows, deleteRowsExt, loginUser);
	}

	@Override
	public int reqPtStck(MaPtStckListForm maPtStckListFoarm, User loginUser) throws Exception {
		// TODO Auto-generated method stub
		return maPtStckListService.reqPtStck(maPtStckListFoarm, loginUser);
	}

	@Override
	public int insertQrCode(String[] selectRows, String[] wcodeId, String compNo, User user) throws Exception {
		// TODO Auto-generated method stub
		return maPtStckListService.insertQrCode(selectRows, wcodeId, compNo, user);
	}

	@Override
	public int insertListQrCode(MaPtStckCommonDTO maPtStckCommonDTO, User user) throws Exception {
		// TODO Auto-generated method stub
		return maPtStckListService.insertListQrCode(maPtStckCommonDTO, user);
	}

	@Override
	public List findPtStckList(MaPtStckCommonDTO maPtStckCommonDTO, User user) {
		// TODO Auto-generated method stub
		System.out.println("!!!!!!! KAC");
		return maPtStckListService.findPtStckList(maPtStckCommonDTO, user);
	}
	
	@Override
	public String findTotalCount(MaPtStckCommonDTO maPtStckCommonDTO, User user)
	{
	    return maPtStckListService.findTotalCount(maPtStckCommonDTO, user);
	}

	@Override
	public void interfaceStock(String compNo, String[] deleteRows, String[] deleteRowsExt, User user)
			throws JCoException {
		// TODO Auto-generated method stub
		
	}
    
}

