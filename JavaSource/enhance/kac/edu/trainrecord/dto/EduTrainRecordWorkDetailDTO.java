package enhance.kac.edu.trainrecord.dto;

import common.bean.BaseDTO;
import common.util.CommonUtil;

/**
 * 교육훈련기록부 업무이력 상세 dto
 * @author  hyosung
 * @version $Id: EduTrainRecordWorkDetailDTO.java,v 1.1  hyosung Exp $
 * @since   1.0
 */
public class EduTrainRecordWorkDetailDTO extends BaseDTO
{
    /** 업무이력 ID */
    private String workTableId      = "";
    /** 업무이력명 */
    private String workHistDesc     = "";
    /** 시작일 */
    private String workStartDate    = "";
    /** 종료일 */
    private String workEndDate      = "";
    /** 비고*/
    private String remark           = "";
    
    public String getWorkTableId()
    {
        return workTableId;
    }
    public void setWorkTableId(String workTableId)
    {
        this.workTableId = workTableId;
    }
    public String getWorkHistDesc()
    {
        return workHistDesc;
    }
    public void setWorkHistDesc(String workHistDesc)
    {
        this.workHistDesc = workHistDesc;
    }
    public String getWorkStartDate()
    {
        return workStartDate;
    }
    public void setWorkStartDate(String workStartDate)
    {
        this.workStartDate = CommonUtil.convertDate(workStartDate);
    }
    public String getWorkEndDate()
    {
        return workEndDate;
    }
    public void setWorkEndDate(String workEndDate)
    {
        this.workEndDate = CommonUtil.convertDate(workEndDate);
    }
    public String getRemark()
    {
        return remark;
    }
    public void setRemark(String remark)
    {
        this.remark = remark;
    }
}
