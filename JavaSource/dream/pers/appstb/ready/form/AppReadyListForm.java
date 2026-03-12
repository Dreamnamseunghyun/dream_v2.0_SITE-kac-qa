package dream.pers.appstb.ready.form;

import common.struts.BaseForm;
import dream.invt.list.dto.InvtCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.pers.appstb.ready.dto.AppReadyCommonDTO;
import enhance.dymos.mawo.madaily.dto.MaWoDailyCommonDTO;
import enhance.kac.edu.course.dto.EduCourseManualCommonDTO;
import enhance.kac.work.rpt.rinseditrpt.dto.KacRptRinsEditRptDTO;

/**
 * 목록
 * @author  javaworker
 * @version $Id: AppReadyListForm.java,v 1.1 2013/08/30 09:13:19 javaworker Exp $
 * @since   1.0
 *
 * @struts.form name="appReadyListForm"
 */
public class AppReadyListForm extends BaseForm
{    
    /** 공통 */
    private AppReadyCommonDTO appReadyCommonDTO = new AppReadyCommonDTO();
    /** 일일작업일지확인 */
    private MaWoDailyCommonDTO maWoDailyCommonDTO = new MaWoDailyCommonDTO();
    /** 투자진행확인 */
    private InvtCommonDTO invtCommonDTO = new InvtCommonDTO();
    /** 교육훈련 교범*/
    private EduCourseManualCommonDTO eduCourseManualCommonDTO =new EduCourseManualCommonDTO();
    /** 작업일지 공통 */
    private MaWoDayRptCommonDTO maWoDayRptCommonDTO = new MaWoDayRptCommonDTO();
    
    private KacRptRinsEditRptDTO kacRptRinsEditRptDTO = new KacRptRinsEditRptDTO();
    
    public MaWoDayRptCommonDTO getMaWoDayRptCommonDTO() {
		return maWoDayRptCommonDTO;
	}

	public void setMaWoDayRptCommonDTO(MaWoDayRptCommonDTO maWoDayRptCommonDTO) {
		this.maWoDayRptCommonDTO = maWoDayRptCommonDTO;
	}

	public AppReadyCommonDTO getAppReadyCommonDTO()
    {
        return appReadyCommonDTO;
    }

    public void setAppReadyCommonDTO(AppReadyCommonDTO appReadyCommonDTO)
    {
        this.appReadyCommonDTO = appReadyCommonDTO;
    }

    public MaWoDailyCommonDTO getMaWoDailyCommonDTO()
    {
        return maWoDailyCommonDTO;
    }

    public void setMaWoDailyCommonDTO(MaWoDailyCommonDTO maWoDailyCommonDTO)
    {
        this.maWoDailyCommonDTO = maWoDailyCommonDTO;
    }

    public InvtCommonDTO getInvtCommonDTO()
    {
        return invtCommonDTO;
    }

    public void setInvtCommonDTO(InvtCommonDTO invtCommonDTO)
    {
        this.invtCommonDTO = invtCommonDTO;
    }

    public EduCourseManualCommonDTO getEduCourseManualCommonDTO()
    {
        return eduCourseManualCommonDTO;
    }

    public void setEduCourseManualCommonDTO(
            EduCourseManualCommonDTO eduCourseManualCommonDTO)
    {
        this.eduCourseManualCommonDTO = eduCourseManualCommonDTO;
    }

	public KacRptRinsEditRptDTO getKacRptRinsEditRptDTO() {
		return kacRptRinsEditRptDTO;
	}

	public void setKacRptRinsEditRptDTO(KacRptRinsEditRptDTO kacRptRinsEditRptDTO) {
		this.kacRptRinsEditRptDTO = kacRptRinsEditRptDTO;
	}
}