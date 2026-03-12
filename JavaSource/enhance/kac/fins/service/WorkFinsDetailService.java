package enhance.kac.fins.service;

import java.util.List;

import common.bean.User;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsDetailDTO;

/**
 * 비행검사 - 상세 service
 * 
 * @author kim21017
 * @version $Id: WorkFinsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface WorkFinsDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkFinsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @return
     * @throws Exception
     */
    public WorkFinsDetailDTO findDetail(WorkFinsCommonDTO workFinsCommonDTO,User user)throws Exception;

    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkFinsDetailDTO workFinsDetailDTO) throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkFinsDetailDTO workFinsDetailDTO) throws Exception;
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkFinsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     * @throws Exception
     */
    public int confirmDetail(WorkFinsDetailDTO workFinsDetailDTO, User user) throws Exception;
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkFinsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     * @throws Exception
     */
    public int createDetail(WorkFinsDetailDTO workFinsDetailDTO, User user) throws Exception;
    /**
     * detail check
     * @author kim21017
     * @version $Id: WorkFinsDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     * @throws Exception
     */
    public String checkDetail(WorkFinsDetailDTO workFinsDetailDTO) throws Exception;
}
