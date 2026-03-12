package dream.work.pm.list.service.spring;

import common.bean.User;
import dream.work.pm.list.dto.MaPmPlanPopupDTO;
import dream.work.pm.list.service.MaPmMstrDetailService;
import dream.work.pm.list.service.MaPmPlanPopupService;

/**
 * 상세 serviceimpl 
 * @author  jung7126
 * @version $Id: maPmPlanPopupServiceImpl.java,v 1.0 2015/12/02 09:12:51 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maPmPlanPopupServiceTarget"
 * @spring.txbn id="maPmPlanPopupService"
 * @spring.property name="maPmMstrDetailService" ref="maPmMstrDetailService"
 */
public class MaPmPlanPopupServiceImpl implements MaPmPlanPopupService
{
    
    private MaPmMstrDetailService maPmMstrDetailService=null;
    
    public MaPmMstrDetailService getMaPmMstrDetailService()
    {
        return maPmMstrDetailService;
    }
    public void setMaPmMstrDetailService(
            MaPmMstrDetailService maPmMstrDetailService)
    {
        this.maPmMstrDetailService = maPmMstrDetailService;
    }

    public String insertPminsSched(MaPmPlanPopupDTO maPmPlanPopupDTO, User user)
    {
        String pmTemp[]=maPmPlanPopupDTO.getPmId().split(",");
        String pminsSchedId="";
        for(String i: pmTemp)
        {
            maPmMstrDetailService.insertPminsSched(i, maPmPlanPopupDTO.getPmDate(), maPmPlanPopupDTO.getRemark(), maPmPlanPopupDTO.getFlyInsType(), maPmPlanPopupDTO.getPmType(), user);
            
        }
        
        return pminsSchedId;
    }
}
