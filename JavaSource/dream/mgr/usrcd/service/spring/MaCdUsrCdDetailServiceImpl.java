package dream.mgr.usrcd.service.spring;

import common.bean.User;
import dream.mgr.usrcd.dao.MaCdUsrCdDetailDAO;
import dream.mgr.usrcd.dto.MaCdUsrCdDetailDTO;
import dream.mgr.usrcd.service.MaCdUsrCdDetailService;

/**
 * 유형별 세부코드 
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="maCdUsrCdDetailServiceTarget"
 * @spring.txbn id="maCdUsrCdDetailService"
 * @spring.property name="maCdUsrCdDetailDAO" ref="maCdUsrCdDetailDAO"
 */
public class MaCdUsrCdDetailServiceImpl implements MaCdUsrCdDetailService
{
    private MaCdUsrCdDetailDAO maCdUsrCdDetailDAO = null;
    
    public MaCdUsrCdDetailDAO getMaCdUsrCdDetailDAO() {
        return maCdUsrCdDetailDAO;
    }

    public void setMaCdUsrCdDetailDAO(MaCdUsrCdDetailDAO maCdUsrCdDetailDAO) {
        this.maCdUsrCdDetailDAO = maCdUsrCdDetailDAO;
    }

    public MaCdUsrCdDetailDTO findDetail(User user, String cdUsrdId)throws Exception
    {
        return maCdUsrCdDetailDAO.findDetail(user, cdUsrdId);
    }
    
    public int insertDetail(MaCdUsrCdDetailDTO maCdUsrCdDetailDTO) throws Exception
    {        
        return maCdUsrCdDetailDAO.insertDetail(maCdUsrCdDetailDTO);
    }
    
    public int updateDetail(MaCdUsrCdDetailDTO maCdUsrCdDetailDTO) throws Exception
    {        
        return maCdUsrCdDetailDAO.updateDetail(maCdUsrCdDetailDTO);
    }
    
    public String validCode(MaCdUsrCdDetailDTO maCdUsrCdDetailDTO) throws Exception
    {
        return maCdUsrCdDetailDAO.validCode(maCdUsrCdDetailDTO);
    }
}
