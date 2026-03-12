package dream.part.stk.service.spring;

import java.rmi.RemoteException;
import java.util.List;

import javax.xml.rpc.ServiceException;

import common.bean.User;
import dream.part.stk.dao.PartStkRecListDAO;
import dream.part.stk.dto.MaPtStckDetailDTO;
import dream.part.stk.dto.PartStkRecListDTO;
import dream.part.stk.service.PartStkRecListService;

/**
 *현재고 - 재활용 serviceImpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="partStkRecListServiceTarget"
 * @spring.txbn id="partStkRecListService"
 * @spring.property name="partStkRecListDAO" ref="partStkRecListDAO"
 */
public class PartStkRecListServiceImpl implements PartStkRecListService
{
    private PartStkRecListDAO partStkRecListDAO = null;

    public PartStkRecListDAO getPartStkRecListDAO()
    {
        return partStkRecListDAO;
    }

    public void setPartStkRecListDAO(PartStkRecListDAO partStkRecListDAO)
    {
        this.partStkRecListDAO = partStkRecListDAO;
    }

    public List findRecList(PartStkRecListDTO partStkRecListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user) throws RemoteException, ServiceException
    {      
        return partStkRecListDAO.findRecList(partStkRecListDTO,maPtStckDetailDTO,user);
    }
    public String findTotalCount(PartStkRecListDTO partStkRecListDTO,MaPtStckDetailDTO maPtStckDetailDTO, User user)
    {
        return partStkRecListDAO.findTotalCount(partStkRecListDTO,maPtStckDetailDTO, user);
    }
    

}

