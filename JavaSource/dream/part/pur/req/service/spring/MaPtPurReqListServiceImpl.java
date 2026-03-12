package dream.part.pur.req.service.spring;

import java.util.List;

import common.bean.User;
import dream.part.pur.req.dao.MaPtPurReqListDAO;
import dream.part.pur.req.dto.MaPtReqCommonDTO;
import dream.part.pur.req.service.MaPtPurReqListService;

/**
 * 부품수리 - 목록 serviceimpl
 * @author ssong
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maPtPurReqListServiceTarget"
 * @spring.txbn id="maPtPurReqListService"
 * @spring.property name="maPtPurReqListDAO" ref="maPtPurReqListDAO"
 */
public class MaPtPurReqListServiceImpl implements MaPtPurReqListService
{
    private MaPtPurReqListDAO maPtPurReqListDAO = null;

    public MaPtPurReqListDAO getMaPtPurReqListDAO() 
    {
        return maPtPurReqListDAO;
    }

    public void setMaPtPurReqListDAO(MaPtPurReqListDAO maPtPurReqListDAO) 
    {
        this.maPtPurReqListDAO = maPtPurReqListDAO;
    }

    public List findList(MaPtReqCommonDTO maPtReqCommonDTO, User user)
    {      
        return maPtPurReqListDAO.findList(maPtReqCommonDTO,user);
    }
    
    public int deleteList(String compNo, String[] deleteRows) throws Exception
    {
        int result = 0;

        for(int i = 0; deleteRows.length > i ; i++)
        {
            result = result + maPtPurReqListDAO.deleteList(compNo, deleteRows[i]);
        }
        
        return result;
    }
    public String findTotalCount(MaPtReqCommonDTO maPtReqCommonDTO, User user)
    {
        return maPtPurReqListDAO.findTotalCount(maPtReqCommonDTO, user);
    }



}