package dream.part.stk.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.part.stk.dao.MaPtStckPutDateListDAO;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.MaPtStckPutDateListDTO;
import dream.part.stk.service.MaPtStckPutDateListService;

/**
 *현재고 - 예비품 입고일자 serviceImpl
 * @author euna0207
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maPtStckPutDateListServiceTarget"
 * @spring.txbn id="maPtStckPutDateListService"
 * @spring.property name="maPtStckPutDateListDAO" ref="maPtStckPutDateListDAO"
 */
public class MaPtStckPutDateListServiceImpl implements MaPtStckPutDateListService
{
    private MaPtStckPutDateListDAO maPtStckPutDateListDAO = null;

    public MaPtStckPutDateListDAO getMaPtStckPutDateListDAO()
    {
        return maPtStckPutDateListDAO;
    }

    public void setMaPtStckPutDateListDAO(MaPtStckPutDateListDAO maPtStckPutDateListDAO)
    {
        this.maPtStckPutDateListDAO = maPtStckPutDateListDAO;
    }

    public List findRecList(MaPtStckPutDateListDTO maPtStckPutDateListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user) throws RemoteException, ServiceException
    {      
        return maPtStckPutDateListDAO.findRecList(maPtStckPutDateListDTO,maPtStckDetailDTO,user);
    }
    public String findTotalCount(MaPtStckPutDateListDTO maPtStckPutDateListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user)
    {
        return maPtStckPutDateListDAO.findTotalCount(maPtStckPutDateListDTO,maPtStckDetailDTO, user);
    }
    

}

