package enhance.kac.edu.yearplan.dao;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanTargetSpListDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface EduYearPlanTargetSpListDAO
{
    public List findList(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO, User user) throws IOException;
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, EduYearPlanTargetSpListDTO eduYearPlanTargetSpListDTO, User user) throws IOException;
}
