package enhance.kac.bd.mng.service.spring;

import common.bean.User;
import enhance.kac.bd.mng.dao.KacBdDetailDAO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;
import enhance.kac.bd.mng.service.KacBdDetailService;

/**
 * 장애보고 - 상세 serviceimpl 
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="kacBdDetailServiceTarget"
 * @spring.txbn id="kacBdDetailService"
 * @spring.property name="kacBdDetailDAO" ref="kacBdDetailDAO"
 * 
 */
public class KacBdDetailServiceImpl implements KacBdDetailService
{
    
    private KacBdDetailDAO kacBdDetailDAO = null;

    public KacBdDetailDAO getKacBdDetailDAO()
    {
        return kacBdDetailDAO;
    }

    public void setKacBdDetailDAO(KacBdDetailDAO kacBdDetailDAO)
    {
        this.kacBdDetailDAO = kacBdDetailDAO;
    }

    @Override
    public KacBdDetailDTO findDetail(KacBdCommonDTO kacBdCommonDTO, User user)
            throws Exception
    {
       
        return kacBdDetailDAO.findDetail(kacBdCommonDTO, user);
    }

    @Override
    public int insertDetail(KacBdDetailDTO kacBdDetailDTO, User loginUser)
            throws Exception
    {
        
        return kacBdDetailDAO.insertDetail(kacBdDetailDTO, loginUser);
    }

    @Override
    public int updateDetail(KacBdDetailDTO kacBdDetailDTO, User loginUser)
            throws Exception
    {
        
        return kacBdDetailDAO.updateDetail(kacBdDetailDTO);
    }

    @Override
    public int bdStatusUpdate(KacBdDetailDTO kacBdDetailDTO) throws Exception
    {
        int isVal=0;
        if(!"C".equals(kacBdDetailDTO.getBdlstStatus()))
        {
            //완료버튼 눌렀을 때
            isVal=kacBdDetailDAO.bdStatusUpdate(kacBdDetailDTO);
        }
        else
        {   
            //취소버튼 눌렀을 때
            isVal=kacBdDetailDAO.bdStatusCancel(kacBdDetailDTO);
        }
        return isVal;
    }
    
    
}
