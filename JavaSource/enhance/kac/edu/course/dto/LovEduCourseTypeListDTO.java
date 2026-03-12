package enhance.kac.edu.course.dto;

import common.bean.BaseDTO;

/**
 * 교육훈련과정 교육종류 LOV DTO
 * @author  kyw
 * @version $Id: $
 * @since   1.0
 */
public class LovEduCourseTypeListDTO extends BaseDTO
{
    private String selectedEduCourseType            ="";

    public String getSelectedEduCourseType()
    {
        return selectedEduCourseType;
    }

    public void setSelectedEduCourseType(String selectedEduCourseType)
    {
        this.selectedEduCourseType = selectedEduCourseType;
    }
}

