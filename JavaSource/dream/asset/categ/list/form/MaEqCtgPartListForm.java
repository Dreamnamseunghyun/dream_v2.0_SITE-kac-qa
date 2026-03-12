package dream.asset.categ.list.form;

import common.struts.BaseForm;
import dream.asset.categ.list.dto.MaEqCatalogCommonDTO;
import dream.asset.categ.list.dto.MaEqCtgPartListDTO;

/**
 * 설비종류별 부품 목록
 * @author  kim21017
 * @version $Id: MaEqCtgPartListForm.java,v 1.0 2015/12/01 09:13:09 kim21017 Exp $
 * @since   1.0
 *
 * @struts.form name="maEqCtgPartListForm"
 */
public class MaEqCtgPartListForm extends BaseForm
{    
    //===============================================================
    /** 공통 */
    private MaEqCatalogCommonDTO maEqCatalogCommonDTO = new MaEqCatalogCommonDTO();
    /**  설비종류별 부품 목록  */
    private MaEqCtgPartListDTO maEqCtgPartListDTO = new MaEqCtgPartListDTO();
	

	public MaEqCatalogCommonDTO getMaEqCatalogCommonDTO() {
		return maEqCatalogCommonDTO;
	}

	public void setMaEqCatalogCommonDTO(MaEqCatalogCommonDTO maEqCatalogCommonDTO) {
		this.maEqCatalogCommonDTO = maEqCatalogCommonDTO;
	}

	public MaEqCtgPartListDTO getMaEqCtgPartListDTO() {
		return maEqCtgPartListDTO;
	}

	public void setMaEqCtgPartListDTO(MaEqCtgPartListDTO maEqCtgPartListDTO) {
		this.maEqCtgPartListDTO = maEqCtgPartListDTO;
	}
}
