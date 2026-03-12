package dream.work.list.form;

import common.struts.BaseForm;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultPartDetailDTO;
import dream.work.list.dto.MaWoResultPartListDTO;
import dream.work.list.dto.WorkListRecListDTO;

/**
 * 유지보수-투입부품-재활용 - 목록 form
 * @author  ssong
 * @version $Id: workListRecListForm.java,v 1.0 2015/12/01 09:13:09 ssong Exp $
 * @since   1.0
 *
 * @struts.form name="workListRecListForm"
 */
public class WorkListRecListForm extends BaseForm
{    
	/** Work order 공통DTO*/
	private MaWoResultMstrCommonDTO maWoResultMstrCommonDTO= new MaWoResultMstrCommonDTO();
	/** work order part DTO*/
	private MaWoResultPartListDTO maWoResultPartListDTO=new MaWoResultPartListDTO();
	/** 투입부품 detail- 재고등급+사용창고 두 개의 조건을 들고서 재활용 탭으로 가서 재활용자재를 불러올  때 두 가지 조건으로 검색해옴 */
	private MaWoResultPartDetailDTO maWoResultPartDetailDTO=new MaWoResultPartDetailDTO();
	/** 유지보수-투입부품-재활용 공통 */
	private WorkListRecListDTO workListRecListDTO = new WorkListRecListDTO();
	
	public MaWoResultMstrCommonDTO getMaWoResultMstrCommonDTO() {
		return maWoResultMstrCommonDTO;
	}
	public void setMaWoResultMstrCommonDTO(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO) {
		this.maWoResultMstrCommonDTO = maWoResultMstrCommonDTO;
	}
	public MaWoResultPartListDTO getMaWoResultPartListDTO() {
		return maWoResultPartListDTO;
	}
	public void setMaWoResultPartListDTO(MaWoResultPartListDTO maWoResultPartListDTO) {
		this.maWoResultPartListDTO = maWoResultPartListDTO;
	}
	public WorkListRecListDTO getWorkListRecListDTO() {
		return workListRecListDTO;
	}
	public void setWorkListRecListDTO(WorkListRecListDTO workListRecListDTO) {
		this.workListRecListDTO = workListRecListDTO;
	}
	public MaWoResultPartDetailDTO getMaWoResultPartDetailDTO() {
		return maWoResultPartDetailDTO;
	}
	public void setMaWoResultPartDetailDTO(MaWoResultPartDetailDTO maWoResultPartDetailDTO) {
		this.maWoResultPartDetailDTO = maWoResultPartDetailDTO;
	}

}
