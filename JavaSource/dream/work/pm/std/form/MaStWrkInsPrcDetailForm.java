package dream.work.pm.std.form;

import common.struts.BaseForm;
import dream.doc.file.dto.MaDocLibCommonDTO;
import dream.work.pm.std.dto.MaStWrkInsPrcDetailDTO;
import dream.work.pm.std.dto.MaStWrkInsPrcListDTO;
import dream.work.pm.std.dto.MaStdPointCommonDTO;
import dream.work.pm.std.dto.MaStdPointDetailDTO;
import dream.work.pm.std.dto.MaStdPointListDTO;

/**
 * @author  
 * @version $Id: $
 * @since   1.0
 *
 * @struts.form name="maStWrkInsPrcDetailForm"
 */
public class MaStWrkInsPrcDetailForm extends BaseForm
{
    //========================================================================
    private MaStdPointCommonDTO maStdPointCommonDTO = new MaStdPointCommonDTO();
    private MaStdPointListDTO maStdPointListDTO =new MaStdPointListDTO();
    private MaStdPointDetailDTO maStdPointDetailDTO=new MaStdPointDetailDTO();
    //========================================================================
    private MaStWrkInsPrcListDTO maStWrkInsPrcListDTO = new MaStWrkInsPrcListDTO();
    private MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO = new MaStWrkInsPrcDetailDTO();

    private MaDocLibCommonDTO maDocLibCommonDTO=new MaDocLibCommonDTO();

	public MaStdPointCommonDTO getMaStdPointCommonDTO() {
		return maStdPointCommonDTO;
	}

	public void setMaStdPointCommonDTO(MaStdPointCommonDTO maStdPointCommonDTO) {
		this.maStdPointCommonDTO = maStdPointCommonDTO;
	}

	public MaStdPointListDTO getMaStdPointListDTO() {
		return maStdPointListDTO;
	}

	public void setMaStdPointListDTO(MaStdPointListDTO maStdPointListDTO) {
		this.maStdPointListDTO = maStdPointListDTO;
	}

	public MaStdPointDetailDTO getMaStdPointDetailDTO() {
		return maStdPointDetailDTO;
	}

	public void setMaStdPointDetailDTO(MaStdPointDetailDTO maStdPointDetailDTO) {
		this.maStdPointDetailDTO = maStdPointDetailDTO;
	}

	public MaStWrkInsPrcListDTO getMaStWrkInsPrcListDTO() {
		return maStWrkInsPrcListDTO;
	}

	public void setMaStWrkInsPrcListDTO(MaStWrkInsPrcListDTO maStWrkInsPrcListDTO) {
		this.maStWrkInsPrcListDTO = maStWrkInsPrcListDTO;
	}

	public MaStWrkInsPrcDetailDTO getMaStWrkInsPrcDetailDTO() {
		return maStWrkInsPrcDetailDTO;
	}

	public void setMaStWrkInsPrcDetailDTO(MaStWrkInsPrcDetailDTO maStWrkInsPrcDetailDTO) {
		this.maStWrkInsPrcDetailDTO = maStWrkInsPrcDetailDTO;
	}

	public MaDocLibCommonDTO getMaDocLibCommonDTO() {
		return maDocLibCommonDTO;
	}

	public void setMaDocLibCommonDTO(MaDocLibCommonDTO maDocLibCommonDTO) {
		this.maDocLibCommonDTO = maDocLibCommonDTO;
	}
    
}
