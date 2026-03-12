package dream.org.emp.dao;

import dream.org.emp.dto.OrgEmpWrkspcDetailDTO;
import common.bean.User;
import dream.org.emp.dto.MaEmpCommonDTO;
import dream.org.emp.dto.OrgEmpWrkspcListDTO;

/**
 * 사원별전문분야 item 상세 dao
 * @author  hyosung
 * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 2015/12/04 08:10:27 hyosung Exp $
 * @since   1.0
 */
public interface OrgEmpWrkspcDetailDAO
{
    /**
     * detail find
     * @author hyosung
     * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param orgEmpWrkspcListDTO
     * @param maEmpCommonDTO
     * @return
     */
    public OrgEmpWrkspcDetailDTO findDetail(OrgEmpWrkspcListDTO orgEmpWrkspcListDTO, MaEmpCommonDTO maEmpCommonDTO, User user);

    /**
     * detail update
     * @author hyosung
     * @version $Id: PartAdjStkTakeDetailDAO.java,v 1.0 20155/12/02 08:25:47 hyosung Exp $
     * @since   1.0
     * 
     * @param orgEmpWrkspcDetailDTO
     * @param maEmpCommonDTO
     * @return
     */
    public int updateDetail(OrgEmpWrkspcDetailDTO orgEmpWrkspcDetailDTO, MaEmpCommonDTO maEmpCommonDTO);

}