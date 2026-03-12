package dream.part.rpt.mawopthist.service;

import java.util.List;

import common.bean.User;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;
import dream.part.rpt.mawopthist.form.MaWoPtHistListForm;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaWoPtHistListService
{     
    public List findList(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser);    
    public String findTotalCount(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser);
   
    public int reqPtBuy(MaWoPtHistListForm maWoPtHistListForm, User loginUser) throws Exception;
}
