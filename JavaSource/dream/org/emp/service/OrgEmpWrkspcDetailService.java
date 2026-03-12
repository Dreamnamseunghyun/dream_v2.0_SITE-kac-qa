package dream.org.emp.service;

import dream.org.emp.dto.OrgEmpWrkspcDetailDTO;
import common.bean.User;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;

/**
 * 사원별전문분야item - detail
 * @author  hyosung
 * @version $Id: PartAdjStkTakeDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface OrgEmpWrkspcDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id: PartAdjStkTakeDetailService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
     * @since   1.0
     * 
     * @param orgEmpWrkspcListDTO
     * @param maEmpCommonDTO
     * @return
     * @throws Exception
     */
    public OrgEmpWrkspcDetailDTO findDetail(OrgEmpWrkspcListDTO orgEmpWrkspcListDTO, MaEmpCommonDTO maEmpCommonDTO, User user)throws Exception;
    /**
     * detail update
     * @author hyosung
     * @version $Id: PartAdjStkTakeDetailService.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
     * @since   1.0
     * 
     * @param orgEmpWrkspcDetailDTO
     * @param maEmpCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(OrgEmpWrkspcDetailDTO orgEmpWrkspcDetailDTO, MaEmpCommonDTO maEmpCommonDTO) throws Exception;
   
}
